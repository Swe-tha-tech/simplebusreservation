package BusReservation;

public class Bus {
private int BusNO;
private boolean ac;
private int capacity;
Bus(int no,boolean ac,int capacity){
	this.BusNO=no;
	this.ac=ac;
	this.capacity=capacity;
}
public int getBusNo(){
	return BusNO;
	
}
public int getCapacity() {
	return capacity;
}
public void setCapacity(int cap) {
	capacity=cap;
}
public boolean isAC() {
	return ac;
	
}
public void setAC(boolean val) {
	ac=val;
}
public void displayBusInfo(){
	System.out.println("Bus No: " + BusNO + "|  AC : " + ac + "|  Capacity: " + capacity );
}
}
