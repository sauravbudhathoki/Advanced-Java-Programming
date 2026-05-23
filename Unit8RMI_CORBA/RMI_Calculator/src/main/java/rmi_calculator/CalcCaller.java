package rmi_calculator;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalcCaller {

    public static void main(String[] args) {
        try {
            Registry reg = LocateRegistry.getRegistry("localhost", 2099);
            CalcRemote svc = (CalcRemote) reg.lookup("RemoteCalcService");

            double a = 12.5, b = 4.0;
            System.out.println(a + " + " + b + " = " + svc.plus (a, b));
            System.out.println(a + " - " + b + " = " + svc.minus(a, b));
            System.out.println(a + " * " + b + " = " + svc.times(a, b));
            System.out.println(a + " / " + b + " = " + svc.over (a, b));
            System.out.println(a + " % " + b + " = " + svc.mod  (a, b));
            System.out.println("6! = " + svc.factorial(6));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
