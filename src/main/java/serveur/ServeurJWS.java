package serveur;

import service.Calculatrice;
import jakarta.xml.ws.Endpoint;
import java.util.Scanner;

public class ServeurJWS {
    public static void main(String[] args) {

        String url = "http://localhost:8080/calculatrice";
        Endpoint endpoint = Endpoint.publish(url, new Calculatrice());


        System.out.println(" Service Calculatrice publié avec succès ");
        System.out.println(" URL WSDL : " + url + "?wsdl");
        System.out.println(" Tapez ENTER pour arrêter le serveur...");



        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();



        endpoint.stop();
        System.out.println("Serveur arrêté proprement.");
    }
}
