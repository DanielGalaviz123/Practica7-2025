package Practica7;

public abstract class Sensor extends DispositivoElectronico {
    protected String unidadMedida;
    protected boolean estaCalibrado;

    
    public Sensor(String unidadMedida, boolean estaCalibrado, String modelo, String fabricante, double consumoEnergia) {
        super(modelo, fabricante, consumoEnergia);
        this.unidadMedida = unidadMedida;
        this.estaCalibrado = estaCalibrado;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public boolean isEstaCalibrado() {
        return estaCalibrado;
    }

   
    public void calibrar() {
        System.out.println("Calibrando el sensor " + modelo + "...");
        this.estaCalibrado = true;
        System.out.println("El sensor " + modelo + " ha sido calibrado correctamente.");
    }

    
    public abstract double leerValor();
}
