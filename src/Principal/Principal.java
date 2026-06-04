package Principal;
import Vista.MenuConsola;

public class Principal {

	public static void main(String[] args) {
		String archivoDatos = "contenidos.csv"; 
        
        System.out.println("[Sistema] Inicializando persistencia de datos...");
        
        //Instanciamos la vista de interacción pasándole la ruta del archivo
        MenuConsola sistema = new MenuConsola(archivoDatos);
        
        //Encendemos el bucle del menú principal de la aplicación
        sistema.desplegarMenu();
	}
}
