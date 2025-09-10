package practica4;

public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        
        Pelicula pelicula1 = new Pelicula("El Padrino", "Francis Ford Coppola", 1972, "Drama", 175);
        Pelicula pelicula2 = new Pelicula("Pulp Fiction", "Quentin Tarantino", 1994, "Crimen", 154);
        Pelicula pelicula3 = new Pelicula("Avengers", "Joss Whedon", 2012, "Acción", 143);
        
        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);
        catalogo.agregarPelicula(pelicula3);
        
        System.out.println(catalogo.getPeliculas());

        System.out.println(catalogo.buscarPeliculaPorTitulo("Pulp Fiction"));
        
        catalogo.buscarPeliculaPorTitulo("Pulp Fiction");
    }
}