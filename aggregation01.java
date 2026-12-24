
public class aggregation01 {

	public static void main(String[] args) {
		
		person p=new person("Rahul", "rajput",7020495451l);
		IO.print(p);
        address r=new address("ladsawangi","sambhajinagar",p);
        IO.print(r);
	}

}
class person
{
  private String personname;
  private String personlastname;
  private long mobileno;
  
  public person(String personname, String personlastname, long mobileno) 
  {
	super();
	this.personname = personname;
	this.personlastname = personlastname;
	this.mobileno = mobileno;
  }

  @Override
  public String toString() {
	return "person [FirstName=" + personname + ", LastName=" + personlastname + ", mobileno=" + mobileno + "]";
  }
  
}