package Practica7;

import java.util.Random;

public class SensorAceleracion extends Sensor {
    private double valorEjeX;
    private double valorEjeY;
    private double valorEjeZ;

    public SensorAceleracion(String unidadMedida, boolean estaCalibrado,String modelo, String fabricante, double consumoEnergia) {
        super(unidadMedida, estaCalibrado, modelo, fabricante, consumoEnergia);

        this.valorEjeX = 0.0;
        this.valorEjeY = 0.0;
        this.valorEjeZ = 0.0;
    }

    @Override
    public double leerValor() {
        Random rand = new Random();

        
        valorEjeX = -10.0 + (rand.nextDouble() * 20.0);
        valorEjeY = -10.0 + (rand.nextDouble() * 20.0);
        valorEjeZ = -10.0 + (rand.nextDouble() * 20.0);

       
        double magnitud = Math.sqrt(Math.pow(valorEjeX, 2) + Math.pow(valorEjeY, 2) + Math.pow(valorEjeZ, 2));

        
        System.out.println("Lectura de aceleracion: ");
        System.out.println("Eje X: " + valorEjeX + " " + getUnidadMedida());
        System.out.println("Eje Y: " + valorEjeY + " " + getUnidadMedida());
        System.out.println("Eje Z: " + valorEjeZ + " " + getUnidadMedida());
        System.out.println("Magnitud: " + magnitud + " " + getUnidadMedida());

        return magnitud;
    }

 
    public double getValorEjeX() { 
        return valorEjeX;
     }
    public double getValorEjeY() { 
        return valorEjeY; 
    }
    public double getValorEjeZ() { 
        return valorEjeZ; 
    }
}
