# Proyecto Equipo 05: ProyectoGasolinera

Sistema de gestión para gasolinera desarrollado en Java con Programación Orientada a Objetos (POO) y interfaz web en HTML, CSS y JavaScript.

4 Integrantes del equipo
* **FranLuque** - Líder de Git
* **Iván Rey** - Refactorización Java
* **Rodrigo Suárez** - Desarrollo Web
* **Mario Vargas** - Pruebas y Documentación


# Mejoras realizadas en el código (Antes y Después)

**Antes**

package Gasolinera;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GasolineraMain {

	public static void main(String[] args) throws IOException {
		
		BufferedReader entrada = new BufferedReader (new InputStreamReader(System.in));
		
		String NombreCliente,modeloCoche,matriculaCoche = null,NombreCombustible,tipoComida = null, tipoLavado = null;
		String DNI = null;
		Boolean dnivalido = false, matriculaValido = false, quiereComida = false, comprarMas = false;;
		double CantidadLitro;
		int quiereComidas = 0,quiereMas = 0;
		
		
		Cliente c1 = new Cliente();
		Vehiculo v1 = new Vehiculo();
		Combustible com1 = new Combustible();
		Comida comida1 = new Comida();
		Lavadero l1 = new Lavadero();
		SorteoGasolinera sg1 = new SorteoGasolinera();
		
		System.out.println("\n¿Cual es tu nombre?");
		NombreCliente = entrada.readLine();
		
		c1.setNombre(NombreCliente);
		
		System.out.println(c1.getNombre());
		
		do {
		System.out.println("\n¿Cual es tu DNI?");
		try {
			DNI = entrada.readLine();
			if (DNI == null) {
				System.out.println("No has introducido ninguna letra");
				dnivalido = false;
            }
			
			if (!DNI.matches("\\d{8}[a-zA-Z]")) {
                System.out.println("El DNI debe tener exactamente 8 números seguidos de 1 letra.");
                dnivalido = false;
            }
			
			if (DNI.matches("\\d{8}[a-zA-Z]")) {
                System.out.println("El DNI es correcto.");
                dnivalido = true;
            }

		} catch (IOException e) {
			System.out.println("Has introducido incorretamente");
			e.printStackTrace();
		}
		}while (!dnivalido);
		
		c1.setDni(DNI);
		
		System.out.println("\nNombre: "+c1.getNombre()+"\nDNI: "+c1.getDni());
		
		System.out.println("\n¿Cual es tu modelo que coche?");
		modeloCoche = entrada.readLine();
		
		v1.setModelo(modeloCoche);
		
		do {
			System.out.println("\n¿Cual es tu matricula de tu coche?");
			try {
				matriculaCoche = entrada.readLine();
				if (matriculaCoche == null) {
					System.out.println("No has introducido ninguna letra");
					matriculaValido = false;
	            }
				
				if (!matriculaCoche.matches("\\d{4}[a-zA-Z]{3}")) {
	                System.out.println("La matricula debe tener exactamente 4 números seguidos de 3 letras.");
	                matriculaValido = false;
	            }
				
				if (matriculaCoche.matches("\\d{4}[a-zA-Z]{3}")) {
	                System.out.println("La matricula es correcto.");
	                matriculaValido = true;
	            }

			} catch (IOException e) {
				System.out.println("Has introducido incorretamente");
				e.printStackTrace();
			}
			}while (!matriculaValido);
		
		v1.setMatricula(matriculaCoche);
		
		System.out.println("\nModelo: "+v1.getModelo()+"Matricula: "+v1.getMatricula());
		
		System.out.println("\nInformacion Completa Del Usuario y Su Coche:\nNombre: "+c1.getNombre()+"\nDNI: "+c1.getDni()+"\nModelo: "+v1.getModelo()+"\nMatricula: "+v1.getMatricula());
		
		
		System.out.println("\n¿Que tipo de combustible quieres?");
		System.out.println("1.Diesel");
		System.out.println("2.Gasolina");
		System.out.println("3.Cerrar");
		NombreCombustible = entrada.readLine();
		
		com1.setNombre(NombreCombustible);
		
		com1.tipoCombustible();
		
		System.out.println("¿Cuantos Litros deseas introducir?");
		CantidadLitro = Integer.parseInt(entrada.readLine());
		
		if(NombreCombustible.equals("Diesel")) {
			com1.comprobarRepostarDiesel(CantidadLitro);
		}else if(NombreCombustible.equals("Gasolina")) {
			com1.comprobarRepostarGasolina(CantidadLitro);
		}
		
		if(NombreCombustible.equals("Diesel")) {
			com1.repostarDiesel(CantidadLitro);
		}else if(NombreCombustible.equals("Gasolina")) {
			com1.repostarGasolina(CantidadLitro);
		}
		
		if(NombreCombustible.equals("Diesel")) {
			System.out.println(com1.getPrecioLitroDiesel()); 
			System.out.println(com1.getPrecioDiesel()); 
		}else if(NombreCombustible.equals("Gasolina")) {
			System.out.println(com1.getPrecioLitroGasolina());
			System.out.println(com1.getPrecioGasolina());
		}
		
		System.out.println("¿Deseas comprar algun aperitivo o comida?(1 = SI y 2 = NO)");
		quiereComidas = Integer.parseInt(entrada.readLine());
		if(quiereComidas == 1) {
			quiereComida = true;
		}else if(quiereComidas == 2){
			quiereComida = false;
		}
		
		comida1.comprobarQuiereComida(quiereComida);
		
		if(quiereComida) {
			tipoComida = entrada.readLine();
		}
		
		if(quiereComida){
		comida1.preciosComidas(comprarMas,quiereMas,tipoComida);
		}
		
		if(quiereComida) {
		System.out.println(comida1.getPrecioTotal());
		}
		
		System.out.println("\n¿Que tipo de lavado quieres?");
		System.out.println("1.Basico");
		System.out.println("2.Plus");
		System.out.println("3.Premium");
		tipoLavado = entrada.readLine();
		
		l1.calcularPrecioLavadero(tipoLavado);
		
		System.out.println(l1.getPrecio());
		
		System.out.println("\n¡¡Vamos a ver si has obtenido un numero para el sorteo y si te ha tocado!!");
		
		sg1.participarSorteo(CantidadLitro);
		
		sg1.SorteoNumero();
		
		System.out.println("Muchas Gracias Por Venir a Nuestra Gasolina Box Express");
		
		
		
	
		
		
		
		
		
		
		
		}

}


