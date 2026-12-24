package interface_ELC;

import interface_BLC.Print;
import interface_BLC.PrinterDemo;

public class InterfaceImplementationDemo
{
    public static void main(String[] args)
    {
        PrinterDemo pd = new PrinterDemo();

        Print p = pd.getPrinter();

        p.print();
    }
}


