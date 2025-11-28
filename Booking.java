package BusReservation;
import java.util.*;
import java.text.SimpleDateFormat;
public class Booking {
	String PassengerName;
	int BusNo;
	Date date;
	
	Booking(){
		Scanner scan = new Scanner(System.in);
			System.out.println("Enter passenger name: ");
			PassengerName=scan.next();
			System.out.println("Enter Bus No:");
			scan.nextLine();
			BusNo=scan.nextInt();
			System.out.println("Enter date (dd-mm-yyyy) :");
			String dateInput=scan.next();
			SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");
			try {
			date=dateFormat.parse(dateInput);
			}
			catch(Exception e) {
				System.out.println(e);
			
			}
			
			
		}
	
	
	public boolean isAvailable(ArrayList <Booking>bookings, ArrayList<Bus>buses) {
		int capacity=0;
		for(Bus bus:buses) {
			if(bus.getBusNo()==BusNo) {
				capacity=bus.getCapacity();
				
			}
		}
		int booked=0;
		for(Booking b:bookings) {
			if(b.BusNo==BusNo&&b.date.equals(date)) {
				booked++;
			}
		}
		
		return booked<capacity?true:false;
	}

}
