package Modelo;

// Subclase Documental que extiende de ContenidoAudiovisual
public class Documental extends ContenidoAudiovisual {
    private String tema;
    private Investigador detective;

    //Constructor para Documentales NUEVOS 
    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    //CONSTRUCTOR PARA ARCHIVOS (Usa el ID exacto recuperado del CSV)
    public Documental(int id, String titulo, int duracionEnMinutos, String genero, String tema, Investigador detective) {
        super(id, titulo, duracionEnMinutos, genero);
        this.tema = tema;
        this.detective = detective;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }
    
    public Investigador getDetective() {
        return detective;
    }
    
    public void setDetective(Investigador investigador) {
        this.detective = investigador;
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Documental:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Tema: " + this.tema);
        
     // Si el investigaror no es nulo muestra su nombre de lo contrario muestra "Anonimo"
        String nombreInvestigador = (detective != null) ? detective.getNombre() : "Anonimo";
        System.out.println("Investigador: " + nombreInvestigador);
        System.out.println();
    }
}
