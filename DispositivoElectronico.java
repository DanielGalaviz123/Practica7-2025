package Practica7;

public class DispositivoElectronico {
   protected String modelo;
   protected String fabricante;
   protected double consumoEnergia;
   protected boolean encendido;



    public DispositivoElectronico(String modelo, String fabricante, double consumoEnergia) {
         this.modelo = modelo;
         this.fabricante = fabricante;
         this.consumoEnergia = consumoEnergia;
         this.encendido = false; 
    }


    public void encender(){
        encendido = true;
        System.out.println("El dispositivo " + modelo + " esta encendido.");
    }

    public void apagar(){
        encendido = false;
        System.out.println("El dispositivo " + modelo + " esta apagado.");
    }

    public String obtenerEstado(){
        return encendido ? "Encendido" : "Apagado";
    }



}

    

    