package airline.services;

public class InternationalFlight implements Reservable {
    private  String flightNumber;

    public InternationalFlight(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    @Override
    public void bookSeat() {

        System.out.println("Seat booked in international flight " + flightNumber);
    }

    @Override
    public void cancelSeat() {
        System.out.println("Seat canceled in international flight " + flightNumber);
    }
}
