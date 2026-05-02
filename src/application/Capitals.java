package application;


public class Capitals implements Comparable<Capitals>{
	
	private String capital;
	private double x,y;
	
	public Capitals(String capital, double x, double y) {
		
		this.capital=capital;
		this.x=x;
		this.y=y;
	}
	
	public Capitals(String capital) {
		
		this.capital=capital;
		this.x=0;
		this.y=0;
	}
	
	public String getCapital() {
		
		return capital;
	}
	
	public void setCapital(String capital) {
		
		this.capital = capital;
	}
	
	public double getX() {
		
		return x;
	}
	
	public void setX(double x) {
		
		this.x = x;
	}
	
	public double getY() {
		
		return y;
	}
	
	public void setY(double y) {
		
		this.y = y;
	}

	@Override
	public String toString() {
		
		return capital;
	}

	@Override
	public int compareTo(Capitals o) {
		
		return this.capital.toUpperCase().compareTo(o.capital.toUpperCase());
		
	}

	@Override
	public int hashCode() {
		return this.capital.hashCode();
	}

}
