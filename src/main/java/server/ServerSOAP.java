package server;

import jakarta.xml.ws.Endpoint;
import service.EtudiantWService;

public class ServerSOAP {
    public static void main(String[] args) {
        String url="http://localhost:8086/";
        Endpoint.publish(url,new EtudiantWService());
        System.out.println(url);
    }
}