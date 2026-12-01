package Modelo;

public class Clientes {

	private float numCuenta;
	private String nombre;
	private String correo;
	private float saldo;
	
	
	@Override
	public String toString() {
		return "Clientes [numCuenta=" + numCuenta + ", nombre=" + nombre + ", correo=" + correo + ", saldo=" + saldo
				+ "]";
	}
	
	
	public Clientes(float numCuenta, String nombre, String correo, float saldo) {
		this.numCuenta = numCuenta;
		this.nombre = nombre;
		this.correo = correo;
		this.saldo = saldo;
	}


	public float getNumCuenta() {
		return numCuenta;
	}
	public void setNumCuenta(float numCuenta) {
		this.numCuenta = numCuenta;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public float getSaldo() {
		return saldo;
	}
	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}
}
