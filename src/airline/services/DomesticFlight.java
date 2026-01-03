package airline.services;

public class DomesticFlight implements Reservable {
    private  String flightNumber;

    public DomesticFlight(String flightNumber) {

        this.flightNumber = flightNumber;
    }

    @Override
    public void bookSeat() {

        System.out.println("Seat booked in domestic flight " + flightNumber);
    }

    @Override
    public void cancelSeat() {

        System.out.println("Seat canceled in domestic flight " + flightNumber);
    }
}