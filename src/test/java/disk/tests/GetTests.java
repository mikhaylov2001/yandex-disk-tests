package disk.tests;

import disk.base.BaseTest;
import disk.utils.DiskApi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.net.http.HttpResponse;


public class GetTests extends BaseTest {
    private DiskApi api;

    @BeforeEach
    void setUp(){
        api = new DiskApi(TOKEN, BASE_URL);
    }


    @Test
    @DisplayName("GET /disk — получить информацию о диске")
    void getDiskInfo() throws Exception {
        HttpResponse<String> response = api.get("/");

        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("total_space"));
        assertTrue(response.body().contains("used_space"));
    }


    @Test
    @DisplayName("GET /disk/resources — получить корневую папку")
    void getRootFolder() throws Exception{
        HttpResponse<String> response = api.get("/resources?path=/");

        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("_embedded"));
    }

    @Test
    @DisplayName("GET /disk/resources — несуществующая папка возвращает 404")
    void getNonExistentFolder() throws Exception {
        HttpResponse<String> response = api.get(
                "/resources?path=/non-existent-folder-xyz-123"
        );

        assertEquals(404, response.statusCode());
    }

    @Test
    @DisplayName("GET без токена возвращает 401")
    void getWithoutToken() throws Exception {
        DiskApi noAuthApi = new DiskApi("invalid_token", BASE_URL);
        HttpResponse<String> response = noAuthApi.get("/");

        assertEquals(401, response.statusCode());
    }

}
