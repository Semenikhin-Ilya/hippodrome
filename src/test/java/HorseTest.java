import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class HorseTest {

    @Test
    public void constructorThrowIllegalArgumentExceptionWithMessageWhenFirstParamentNull() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> new Horse(null, 0.0, 0.0));
        String expected = "Name cannot be null.";
        assertEquals(expected, e.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t", "\n", "\r", "\t\n\r", "  "})
    public void constructorThrowIllegalArgumentExceptionWithMessageWhenFirstParamentSpaceChar(String name) {
        Exception e = assertThrows(IllegalArgumentException.class, () -> new Horse(name, 0.0, 0.0));
        String expected ="Name cannot be blank.";
        assertEquals(expected, e.getMessage());
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.00000001, -1, -1000, -0.004})
    public void constructorThrowIllegalArgumentExceptionWithMessageSecondParamentNegativeNum(double speed){
        Exception e = assertThrows(IllegalArgumentException.class, () -> new Horse("name", speed, 0.0));
        String expected = "Speed cannot be negative.";
        assertEquals(expected, e.getMessage());
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.00000001, -1, -1000, -0.004})
    public void constructorThrowIllegalArgumentExceptionWithMessageThirdParamentNegativeNum(double distance){
        Exception e = assertThrows(IllegalArgumentException.class, () -> new Horse("name", 0.0, distance));
        String expected = "Distance cannot be negative.";
        assertEquals(expected, e.getMessage());
    }

    @Test
    public void methodGetNameReturnName() {
        Horse horse = new Horse("Name", 0.0, 0.0);
        String expected = "Name";
        assertEquals(expected, horse.getName());
    }

    @Test
    public void methodGetSpeedReturnSpeed() {
        Horse horse = new Horse("Name", 5.0, 0.0);
        double expected = 5.0;
        assertEquals(expected, horse.getSpeed());
    }

    @Test
    public void methodGetDistanceReturnDistanceWhenUseConstructorWithThreeParament() {
        Horse horse = new Horse("Name", 0.0, 10.0);
        double expected = 10.0;
        assertEquals(expected, horse.getDistance());
    }

    @Test
    public void methodGetDistanceReturnZeroWhenUseConstructorWithTwoParament() {
        Horse horse = new Horse("Name", 0.0);
        double expected = 0.0;
        assertEquals(expected, horse.getDistance());
    }

    @Test
    public void methodMoveCallMethodGetRandomDoubleWithParament0_2And0_9() {
        Horse horse = new Horse("Name", 0.0);
        try (MockedStatic<Horse> horseMockedStatic = Mockito.mockStatic(Horse.class)) {
            horse.move();
            horseMockedStatic.verify(() -> Horse.getRandomDouble(0.2, 0.9));
        }
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.2, 0.5, 0.7, 0.8})
    public void methodMoveChangeDistanceAccordingToFormula(double randomDouble) {
        Horse horse = new Horse("Name", 5.0, 10.0);

        try (MockedStatic<Horse> horseMockedStatic = Mockito.mockStatic(Horse.class)){
            horseMockedStatic.when(() -> Horse.getRandomDouble(0.2, 0.9)).thenReturn(randomDouble);

            horse.move();
        }

        double expected = 10.0 + 5.0 * randomDouble;
        assertEquals(expected, horse.getDistance());
    }


}
