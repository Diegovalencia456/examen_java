public class Explorador extends Personaje {
    public Explorador(String nombre, int nivel, String secreto) {
        super(nombre, nivel, secreto);
    }

    @Override
    public void accionEspecial() {
        System.out.println(getNombre() + " va por todo el bosque sigilosamente y clava una flecha al guerrero");
    }
}