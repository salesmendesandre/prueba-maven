
package es.usal.prograiii.ejemplomaven;

/**
 * La tipica clase persona de todo el cuatrimestre
 * 
 * @author André
 */

public class Persona {
    private double peso;
    private int altura;
    private String nombre;

    /**
     * Contructor de persona con los 3 parametros
     * 
     * @param peso el peso en kg
     * @param altura la autura en cm 
     * @param nombre 
     */
    public Persona(double peso, int altura, String nombre) {
        this.peso = peso;
        this.altura = altura;
        this.nombre = nombre;
    }

    public static Persona fromString(String cadena){
        String[] partes = cadena.split(",");
        if(partes.length!=3){
            throw new IllegalArgumentException("cadena no valida");
        }

        try{
            float peso =  Float.parseFloat(partes[0]);
            int altura = Integer.parseInt(partes[1]);
            return new Persona(peso, altura, partes[2]);
        }catch(Exception e){
           throw new IllegalArgumentException("No se han podido convertir las partes"); 
        }
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
