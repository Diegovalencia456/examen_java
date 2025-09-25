public class Hechicero extends Personaje {
    public Hechicero(String nombre, int nivel, String secreto) {
        super(nombre, nivel, secreto);
    }

    @Override
    public void accionEspecial() {
        System.out.println(getNombre() + " lanza un hechizo super poderoso y mata al Guerrero y lanza su encantamiento mas fuerte al Explorador" );
    }
}

