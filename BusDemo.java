package BusReservation;
import java.util.Scanner;
import java.util.ArrayList;
public class BusDemo {

	public static void main(String []args) {
		Scanner scan = new Scanner(System.in);
		ArrayList<Bus>buses=new ArrayList<Bus>();
		ArrayList<Booking>bookings=new ArrayList<Booking>();
		
		buses.add(new Bus(1,true,2));
		buses.add(new Bus(2,false,50));
		buses.add(new Bus(3,true,60));
		 
			int userOption=1;
			
			for(Bus b:buses) {
				b.displayBusInfo();
			}
			while(userOption==1) {
			System.out.println("Enter 1 to Book Tickets and 2 to exit:");
			userOption=scan.nextInt();
			if(userOption==1) {
				Booking booking=new Booking();
				if(booking.isAvailable(bookings,buses)) {
					bookings.add(booking);
					System.out.println("Your Booking is Confirmed");
				}else {
					System.out.println("We are sorry to inform you that the bus you have chosen is full...try another bus or date");
				}
				
				}
			}
			
		}
		
		
}
	

