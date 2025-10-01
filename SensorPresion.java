package Practica7;

import java.util.Random;

public class SensorPresion extends Sensor {
    private double valorActual;

    public SensorPresion(String unidadMedida, boolean estaCalibrado,String modelo, String fabricante, double consumoEnergia) {
        super(unidadMedida, estaCalibrado, modelo, fabricante, consumoEnergia);
        this.valorActual = 0.0; 
    }

    @Override
    public double leerValor() {
        Random rand = new Random();
        
        valorActual = 900.0 + (rand.nextDouble() * 200.0);
        System.out.println("Lectura de presión: " + valorActual + " " + getUnidadMedida());
        return valorActual;
    }

    public double getValorActual() {
        return valorActual;
    }
}
