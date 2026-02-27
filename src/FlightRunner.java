public class FlightRunner {
    public static void main (String[] args){
        Flight flight = new Flight("B1", "11A", 12345, "mexico");
        System.out.println(flight);
        flight = null;
        System.out.println(flight);

    }
}
