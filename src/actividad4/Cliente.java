package actividad4;

public class Cliente {
	
	int dni;
	String nombre;
	String apellido;
	
	int telefono;
	String mail;
	String direccion;
	String localidad;
	int codigoPostal;
	
	int seguridad;
	char clase;
	String tarjeta;
	int numTarjeta;
	double saldoEnCuenta;
	double deudaTarjeta;
	
	
	
	public Cliente() {
	}
	public Cliente(int dni, String nombre, String apellido, int telefono, String mail, String direccion,
			String localidad, int codigoPostal, int seguridad, char clase, String tarjeta, int numTarjeta,
			double saldoEnCuenta, double deudaTarjeta) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
		this.telefono = telefono;
		this.mail = mail;
		this.direccion = direccion;
		this.localidad = localidad;
		this.codigoPostal = codigoPostal;
		this.seguridad = seguridad;
		this.clase = clase;
		this.tarjeta = tarjeta;
		this.numTarjeta = numTarjeta;
		this.saldoEnCuenta = saldoEnCuenta;
		this.deudaTarjeta = deudaTarjeta;
	}
	public int getDni() {
		return dni;
	}
	public void setDni(int dni) {
		this.dni = dni;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public int getTelefono() {
		return telefono;
	}
	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getLocalidad() {
		return localidad;
	}
	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}
	public int getCodigoPostal() {
		return codigoPostal;
	}
	public void setCodigoPostal(int codigoPostal) {
		this.codigoPostal = codigoPostal;
	}
	public int getSeguridad() {
		return seguridad;
	}
	public void setSeguridad(int seguridad) {
		this.seguridad = seguridad;
	}
	public char getClase() {
		return clase;
	}
	public void setClase(char clase) {
		this.clase = clase;
	}
	public String getTarjeta() {
		return tarjeta;
	}
	public void setTarjeta(String tarjeta) {
		this.tarjeta = tarjeta;
	}
	public int getNumTarjeta() {
		return numTarjeta;
	}
	public void setNumTarjeta(int numTarjeta) {
		this.numTarjeta = numTarjeta;
	}
	public double getSaldoEnCuenta() {
		return saldoEnCuenta;
	}
	public void setSaldoEnCuenta(double saldoEnCuenta) {
		this.saldoEnCuenta = saldoEnCuenta;
	}
	public double getDeudaTarjeta() {
		return deudaTarjeta;
	}
	public void setDeudaTarjeta(double deudaTarjeta) {
		this.deudaTarjeta = deudaTarjeta;
	}
	
	public void CobroMantenimiento() {
		
		double suma;
		suma = deudaTarjeta + 5000;
		deudaTarjeta = suma;
		System.out.println("Tu deuda es: "+ suma);
	}
	public void interes() {
		
		double multi;
		multi = saldoEnCuenta * 1.10 ;
		saldoEnCuenta = multi;
		System.out.println("10% más sumado a tu cuenta: "+multi);
		
	}
	public void resta() {
		double cierreDeMes;
		cierreDeMes = saldoEnCuenta - deudaTarjeta;
		System.out.println("Tenes que pagar: "+ cierreDeMes);
		
	}
	@Override
	public String toString() {
		return "Cliente [dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono=" + telefono
				+ ", mail=" + mail + ", direccion=" + direccion + ", localidad=" + localidad + ", codigoPostal="
				+ codigoPostal + ", seguridad=" + seguridad + ", clase=" + clase + ", tarjeta=" + tarjeta
				+ ", numTarjeta=" + numTarjeta + ", saldoEnCuenta=" + saldoEnCuenta + ", deudaTarjeta=" + deudaTarjeta
				+ "]";
	}
	public void mostrarResumen() {
		System.out.println(toString() );
		
	}
	
}