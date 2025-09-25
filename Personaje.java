public abstract class Personaje {
    private final String nombre;
    private final int nivel;
    private final String secreto;
    
    public Personaje(String nombre, int nivel, String secreto) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.secreto = secreto;
    }
    public String getNombre() {
        return nombre;
    }
    public int getNivel() {
        return nivel;
    }
    protected String revelarSecreto() {
        return " El secreto de " + nombre + " es: " + secreto;
    }
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + "/ Nivel: " + nivel);
    }
    public abstract void accionEspecial();
}