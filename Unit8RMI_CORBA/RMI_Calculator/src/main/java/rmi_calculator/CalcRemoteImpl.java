package rmi_calculator;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalcRemoteImpl extends UnicastRemoteObject implements CalcRemote {

    protected CalcRemoteImpl() throws RemoteException {
        super();
    }

    @Override public double plus (double a, double b) { return a + b; }
    @Override public double minus(double a, double b) { return a - b; }
    @Override public double times(double a, double b) { return a * b; }

    @Override
    public double over(double a, double b) throws RemoteException {
        if (b == 0) throw new RemoteException("Division by zero");
        return a / b;
    }

    @Override
    public double mod(double a, double b) throws RemoteException {
        if (b == 0) throw new RemoteException("Modulo by zero");
        return a % b;
    }

    @Override
    public long factorial(int n) throws RemoteException {
        if (n < 0) throw new RemoteException("Factorial undefined for negatives");
        long f = 1;
        for (int i = 2; i <= n; i++) f *= i;
        return f;
    }
}
