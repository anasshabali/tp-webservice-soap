# TP Web service SOAP : service bancaire

Réalisé par : anass habali

## Contenu
- `src/main/java/ws` : le service JAX-WS (`EBankService`, `Compte`), le serveur (`ServerJWS`), le proxy (`BanqueSEI`) et le client Java (`ClientSOAP`)
- `pom.xml` : dépendance `jaxws-ri` 4.0.5
- `captures/` : WSDL, schéma XSD, tests SoapUI et exécution du client
- `soapui/` : projet SoapUI

## Opérations du service
- `conversion(double mt)` : convertit un montant en euros vers des dirhams (taux fixé à 11)
- `getCompte(int code)` : retourne un compte
- `getComptes()` : retourne la liste des comptes

## Exécution
1. Lancer `ws.ServerJWS` : le service est publié sur `http://localhost:8585/BanqueWS`.
2. Consulter le WSDL : `http://localhost:8585/BanqueWS?wsdl`.
3. Lancer `ws.ClientSOAP` pour appeler le service.