package Practica7;

import java.util.Random;

public class SensorTemperatura extends Sensor {
    private double valorActual;

    public SensorTemperatura(String unidadMedida, boolean estaCalibrado,String modelo, String fabricante, double consumoEnergia) {
        super(unidadMedida, estaCalibrado, modelo, fabricante, consumoEnergia);
        this.valorActual = 0.0; 
    }

    @Override
    public double leerValor() {
        Random rand = new Random();
        valorActual = 20.0 + (rand.nextDouble() * 15.0);
        System.out.println("Temperatura actual: " + valorActual + " " + getUnidadMedida());
        return valorActual;
    }

    public double getValorActual() {
        return valorActual;
    }
}
