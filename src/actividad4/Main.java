package actividad4;

public class Main {
public static void main(String[] args) {
	
		Cliente Nicole = new Cliente() ;
		
		Nicole.setDni(49002669);
		Nicole.setNombre("Nicole");
		Nicole.setApellido("Curci");
		Nicole.setTelefono(1171401503);
		Nicole.setMail("nicole.15@gmail.com");
		Nicole.setDireccion("Itaqui 2820");
		Nicole.setLocalidad("soldati");
		Nicole.setCodigoPostal(3578);
		Nicole.setSeguridad(5);
		Nicole.setClase('N');
		Nicole.setTarjeta("master");
		Nicole.setNumTarjeta(347585);
		Nicole.setSaldoEnCuenta(4500);
		Nicole.setDeudaTarjeta(6000);
		
	
		
		System.out.println("DATOS DE LA PERSONA: " + Nicole.getNombre() );
		Nicole.mostrarResumen();
		Nicole.CobroMantenimiento();
		Nicole.interes();
		Nicole.resta();
		Nicole.mostrarResumen();
		System.out.println("CIERRE");
		
	}
}
