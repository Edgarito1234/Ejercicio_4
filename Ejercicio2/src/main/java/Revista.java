
public class Revista {
    private String titulo;
    private String editor;
    
    public Revista() {
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getEditor() {
        return editor;
    }
    
    public void setEditor(String editor) {
        this.editor = editor;
    }
    
    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Editor: " + editor);
    }
    
    public void leer() {
        System.out.println("Estás hojeando una revista");
    }
}
