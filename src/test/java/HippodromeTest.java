import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class HippodromeTest {

    @Test
    public void constructorThrowIllegalArgumentExceptionWithMessageWhenParamentIsNull() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> new Hippodrome(null));
        String expected = "Horses cannot be null.";
        assertEquals(expected, e.getMessage());
    }

    @Test
    public void constructorThrowIllegalArgumentExceptionWithMessageWhenParamentListIsEmpty() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> new Hippodrome(new ArrayList<>()));
        String expected = "Horses cannot be empty.";
        assertEquals(expected, e.getMessage());
    }

    @Test
    public void methodGetHorsesReturnListWhichHasPassedInConstructor() {
        List<Horse> horses = new ArrayList<>();
        for (int i = 0; i < 30; i++) {
            horses.add(new Horse("Horse " + i, i));
        }
        Hippodrome hippodrome = new Hippodrome(horses);
        assertEquals(horses, hippodrome.getHorses());
    }

    @Test
    public void methodMoveCallMethodMoveForAllHorses() {
        List<Horse> horses = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            horses.add(Mockito.mock(Horse.class));
        }

        Hippodrome hippodrome = new Hippodrome(horses);
        hippodrome.move();

        for (Horse horse : horses) {
            Mockito.verify(horse).move();
        }
    }

    @Test
    public void methodGetWinnerReturnHorseWithMaxDistance() {
        List<Horse> horses = new ArrayList<>();
        Horse expected = new Horse("Horse2", 1.0, 1000.0);

        horses.add(new Horse("Horse1", 1.0, 1.0));
        horses.add(expected);
        horses.add(new Horse("Horse3", 1.0, 50.0));

        Hippodrome hippodrome = new Hippodrome(horses);
        assertEquals(expected, hippodrome.getWinner());
    }
}
