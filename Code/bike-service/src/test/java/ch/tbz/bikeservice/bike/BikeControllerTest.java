package ch.tbz.bikeservice.bike;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;

/**
 * US2.2 · Unit-Tests der Web-Schicht von {@code GET /bikes} (Controller, JSON, Fehlerformat).
 * Der {@link BikeService} ist ein Mock. So lässt sich auch ein Datenbankausfall simulieren.
 */
@WebMvcTest(BikeController.class)
class BikeControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    BikeService service;

    @Test
    void leereListeGibt200MitLeeremArray() throws Exception {
        when(service.findAll()).thenReturn(List.of());

        mvc.perform(get("/bikes"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().json("[]", JsonCompareMode.STRICT));
    }

    @Test
    void bikesWerdenInDerGeliefertenReihenfolgeAlsBikeResponseAusgegeben() throws Exception {
        // Bikes zuerst bauen: Mockito erlaubt kein Stubbing innerhalb eines anderen Stubbings.
        List<Bike> bikes = List.of(
                bike(1L, "Mountainbike", "MTB-1", "29", "2026-12-18T09:30:00Z"),
                bike(2L, "Rennrad", "RR-2", "27.5", "2026-12-18T10:00:00Z"));
        when(service.findAll()).thenReturn(bikes);

        mvc.perform(get("/bikes"))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        [{"id": 1, "type": "Mountainbike", "frameNumber": "MTB-1",
                          "wheelSize": 29, "createdAt": "2026-12-18T09:30:00Z"},
                         {"id": 2, "type": "Rennrad", "frameNumber": "RR-2",
                          "wheelSize": 27.5, "createdAt": "2026-12-18T10:00:00Z"}]
                        """, JsonCompareMode.STRICT));
    }

    @Test
    void datenbankfehlerGibt500ImEinheitlichenFehlerformat() throws Exception {
        when(service.findAll()).thenThrow(
                new DataAccessResourceFailureException("Connection to db-host:5432 refused"));

        mvc.perform(get("/bikes"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.error").value("Internal Server Error"))
                .andExpect(jsonPath("$.message").value("Interner Serverfehler: Die Daten konnten nicht geladen werden"))
                .andExpect(jsonPath("$.fieldErrors").isEmpty());
    }

    @Test
    void datenbankfehlerVerraetKeineInternenDetails() throws Exception {
        when(service.findAll()).thenThrow(
                new DataAccessResourceFailureException("Connection to db-host:5432 refused"));

        mvc.perform(get("/bikes"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string(not(containsString("db-host"))))
                .andExpect(content().string(not(containsString("5432"))))
                .andExpect(content().string(not(containsString("Exception"))));
    }

    private static Bike bike(Long id, String type, String frameNumber, String wheelSize, String createdAt) {
        Bike bike = mock(Bike.class);
        when(bike.getId()).thenReturn(id);
        when(bike.getType()).thenReturn(type);
        when(bike.getFrameNumber()).thenReturn(frameNumber);
        when(bike.getWheelSize()).thenReturn(new BigDecimal(wheelSize));
        when(bike.getCreatedAt()).thenReturn(Instant.parse(createdAt));
        return bike;
    }
}
