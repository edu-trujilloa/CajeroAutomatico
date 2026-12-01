package Main;

import java.util.Scanner;

import Implementacion.LogicaMetodos;
import Modelo.Clientes;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner lectura = null;
		
		float numCuenta;
		String nombre;
		String correo;
		float saldo;
		int menuPrin;
		LogicaMetodos imp = new LogicaMetodos();
		
		Clientes cli;
		Clientes cli2= new Clientes(02, "Carlos Trujillo", "edu@gmail.com", 0);
		imp.darAlta(cli2);
		

		try {
			do{
				System.out.println("\n--CAJERO AUTOMATICO--");
				System.out.println("Elija una opcion:");
				System.out.println("1--- ALTA DE CLIENTE");
				System.out.println("2--- CONSULTAR SALDO POR NUMERO DE CUENTA");
				System.out.println("3--- DEPOSITO EN EFECTIVO");
				System.out.println("4--- RETIRO EN EFECTIVO");
				System.out.println("5--- MOSTRAR INFORMACION DE TODOS LOS USUARIOS");
				System.out.println("6--- SALIR");
				System.out.println("7--- OPCION NUEVA PARA GITHUB");
				System.out.println("8--- OPCION PARA RAMA DESARROLLO");
				lectura = new Scanner(System.in);
				menuPrin = lectura.nextInt();
				
				switch(menuPrin) {
				
				// ALTA DE CLIENTE
				case 1:
					try {
						System.out.println("\n--ALTA CLIENTE");
						System.out.println("Ingrese numero de cuenta de cliente:");
						lectura = new Scanner(System.in);
						numCuenta = lectura.nextFloat();
						
						System.out.println("Ingrese nombre de cliente:");
						lectura = new Scanner(System.in);
						nombre = lectura.nextLine();
						
						System.out.println("Ingrese correo de cliente:");
						lectura = new Scanner(System.in);
						correo = lectura.nextLine();
						
						
						cli = new Clientes(numCuenta, nombre, correo, 0);
						imp.darAlta(cli);
					}catch (Exception e) {
						System.out.println("Error de ingreso.");
					}
					
					
					break;
				
				// CONSULTAR SALDO POR NUMERO DE CUENTA
				case 2:
					System.out.println("\n--CONSULTAR SALDO POR NUMERO DE CUENTA--");
					try {
						if(imp.mostrar().size() > 0) {
							System.out.println("Ingresa el numero de cuenta del cliente:");
							lectura = new Scanner(System.in);
							numCuenta = lectura.nextFloat();
							cli = imp.consuSaldo(numCuenta);
							if (cli == null) {
								System.out.println("No hay informacion para mostrar. Intente mas tarde.");
							}
							else {
								System.out.println("La informacion del cliente es la siguiente: ");
								System.out.println(cli);
							}
						}
						else {
							System.out.println("No hay informacion para mostrar. Intente mas tarde.");
						}
					}catch (Exception e) {
						System.out.println("Ingresa un dato valido.");
					}
					
					break;
//					
//				// DEPOSITO EN EFECTIVO
				case 3:
					System.out.println("\n--DEPOSITO EN EFECTIVO--");
					try {
						if(imp.mostrar().size() > 0) {
							System.out.println("Ingresa el numero de cuenta del cliente:");
							lectura = new Scanner(System.in);
							numCuenta = lectura.nextFloat();
							cli = imp.consuSaldo(numCuenta);
							if (cli == null) {
								System.out.println("No hay informacion para mostrar. Intente mas tarde.");
							}
							else {
								System.out.println("La informacion del cliente es la siguiente: ");
								System.out.println(cli);
								System.out.println("Ingrese la cantidad a depositar para este usuario: " 
								+ cli.getNombre() + " con numero de cuenta: " + cli.getNumCuenta() + " saldo actual: $" + cli.getSaldo());
								lectura = new Scanner(System.in);
								saldo = lectura.nextFloat();
								if (saldo > 0) {
									float saldoN = imp.deposito(numCuenta,saldo);
									cli.setSaldo(saldoN);
									System.out.println("La informacion del cliente con el saldo actualizado es la siguiente: ");
									System.out.println(cli);
								}
								else {
									System.out.println("Ingresa una cantidad mayor a 0");
								}
								
							}
						}
						else {
							System.out.println("No hay informacion para mostrar. Intente mas tarde.");
						}
					}catch (Exception e) {
						System.out.println("Ingresa un dato valido.");
					}
					break;
//				
//				// RETIRO EN EFECTIVO
				case 4:
					System.out.println("\n--RETIRO EN EFECTIVO--");
					try {
						if(imp.mostrar().size() > 0) {
							System.out.println("Ingresa el numero de cuenta del cliente:");
							lectura = new Scanner(System.in);
							numCuenta = lectura.nextFloat();
							cli = imp.consuSaldo(numCuenta);
							if (cli == null) {
								System.out.println("No hay informacion para mostrar. Intente mas tarde.");
							}
							else {
								System.out.println("La informacion del cliente es la siguiente: ");
								System.out.println(cli);
								System.out.println("Ingrese la cantidad a retirar para este usuario: " 
								+ cli.getNombre() + " con numero de cuenta: " + cli.getNumCuenta() + " saldo actual: $" + cli.getSaldo());
								lectura = new Scanner(System.in);
								saldo = lectura.nextFloat();
								if(saldo > cli.getSaldo()) {
									System.out.println("No se puede retirar una cantidad mayor a lo que se tiene guardado, intente con una cantidad mas baja");
								}
								else {
									if(saldo >0) {
										float saldoN = imp.retiro(numCuenta,saldo);
										cli.setSaldo(saldoN);
										System.out.println("La informacion del cliente con el saldo actualizado es la siguiente: ");
										System.out.println(cli);
									}
									else {
										System.out.println("Ingresa una cantidad mayor a 0");
									}
								}

								
							}
						}
						else {
							System.out.println("No hay informacion para mostrar. Intente mas tarde.");
						}
					}catch (Exception e) {
						System.out.println("Ingresa un dato valido.");
					}
					
					break;
//					
				case 5:
					if (imp.mostrar().size() > 0) {
						System.out.println("\nLa informacion actual de los usuarios es:");
						System.out.println(imp.mostrar());
					}
					else {
						System.out.println("No hay informacion para mostrar, intente más tarde.");
					}

					break;
					
//				// SALIR
				case 6:
					System.out.println("Ha seleccionado salir. Vuelva pronto");
					break;
				}
			}while(menuPrin >0 && menuPrin < 6);
			
		}catch (Exception e) {
			System.out.println("\nIngrese datos validos");
		}
		
	}

}
