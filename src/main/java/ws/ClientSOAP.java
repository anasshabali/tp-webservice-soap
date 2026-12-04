package ws;

import jakarta.xml.ws.Service;
import java.net.URL;
import javax.xml.namespace.QName;

public class ClientSOAP {
    public static void main(String[] args) throws Exception {
        URL wsdl = new URL("http://localhost:8585/BanqueWS?wsdl");
        QName serviceName = new QName("http://ws/", "BanqueWS");

        Service service = Service.create(wsdl, serviceName);
        BanqueSEI proxy = service.getPort(BanqueSEI.class);

        System.out.println("100 EUR = " + proxy.conversion(100) + " DH");

        Compte c = proxy.getCompte(1);
        System.out.println("Compte " + c.getCode() + " : solde = " + c.getSolde());

        for (Compte cp : proxy.getComptes()) {
            System.out.println("Compte " + cp.getCode() + " : " + cp.getSolde());
        }
    }
}