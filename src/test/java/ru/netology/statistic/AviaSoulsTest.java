package ru.netology.statistic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AviaSoulsTest {

    @Test
    public void testCompareTo() {
        Ticket ticket1 = new Ticket("DME", "LED", 5000, 1000, 1200);
        Ticket ticket2 = new Ticket("DME", "LED", 4000, 1100, 1300);
        Ticket ticket3 = new Ticket("DME", "LED", 5000, 900, 1100);

        assertTrue(ticket2.compareTo(ticket1) < 0);
        assertTrue(ticket1.compareTo(ticket2) > 0);
        assertEquals(0, ticket1.compareTo(ticket3));
    }

    @Test
    public void testSearchWithSortByPrice() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("DME", "LED", 5000, 1000, 1200);
        Ticket ticket2 = new Ticket("DME", "LED", 3000, 1000, 1300);
        Ticket ticket3 = new Ticket("DME", "LED", 7000, 900, 1100);
        Ticket ticket4 = new Ticket("DME", "KZN", 4000, 1000, 1400);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] found = manager.search("DME", "LED");

        assertEquals(3, found.length);
        assertEquals(3000, found[0].getPrice());
        assertEquals(5000, found[1].getPrice());
        assertEquals(7000, found[2].getPrice());
    }

    @Test
    public void testSearchEmptyResult() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("DME", "LED", 5000, 1000, 1200);
        Ticket ticket2 = new Ticket("VKO", "LED", 3000, 1000, 1300);

        manager.add(ticket1);
        manager.add(ticket2);

        Ticket[] found = manager.search("DME", "KZN");

        assertEquals(0, found.length);
    }

    @Test
    public void testSearchSingleResult() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("DME", "LED", 5000, 1000, 1200);
        Ticket ticket2 = new Ticket("DME", "KZN", 4000, 1000, 1400);

        manager.add(ticket1);
        manager.add(ticket2);

        Ticket[] found = manager.search("DME", "KZN");

        assertEquals(1, found.length);
        assertEquals(4000, found[0].getPrice());
    }

    @Test
    public void testTicketTimeComparator() {
        TicketTimeComparator comparator = new TicketTimeComparator();

        Ticket ticket1 = new Ticket("DME", "LED", 5000, 1000, 1200); // 200 min
        Ticket ticket2 = new Ticket("DME", "LED", 4000, 1000, 1300); // 300 min
        Ticket ticket3 = new Ticket("DME", "LED", 6000, 900, 1100);  // 200 min

        assertTrue(comparator.compare(ticket1, ticket2) < 0);
        assertTrue(comparator.compare(ticket2, ticket1) > 0);
        assertEquals(0, comparator.compare(ticket1, ticket3));
    }

    @Test
    public void testSearchAndSortByTime() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("DME", "LED", 5000, 1000, 1200); // 200 min
        Ticket ticket2 = new Ticket("DME", "LED", 3000, 1000, 1400); // 400 min
        Ticket ticket3 = new Ticket("DME", "LED", 7000, 900, 1150);  // 250 min
        Ticket ticket4 = new Ticket("DME", "KZN", 4000, 1000, 1400);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] found = manager.searchAndSortBy("DME", "LED", new TicketTimeComparator());

        assertEquals(3, found.length);
        assertEquals(200, found[0].getFlightDuration());
        assertEquals(250, found[1].getFlightDuration());
        assertEquals(400, found[2].getFlightDuration());
    }

    @Test
    public void testSearchAndSortByTimeWithEmptyResult() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("DME", "LED", 5000, 1000, 1200);
        Ticket ticket2 = new Ticket("VKO", "LED", 3000, 1000, 1300);

        manager.add(ticket1);
        manager.add(ticket2);

        Ticket[] found = manager.searchAndSortBy("DME", "KZN", new TicketTimeComparator());

        assertEquals(0, found.length);
    }

    @Test
    public void testSearchAndSortByTimeWithSingleResult() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("DME", "LED", 5000, 1000, 1200);
        Ticket ticket2 = new Ticket("DME", "KZN", 4000, 1000, 1400);

        manager.add(ticket1);
        manager.add(ticket2);

        Ticket[] found = manager.searchAndSortBy("DME", "KZN", new TicketTimeComparator());

        assertEquals(1, found.length);
        assertEquals(400, found[0].getFlightDuration());
    }
}
