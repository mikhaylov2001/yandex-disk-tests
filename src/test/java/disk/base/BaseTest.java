package disk.base;

public class BaseTest {

    protected static final String TOKEN = System.getenv("YANDEX_TOKEN");
    protected static final String BASE_URL = "https://cloud-api.yandex.net/v1/disk";
    protected static final String TEST_FOLDER = "test-folder-" + System.currentTimeMillis();

}
