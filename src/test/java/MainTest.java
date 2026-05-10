import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;

public class MainTest {
    @Test
    @Disabled("Тест отключен, чтобы не тратить время при запуске тестов")
    @Timeout(value = 22, unit = TimeUnit.SECONDS)
    public void methodMainRunForNoMoreThan22Second() throws Exception {
        Main.main(new String[]{});
    }
}
