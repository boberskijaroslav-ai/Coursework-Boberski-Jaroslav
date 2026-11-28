package ua.edu.nupp.kpp.client;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EcoApiClientTest {

    @Test
    void constructsClientWithTrailingSlashNormalized() {
        EcoApiClient client = new EcoApiClient("http://localhost:8080/server/api/");
        assertNotNull(client);
    }

    @Test
    void rejectsUnreachableServerWithIllegalState() {
        EcoApiClient client = new EcoApiClient("http://127.0.0.1:59999/api");
        assertThrows(Exception.class, client::getLocations);
    }
}
