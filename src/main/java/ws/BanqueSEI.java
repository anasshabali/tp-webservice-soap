package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import java.util.List;

@WebService(name = "EBankService", targetNamespace = "http://ws/")
public interface BanqueSEI {

    @WebMethod
    @WebResult(name = "return")
    double conversion(@WebParam(name = "mt") double mt);

    @WebMethod
    @WebResult(name = "return")
    Compte getCompte(@WebParam(name = "code") int code);

    @WebMethod
    @WebResult(name = "return")
    List<Compte> getComptes();
}