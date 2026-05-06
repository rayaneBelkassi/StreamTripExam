package exo;

import models.Trip;

import java.util.function.Predicate;
import java.util.List;
import java.time.LocalDate;

public class Partie1 {

    private final Predicate<Trip> isLongAndExpensive =
            t -> t.distanceKm() > 10 && t.price() > 20;

    private final Predicate<Trip> isBadTrip =
            t -> t.rating() < 3;

    private final Predicate<Trip> isRecentTrip =
            t -> {
                LocalDate today = LocalDate.now();
                LocalDate yesterday = today.minusDays(1);
                LocalDate tripDate = t.startTime().toLocalDate();
                return tripDate.equals(today) || tripDate.equals(yesterday);
            };

    public List<Trip> longAndExpensiveTrips(List<Trip> trips) {
        // distance > 10km et prix > 20€
        return trips.stream()
                .filter(isLongAndExpensive)
                .toList();
    }

    public List<Trip> badTrips(List<Trip> trips) {
        // rating < 3
        return trips.stream()
                .filter(isBadTrip)
                .toList();
    }

    public List<Trip> recentTrips(List<Trip> trips) {
        // aujourd’hui ou hier
        return trips.stream()
                .filter(isRecentTrip)
                .toList();
    }
}
