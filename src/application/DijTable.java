package application;

public class DijTable implements Comparable<DijTable> {
	
	String capital;
	boolean known;
	double distance;
	int cost;
	int time;
	String path;
	
	public DijTable(String capital) {
		
		this.capital= capital;
		this.known= false;
		this.distance= Double.MAX_VALUE;
		this.cost= Integer.MAX_VALUE;
		this.time= Integer.MAX_VALUE;
		this.path= "";
	}
	
	public DijTable(String capital, boolean known, double distance, int cost, int time) {
		
		this.capital= capital;
		this.known= known;
		this.distance= distance;
		this.cost= cost;
		this.time= time;
		this.path= "";
	}
	
	public String getCapital() {
		return capital;
	}
	public void setCapital(String capital) {
		this.capital = capital;
	}
	public boolean isKnown() {
		return known;
	}
	public void setKnown(boolean known) {
		this.known = known;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}

	

	@Override
	public String toString() {
		return "DijTable [capital=" + capital + ", known=" + known + ", distance=" + distance + ", cost=" + cost
				+ ", time=" + time + ", path=" + path + "]";
	}

	@Override
	public int compareTo(DijTable o) {
		
		return (int) (this.cost - o.cost);
	}
	
	
	

}
