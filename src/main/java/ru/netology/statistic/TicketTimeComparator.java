package ru.netology.statistic;

import java.util.Comparator;

public class TicketTimeComparator implements Comparator<Ticket> {

    @Override
    public int compare(Ticket t1, Ticket t2) {
        int duration1 = t1.getFlightDuration();
        int duration2 = t2.getFlightDuration();
        return Integer.compare(duration1, duration2);
    }
}