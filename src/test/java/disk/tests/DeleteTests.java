package disk.tests;

import disk.base.BaseTest;
import disk.utils.DiskApi;
import org.junit.jupiter.api.*;

import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DeleteTests extends BaseTest {

    private DiskApi api;

    @BeforeEach
    void setUp() {
        api = new DiskApi(TOKEN, BASE_URL);
    }

    @Test
    @Order(1)
    @DisplayName("DELETE — удалить папку навсегда")
    void deleteFolder() throws Exception {
        String folder = TEST_FOLDER + "-delete";
        api.put("/resources?path=" + folder);

        HttpResponse<String> response = api.delete(
                "/resources?path=" + folder + "&permanently=true"
        );

        assertEquals(204, response.statusCode());
    }

    @Test
    @Order(2)
    @DisplayName("DELETE — удалить папку в корзину")
    void deleteFolderToTrash() throws Exception {
        String folder = TEST_FOLDER + "-trash";
        api.put("/resources?path=" + folder);

        HttpResponse<String> response = api.delete(
                "/resources?path=" + folder
        );

        assertTrue(
                response.statusCode() == 204 ||
                        response.statusCode() == 202
        );
    }

    @Test
    @Order(3)
    @DisplayName("DELETE — удалить несуществующую папку возвращает 404")
    void deleteNonExistentFolder() throws Exception {
        HttpResponse<String> response = api.delete(
                "/resources?path=/non-existent-folder-xyz-123&permanently=true"
        );

        assertEquals(404, response.statusCode());
    }

    @Test
    @Order(4)
    @DisplayName("DELETE без токена возвращает 401")
    void deleteWithoutToken() throws Exception {
        DiskApi noAuthApi = new DiskApi("invalid_token", BASE_URL);
        HttpResponse<String> response = noAuthApi.delete(
                "/resources?path=/test&permanently=true"
        );

        assertEquals(401, response.statusCode());
    }
}