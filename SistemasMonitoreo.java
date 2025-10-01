package Practica7;

import java.util.ArrayList;

public class SistemasMonitoreo {
    public static void main(String[] args) {
        ArrayList<Sensor> listaSensores = new ArrayList<>();

        listaSensores.add(new SensorTemperatura("Celsius", false, "TMP-1000", "Sensores.", 5.0));
        listaSensores.add(new SensorTemperatura("Celsius", true, "TMP-400", "Sensores.", 8.0));
        listaSensores.add(new SensorTemperatura("Celsius", false, "TMP-1212", "Sensores.", 9.0));

        listaSensores.add(new SensorPresion("hPa", false, "PRS-500", "Bosch", 5.0));
        listaSensores.add(new SensorPresion("hPa", false, "PRS-300", "Siemens", 5.5));

        listaSensores.add(new SensorAceleracion("m/s^2", false, "ACC-200", "Bosch", 4.0));
        listaSensores.add(new SensorAceleracion("m/s^2", false, "ACC-0214", "Intel", 4.5));

        for (Sensor s : listaSensores) {
            System.out.println("==================================");
            System.out.println("Probando sensor: " + s.getClass().getSimpleName());

            s.encender();    
            s.calibrar();    
            double lectura = s.leerValor(); 
            System.out.println("Lectura retornada: " + lectura + " " + s.getUnidadMedida());

            s.apagar();      
            
        }
        

    }
    
}
