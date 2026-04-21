package disk.tests;

import disk.base.BaseTest;
import disk.utils.DiskApi;
import org.junit.jupiter.api.*;

import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PostTests extends BaseTest {
    private DiskApi api;

    @BeforeEach
    void setUp() {
        api = new DiskApi(TOKEN, BASE_URL);
    }

    @Test
    @Order(1)
    @DisplayName("POST — скопировать папку")
    void copyFolder() throws Exception{
        api.put("/resources?path=" + TEST_FOLDER);

        HttpResponse<String> response = api.post(
                "/resources/copy?from=/" + TEST_FOLDER +
                        "&path=/" + TEST_FOLDER + "-copy"
        );
        assertEquals(201, response.statusCode());
    }


    @Test
    @Order(2)
    @DisplayName("POST — переместить папку")
    void moveFolder() throws Exception {
        api.put("/resources?path=" + TEST_FOLDER + "-move");

        HttpResponse<String> response = api.post(
                "/resources/move?from=/" + TEST_FOLDER + "-move" +
                        "&path=/" + TEST_FOLDER + "-moved"
        );

        assertEquals(201, response.statusCode());
    }

    @Test
    @Order(3)
    @DisplayName("POST — переместить несуществующую папку возвращает 404")
    void moveNonExistentFolder() throws Exception {
        HttpResponse<String> response = api.post(
                "/resources/move?from=/non-existent-xyz-123" +
                        "&path=/destination-xyz"
        );

        assertEquals(404, response.statusCode());
    }

    @Test
    @Order(4)
    @DisplayName("POST — копировать без токена возвращает 401")
    void copyWithoutToken() throws Exception {
        DiskApi noAuthApi = new DiskApi("invalid_token", BASE_URL);
        HttpResponse<String> response = noAuthApi.post(
                "/resources/copy?from=/test&path=/test-copy"
        );

        assertEquals(401, response.statusCode());
    }
}
