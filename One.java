class One
{
public void printOne()
{
system.out.println("printone() of class one");
}
}

class Two
{
public void printTwo()
{
system.out.println("printTwo() of class two");
}
}
public class Main extends Two
{
public static void main(string[] args)
{
Main obj=new Main();
     obj.printOne();
     obj.printTwo();
}
}
     
