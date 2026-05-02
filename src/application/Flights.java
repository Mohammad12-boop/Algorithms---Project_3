package application;

import linkedList.LinkedList;

public class Flights implements Comparable<Flights>{

	Capitals toCap;
	double distance;
	int cost;
	int time;
	LinkedList <Flights> toCapitls;
	
	
	public Flights (Capitals toCap, double distance, int cost, int time) {
		
		this.toCap= toCap;
		this.distance= distance;
		this.cost= cost;
		this.time= time;
		this.toCapitls= new LinkedList<>();
	}
	
	public Flights (Capitals toCap) {
		
		this.toCap= toCap;
		this.distance= 0;
		this.cost= 0;
		this.time= 0;
		this.toCapitls= new LinkedList<>();
	}
	
	public Capitals getToCap() {
		return toCap;
	}

	public void setToCap(Capitals toCap) {
		this.toCap = toCap;
	}

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}

	public int getTime() {
		return time;
	}

	public void setTime(int time) {
		this.time = time;
	}

	public LinkedList<Flights> getToCapitls() {
		return toCapitls;
	}

	public void setToCapitls(LinkedList<Flights> toCapitls) {
		this.toCapitls = toCapitls;
	}
	
	
	
//	@Override
//	public String toString() {
//		return  toCap + ", cost=" + cost + ", time=" + time ;
//	}

	@Override
	public String toString() {
		return "Flights [toCap=" + toCap + ", distance=" + distance + ", cost=" + cost + ", time=" + time
				+ ", \ntoCapitls=" + toCapitls.toString();
	}

	@Override
	public int compareTo(Flights o) {
		
		return this.toCap.compareTo(o.toCap);
	}


	@Override
	public int hashCode() {
		return this.toCap.hashCode();
	}

}
