import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AviaSoulsTest {

    @Test
    public void shouldCompareByPrice() {
        Ticket t1 = new Ticket("A", "B", 100, 10, 12);
        Ticket t2 = new Ticket("A", "B", 200, 10, 12);

        Assertions.assertTrue(t1.compareTo(t2) < 0);
    }

    @Test
    public void shouldSearchAndSortByPrice() {
        AviaSouls manager = new AviaSouls();

        Ticket t1 = new Ticket("A", "B", 300, 10, 12);
        Ticket t2 = new Ticket("A", "B", 100, 11, 13);
        Ticket t3 = new Ticket("A", "B", 200, 8, 10);

        manager.add(t1);
        manager.add(t2);
        manager.add(t3);

        Ticket[] expected = { t2, t3, t1 };
        Ticket[] actual = manager.search("A", "B");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldCompareByFlightTime() {
        TicketTimeComparator comp = new TicketTimeComparator();

        Ticket t1 = new Ticket("A", "B", 200, 10, 13); // 3 часа
        Ticket t2 = new Ticket("A", "B", 200, 10, 12); // 2 часа

        Assertions.assertTrue(comp.compare(t1, t2) > 0);
    }

    @Test
    public void shouldSearchAndSortByTime() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comp = new TicketTimeComparator();

        Ticket t1 = new Ticket("A", "B", 300, 10, 14); // 4 часа
        Ticket t2 = new Ticket("A", "B", 300, 10, 12); // 2 часа
        Ticket t3 = new Ticket("A", "B", 300, 10, 11); // 1 час

        manager.add(t1);
        manager.add(t2);
        manager.add(t3);

        Ticket[] expected = { t3, t2, t1 };
        Ticket[] actual = manager.searchAndSortBy("A", "B", comp);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldReturnEmptyIfNoMatches() {
        AviaSouls manager = new AviaSouls();
        manager.add(new Ticket("A", "C", 100, 10, 12));

        Ticket[] expected = {};
        Ticket[] actual = manager.search("A", "B");

        Assertions.assertArrayEquals(expected, actual);
    }
}