**Después**

package gasolinerajava_refactorizada;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GasolineraMain {

    public static void main(String[] args) throws IOException {

        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

        String NombreCliente, modeloCoche, matriculaCoche = null, NombreCombustible, tipoComida = null, tipoLavado = null;
        String DNI = null;
        boolean dnivalido = false, matriculaValido = false, quiereComida = false, comprarMas = false;
        double CantidadLitro = 0;
        int quiereComidas = 0, quiereMas = 0;

        Cliente c1 = new Cliente();
        Vehiculo v1 = new Vehiculo();
        Combustible com1 = new Combustible();
        Comida comida1 = new Comida();
        Lavadero l1 = new Lavadero();
        SorteoGasolinera sg1 = new SorteoGasolinera();

        System.out.println("\n¿Cual es tu nombre?");
        NombreCliente = entrada.readLine();
        c1.setNombre(NombreCliente);
        System.out.println(c1.getNombre());

        do {
            System.out.println("\n¿Cual es tu DNI?");
            try {
                DNI = entrada.readLine();
                if (DNI == null) {
                    System.out.println("No has introducido ninguna letra");
                    dnivalido = false;
                } else if (!DNI.matches("\\d{8}[a-zA-Z]")) {
                    System.out.println("El DNI debe tener exactamente 8 números seguidos de 1 letra.");
                    dnivalido = false;
                } else {
                    System.out.println("El DNI es correcto.");
                    dnivalido = true;
                }
            } catch (IOException e) {
                System.out.println("Has introducido incorretamente");
                e.printStackTrace();
            }
        } while (!dnivalido);

        c1.setDni(DNI);
        System.out.println("\nNombre: " + c1.getNombre() + "\nDNI: " + c1.getDni());

        System.out.println("\n¿Cual es tu modelo que coche?");
        modeloCoche = entrada.readLine();
        v1.setModelo(modeloCoche);

        do {
            System.out.println("\n¿Cual es tu matricula de tu coche?");
            try {
                matriculaCoche = entrada.readLine();
                if (matriculaCoche == null) {
                    System.out.println("No has introducido ninguna letra");
                    matriculaValido = false;
                } else if (!matriculaCoche.matches("\\d{4}[a-zA-Z]{3}")) {
                    System.out.println("La matricula debe tener exactamente 4 números seguidos de 3 letras.");
                    matriculaValido = false;
                } else {
                    System.out.println("La matricula es correcto.");
                    matriculaValido = true;
                }
            } catch (IOException e) {
                System.out.println("Has introducido incorretamente");
                e.printStackTrace();
            }
        } while (!matriculaValido);

        v1.setMatricula(matriculaCoche);
        System.out.println("\nModelo: " + v1.getModelo() + "\nMatricula: " + v1.getMatricula());

        System.out.println("\nInformacion Completa Del Usuario y Su Coche:"
                + "\nNombre: " + c1.getNombre()
                + "\nDNI: " + c1.getDni()
                + "\nModelo: " + v1.getModelo()
                + "\nMatricula: " + v1.getMatricula());

        System.out.println("\n¿Que tipo de combustible quieres?");
        System.out.println("1.Diesel");
        System.out.println("2.Gasolina");
        System.out.println("3.Cerrar");
        NombreCombustible = entrada.readLine();

        com1.setNombre(NombreCombustible);
        com1.tipoCombustible();

        System.out.println("¿Cuantos Litros deseas introducir?");
        try {
            CantidadLitro = Integer.parseInt(entrada.readLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: debes introducir un número entero.");
        }

        if (NombreCombustible.equalsIgnoreCase("Diesel")) {
            com1.comprobarRepostarDiesel(CantidadLitro);
            com1.repostarDiesel(CantidadLitro);
            System.out.println(com1.getPrecioLitroDiesel());
            System.out.println(com1.getPrecioDiesel());
        } else if (NombreCombustible.equalsIgnoreCase("Gasolina")) {
            com1.comprobarRepostarGasolina(CantidadLitro);
            com1.repostarGasolina(CantidadLitro);
            System.out.println(com1.getPrecioLitroGasolina());
            System.out.println(com1.getPrecioGasolina());
        }

        System.out.println("¿Deseas comprar algun aperitivo o comida?(1 = SI y 2 = NO)");
        try {
            quiereComidas = Integer.parseInt(entrada.readLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: opción no válida.");
        }

        switch (quiereComidas) {
            case 1:
                quiereComida = true;
                break;
            case 2:
                quiereComida = false;
                break;
            default:
                quiereComida = false;
                break;
        }

        comida1.comprobarQuiereComida(quiereComida);

        if (quiereComida) {
            tipoComida = entrada.readLine();
            comida1.preciosComidas(comprarMas, quiereMas, tipoComida);
            System.out.println(comida1.getPrecioTotal());
        }

        System.out.println("\n¿Que tipo de lavado quieres?");
        System.out.println("1.Basico");
        System.out.println("2.Plus");
        System.out.println("3.Premium");
        tipoLavado = entrada.readLine();

        l1.calcularPrecioLavadero(tipoLavado);
        System.out.println(l1.getPrecio());

        System.out.println("\n¡¡Vamos a ver si has obtenido un numero para el sorteo y si te ha tocado!!");
        SorteoGasolinera.participarSorteo(CantidadLitro);
        sg1.SorteoNumero();

        System.out.println("Muchas Gracias Por Venir a Nuestra Gasolina Box Express");
    }
}
