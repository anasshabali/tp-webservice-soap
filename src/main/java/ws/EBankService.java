package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.ArrayList;
import java.util.List;

@WebService(serviceName = "BanqueWS")
public class EBankService {

    @WebMethod
    public double conversion(@WebParam(name = "mt") double mt) {
        return mt * 11;
    }

    @WebMethod
    public Compte getCompte(@WebParam(name = "code") int code) {
        return new Compte(code, 5000 + code * 100);
    }

    @WebMethod
    public List<Compte> getComptes() {
        List<Compte> comptes = new ArrayList<>();
        comptes.add(new Compte(1, 5100));
        comptes.add(new Compte(2, 5200));
        comptes.add(new Compte(3, 5300));
        return comptes;
    }
}