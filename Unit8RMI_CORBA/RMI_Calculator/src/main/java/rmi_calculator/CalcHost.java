package rmi_calculator;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalcHost {

    private static final int    RMI_PORT     = 2099;
    private static final String SERVICE_NAME = "RemoteCalcService";

    public static void main(String[] args) {
        try {
            CalcRemote impl = new CalcRemoteImpl();
            Registry reg = LocateRegistry.createRegistry(RMI_PORT);
            reg.rebind(SERVICE_NAME, impl);
            System.out.println("Remote calculator ready on port " + RMI_PORT);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
