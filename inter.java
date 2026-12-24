interface A{
public it x=5;
public void method1();
public void method2(int i, int j);

}
class B implements A
{
    public void method1()
    {

    }
    public void method2(int nm,int n)
    {

    }
    public void method3()
    {

    }
}
class test 
{
    public static void main(String[] args)
     {
      B b1=new B();
      b1.method1();
      b1.method2(10,20);
      b1.method3();
      System.out.println("value of x="+A.X);
      System.out.println("value of x="+B.X);  
    }
}

