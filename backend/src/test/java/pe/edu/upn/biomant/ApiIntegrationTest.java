package pe.edu.upn.biomant;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ApiIntegrationTest {
    @Autowired MockMvc mvc;

    @Test
    @Order(1)
    void healthRespondsUp() throws Exception {
        mvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    @Order(2)
    void listsTwentyDemoEquipments() throws Exception {
        mvc.perform(get("/api/equipos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(20));
    }

    @Test
    @Order(3)
    void listsTenDemoIncidences() throws Exception {
        mvc.perform(get("/api/incidencias"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(10));
    }

    @Test
    @Order(4)
    void rejectsShortDescription() throws Exception {
        String body = "{\"equipoId\":1,\"descripcion\":\"Falla\",\"prioridad\":\"ALTA\",\"reportadoPor\":\"Usuario demo\"}";
        mvc.perform(post("/api/incidencias").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Order(5)
    void createsValidIncident() throws Exception {
        String body = "{\"equipoId\":1,\"descripcion\":\"El equipo presenta una alarma durante la prueba funcional.\",\"prioridad\":\"MEDIA\",\"reportadoPor\":\"Usuario demo\"}";
        mvc.perform(post("/api/incidencias").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.estado").value("REPORTADA"));
    }
}
