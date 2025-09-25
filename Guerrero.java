public class Guerrero extends Personaje {
    public Guerrero(String nombre, int nivel, String secreto) {
        super(nombre, nivel, secreto);
    }

    @Override
    public void accionEspecial() {
        System.out.println(getNombre() + " se va con su espada y ataca al Hechicero ");
    }
}