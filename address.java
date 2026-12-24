public class address {

	protected String localladdress;
	protected String destic;
	protected person person;
	
	public address(String localladdress, String destic, person person) {
		super();
		this.localladdress = localladdress;
		this.destic = destic;
		this.person = person;
	}

	@Override
	public String toString() {
		return "address [localladdress=" + localladdress + ", destic=" + destic + "]";
	}
	
}
