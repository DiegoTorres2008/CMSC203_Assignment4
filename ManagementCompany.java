package application;

public class ManagementCompany {
	private String name;
	private String taxID;
	private double mgmtFee;
	private Property[] properties;
	private Plot plot;
	private int numberOfProperties;
	public static final int MAX_PROPERTY = 5;
	public static final int MGMT_WIDTH = 10;
	public static final int MGMT_DEPTH = 10;
	
	public ManagementCompany() {
		this.name = "";
		this.taxID = "";
		this.mgmtFee = 0;
		this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}
	
	public ManagementCompany(String name, String taxID, double mgmtFee) {
		this.name = name;
		this.taxID = taxID;
		this.mgmtFee = mgmtFee;
		this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}
	
	public ManagementCompany(String name, String taxID, double mgmtFee, int x, int y, int width, int depth) {
		this.name = name;
		this.taxID = taxID;
		this.mgmtFee = mgmtFee;
		this.plot = new Plot(x, y, width, depth);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}
	
	boolean isPropertiesFull() {
		return numberOfProperties >= MAX_PROPERTY;
	}
	
	public Property getHighestRentProperty() {
		if (numberOfProperties == 0) {
			return null;
		}
		Property highestRentProperty = properties[0];
		for (int i = 1; i < numberOfProperties; i++) {
			if (properties[i].getRentAmount() > highestRentProperty.getRentAmount()) {
				highestRentProperty = properties[i];
			}
		}
		return highestRentProperty;
	}
	
	public double getTotalRent() {
		double totalRent = 0;
		for (int i = 0; i < numberOfProperties; i++) {
			totalRent += properties[i].getRentAmount();
		}
		return totalRent;
	}
	
	public int addProperty(Property property) {
		if (isPropertiesFull()) {
			return -1;
		}
		if (property == null) {
			return -2;
		}
		if (!this.plot.encompasses(property.getPlot())) {
			return -3;
		}
		for (int i = 0; i < numberOfProperties; i++) {
			if (this.properties[i].getPlot().overlaps(property.getPlot())) {
				return -4;
			}
		}
		this.properties[numberOfProperties] = property;
		numberOfProperties++;
		return numberOfProperties - 1;
	}
	
	public int addProperty(String name, String city, double rent, String owner) {
		Property property = new Property(name, city, rent, owner);
		return addProperty(property);
	}
	
	public int addProperty(String name, String city, double rent, String owner, int x, int y, int width, int depth) {
		Property property = new Property(name, city, rent, owner, x, y, width, depth);
		return addProperty(property);
	}
	
	public void removeLastProperty() {
		if (numberOfProperties > 0) {
			properties[numberOfProperties - 1] = null;
			numberOfProperties--;
		}
	}

	public String toString() {
		String result = "List of the properties for " + name + ", taxID: " + taxID + "\n";
		result += "______________________________________________________\n";
		double totalRent = 0;
		for (int i = 0; i < numberOfProperties; i++) {
			result += properties[i].toString() + "\n";
			totalRent += properties[i].getRentAmount();
		}
		result += "______________________________________________________\n";
		result += "\n total management Fee: " + (totalRent * mgmtFee / 100);
		return result;
	}
	
	//getters and setters
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTaxID() {
		return taxID;
	}
	public void setTaxID(String taxID) {
		this.taxID = taxID;
	}
	public double getMgmtFee() {
		return mgmtFee;
	}
	public void setMgmtFee(double mgmtFee) {
		this.mgmtFee = mgmtFee;
	}
	public int getPropertiesCount() {
		return numberOfProperties;
	}
	public Plot getPlot() {
		return plot;
	}
	public void setPlot(Plot plot) {
		this.plot = plot;
	}
}
