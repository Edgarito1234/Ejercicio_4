
public class Main {
    public static void main(String[] args) {
        Libro libro = new Libro();
        libro.setTitulo("Cien años de soledad");
        libro.setAutor("Gabriel García Márquez");
        
        Revista revista = new Revista();
        revista.setTitulo("National Geographic");
        revista.setEditor("National Geographic Partners");
        
        System.out.println("... INFORMACIÓN DEL LIBRO ...");
        libro.mostrarInfo();
        libro.leer();
        
        System.out.println("\n... INFORMACIÓN DE LA REVISTA ...");
        revista.mostrarInfo();
        revista.leer();
        
        Object[] publicaciones = {libro, revista};
        
        System.out.println("\n... RECORRIENDO PUBLICACIONES ...");
        for (int i = 0; i < publicaciones.length; i++) {
            System.out.println("\nPublicación " + (i + 1) + ":");
            
            if (publicaciones[i] instanceof Libro) {
                Libro l = (Libro) publicaciones[i];
                System.out.println("Es un libro: " + l.getTitulo());
                l.mostrarInfo();
                l.leer();
            } else if (publicaciones[i] instanceof Revista) {
                Revista r = (Revista) publicaciones[i];
                System.out.println("Es una revista: " + r.getTitulo());
                r.mostrarInfo();
                r.leer();
            }
        }
    }
}
