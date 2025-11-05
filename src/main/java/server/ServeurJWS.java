package server;

public class ServeurJWS {
    public static void main( String[] args )
    {
        Calculatrice c=new Calculatrice();
        System.out.println( "a+b= "+c.somme(1,2));
        jakarta.xml.ws.Endpoint.publish("http://localhost:8080/calculatrice", c);
    }
}