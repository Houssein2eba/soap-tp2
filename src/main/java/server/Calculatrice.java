package server;



import jakarta.jws.WebService;
import service.ICalculatrice;

@WebService(endpointInterface = "service.ICalculatrice")
public class Calculatrice implements ICalculatrice{
    public Calculatrice() {
        // TODO Auto-generated method stub
    }

    @Override
    public double somme(double a, double b) {
      // TODO Auto-generated method stub
      return a+b;
    }

    @Override
    public double soustraction(double a, double b) {
      return a-b;
    }

    @Override
    public double multiplication(double a, double b) {
      return a*b;  
    }

    @Override
    public double division(double a, double b) {
      if(b==0)
        throw new IllegalArgumentException("Division par zéro");
      return a/b;
    }
}