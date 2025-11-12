package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.bus.CXFBusFactory;
import org.apache.cxf.transport.servlet.CXFNonSpringServlet;
import org.apache.cxf.jaxws.EndpointImpl;

public class Server {
    public static void main(String[] args) {
        // Initialiser le bus CXF
        Bus bus = CXFBusFactory.getDefaultBus();

        // Créer l'implémentation du service
        HelloServiceImpl implementor = new HelloServiceImpl();

        // Publier le service SOAP avec Jetty intégré
        String address = "http://localhost:8080/services/hello";
        EndpointImpl endpoint = (EndpointImpl) Endpoint.publish(address, implementor);

        System.out.println("Service SOAP démarré sur " + address + "?wsdl");
    }
}
