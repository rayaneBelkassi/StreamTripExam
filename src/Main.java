import exo.*;
import factory.TripFactory;
import models.Trip;

import java.util.List;

void main() {
    List<Trip> trips = TripFactory.generateTrips(10);

    Partie1 p1 = new Partie1();
    Partie2 p2 = new Partie2();
    Partie3 p3 = new Partie3();
    Partie4 p4 = new Partie4();

    // appeler les méthodes des exos ici
    // pour tester si ça marche bien, générer une liste de 10 éléments et afficher le résultat

    // Partie 1
    System.out.println(p1.longAndExpensiveTrips(trips));
    System.out.println(p1.badTrips(trips));
    System.out.println(p1.recentTrips(trips));

    // Partie 2
    System.out.println(p2.countByCity(trips));
    System.out.println(p2.revenueByDriver(trips));
    System.out.println(p2.avgDurationByCity(trips));

    // Partie 3
    System.out.println(p3.top10ExpensiveTrips(trips));
    System.out.println(p3.bestTrip(trips));

    // Partie 4
    System.out.println(p4.totalRevenueSequential(trips));
    System.out.println(p4.totalRevenueParallel(trips));
    System.out.println(p4.countByCityParallel(trips));
    System.out.println(p4.premiumTripsParallel(trips));
}
