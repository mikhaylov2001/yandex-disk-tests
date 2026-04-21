package disk.tests;

import disk.base.BaseTest;
import disk.utils.DiskApi;
import org.junit.jupiter.api.*;

import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PutTests extends BaseTest {

    private DiskApi api;

    @BeforeEach
    void setUp() {
        api = new DiskApi(TOKEN, BASE_URL);
    }

    @Test
    @Order(1)
    @DisplayName("PUT — создать папку")
    void createFolder() throws Exception {
        HttpResponse<String> response = api.put(
                "/resources?path=" + TEST_FOLDER + "-put"
        );

        assertEquals(201, response.statusCode());
        assertTrue(response.body().contains("href"));
    }

    @Test
    @Order(2)
    @DisplayName("PUT — создать уже существующую папку возвращает 409")
    void createExistingFolder() throws Exception {
        String folder = TEST_FOLDER + "-existing";

        api.put("/resources?path=" + folder);

        HttpResponse<String> response = api.put(
                "/resources?path=" + folder
        );

        assertEquals(409, response.statusCode());
    }

    @Test
    @Order(3)
    @DisplayName("PUT — опубликовать ресурс")
    void publishResource() throws Exception {
        String folder = TEST_FOLDER + "-publish";
        api.put("/resources?path=" + folder);

        HttpResponse<String> response = api.put(
                "/resources/publish?path=" + folder
        );

        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("href"));
    }

    @Test
    @Order(4)
    @DisplayName("PUT — создать папку без токена возвращает 401")
    void createFolderWithoutToken() throws Exception {
        DiskApi noAuthApi = new DiskApi("invalid_token", BASE_URL);
        HttpResponse<String> response = noAuthApi.put(
                "/resources?path=test-folder"
        );

        assertEquals(401, response.statusCode());
    }
}