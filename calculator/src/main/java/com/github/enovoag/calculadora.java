package com.github.enovoag;
public class calculadora {


  public double dividir(double a, double b) {
    if (b == 0) {
      throw new IllegalArgumentException("No se puede dividir por cero");
    }
    return a / b;
  }
  
}
