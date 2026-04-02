package modelo;

public class Calculador {
    private int numero1;
    private int numero2;

    public Calculador() {
        numero1=0;
        numero2=0;
    }
    
    public void cambiarNumero1( int numero1){
        this.numero1=numero1;
    }
    
    public void cambiarNumero2( int numero2){
        this.numero2=numero2;
    }
    
    public int sumar(){
        return numero1+numero2;
    }
    public int dividir(){
        return numero1/numero2;
    }
    
}