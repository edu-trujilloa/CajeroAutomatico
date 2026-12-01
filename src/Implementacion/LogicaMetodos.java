package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Interface.Metodos;
import Modelo.Clientes;

public class LogicaMetodos implements Metodos{

	private List<Clientes> lista = new ArrayList<Clientes>();
	
	@Override
	public void darAlta(Clientes cliente) {
		// TODO Auto-generated method stub
		boolean bandera = false;
		for (Clientes clien1 : lista) {
			if (clien1.getNumCuenta() == cliente.getNumCuenta()){
				System.out.println("Ese numero de cuenta ya existe. Intente con otro.");
				bandera = true;
				break;
			}
		}
		if (!bandera) {
			lista.add(cliente);
			System.out.println("Cliente agregado con exito");
			System.out.println("Informacion agregada: " + cliente);
		}
		
		
	}

	@Override
	public Clientes consuSaldo(float numCuenta) {
		// TODO Auto-generated method stub

		Clientes clienEncon = null;
		for (Clientes clien1 : lista) {
			if (clien1.getNumCuenta() == numCuenta) {
				clienEncon = clien1;
				break;
			}
		}
		return clienEncon;
	}
	
	@Override
	public float deposito(float numCuenta,float saldo) {
		// TODO Auto-generated method stub
		float suma = 0;
		Clientes clienEncon = consuSaldo(numCuenta);
		suma = clienEncon.getSaldo() + saldo;
		
		return suma;
	}

	@Override
	public float retiro(float numCuenta, float saldo) {
		// TODO Auto-generated method stub
		float resta = 0;
		Clientes clienEncon = consuSaldo(numCuenta);
		resta = clienEncon.getSaldo() - saldo;
		if(resta <= 0 ) {
			resta = 0;
		}
		return resta;
	}

	@Override
	public List<Clientes> mostrar() {
		// TODO Auto-generated method stub
		return lista;
	}


}
