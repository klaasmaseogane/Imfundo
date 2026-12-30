package imfundo_backend;

import imfundo_backend.controller.HealthController;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ImfundoBackendApplicationTests {

    @Test
    void healthEndpointReturnsExpectedResponse() throws Exception {

        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(new HealthController())
                .build();

        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.application").value("Imfundo"))
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.message")
                        .value("Imfundo backend is running successfully"));
    }
}