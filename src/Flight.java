public class Flight {
    private int flightID;
    private String destination;
    private BoardingPass boardingPass;
    public Flight(String gate,String seatNumber, int flightID, String destination) {
        this.boardingPass = new BoardingPass(seatNumber, gate);
        this.flightID = flightID;
        this.destination = destination;
    }
    public String toString(){
        return boardingPass.toString()+"\nFlightID: "+flightID+"\nDestination: "+destination;
    }
}
