package service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService

public interface ICalculatrice {

@WebMethod
  public double somme(@WebParam(name="a") double a, @WebParam(name="b") double b);
  public double soustraction(@WebParam(name="a") double a,@WebParam(name="b") double b);
  public double multiplication(@WebParam(name="a") double a,@WebParam(name="b") double b);
  public double division(@WebParam(name="a") double a,@WebParam(name="b") double b);
}