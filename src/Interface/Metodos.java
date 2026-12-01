package Interface;

import java.util.List;

import Modelo.Clientes;

public interface Metodos {

	public void darAlta(Clientes cliente);
	
	public Clientes consuSaldo(float saldo);
	
	public List<Clientes> mostrar();
	
	public float retiro(float numCuenta, float saldo);

	public float deposito(float numCuenta, float saldo);


}
