package practica4;

import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Pelicula> peliculas;
    
    public Catalogo() {
        peliculas = new ArrayList<Pelicula>();
    }
    
    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }
    
    public int getNumeroPeliculas() {
        return peliculas.size();
    }

    public String getPeliculas() {
        if (peliculas.isEmpty()) {
            return "El catálogo está vacío";
        }
        String resultado = "";
        for (int i = 0; i < peliculas.size(); i++) {
            resultado += peliculas.get(i).getInformacion() + "\n\n";
        }
        return resultado;
    }

    public String buscarPeliculaPorTitulo(String titulo) {
        for (int i = 0; i < peliculas.size(); i++) {
            if (peliculas.get(i).getTitulo().equalsIgnoreCase(titulo)) {
                return peliculas.get(i).getInformacion();
            }
        }
        return "No se encontró la película con título: " + titulo;
    }
    
    public String toString() {
        return "Catálogo con " + peliculas.size() + " películas";
    }
}