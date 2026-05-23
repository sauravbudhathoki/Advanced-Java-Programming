package rmi_calculator;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CalcRemote extends Remote {
    double plus  (double a, double b) throws RemoteException;
    double minus (double a, double b) throws RemoteException;
    double times (double a, double b) throws RemoteException;
    double over  (double a, double b) throws RemoteException;
    double mod   (double a, double b) throws RemoteException;
    long   factorial(int n)           throws RemoteException;
}
