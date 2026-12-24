public class task3 {

	public static void main(String[] args) {

		account a=new account("MGB",20388332,"saving","cidco");
		IO.print(a);
		Costomer c= new Costomer("Rahul","A10293",5000 ,a);
		IO.print(c);
	}

}
class account
{
	private String bankname;
	private long Accountno;
	private String Accounttype;
	private String bankaddress;
	
	public account(String bankname, long accountno, String accounttype, String bankaddress) {
		super();
		this.bankname = bankname;
		Accountno = accountno;
		Accounttype = accounttype;
		this.bankaddress = bankaddress;
	}

	@Override
	public String toString() {
		return "account [bankname=" + bankname + ", Accountno=" + Accountno + ", Accounttype=" + Accounttype
				+ ", bankaddress=" + bankaddress + "]";
	}
	
	
}
