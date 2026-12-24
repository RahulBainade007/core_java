package multithreding01;

public class votinglist 
{
 String name;
int age;
 boolean isAlive;

public votinglist(String name, int age, boolean isAlive) {
	super();
	this.name = name;
	this.age = age;
	this.isAlive = isAlive;
}

public boolean isEligible()
{
	return age>=18 && isAlive;
}

}

