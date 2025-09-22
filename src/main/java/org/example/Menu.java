package org.example;

import DAO.GastoDAO;
import tables.Gasto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);
    public static void inicio(GastoDAO dao){
        int opcion = -1;
        do{
            try{
                System.out.println("\n");
                System.out.println("Bienvenido al sistema de control de finanzas");
                System.out.println("Se encuentra en la sección: Inicio");
                System.out.println("1. Gestionar Gastos");
                System.out.println("2. Gestionar Ingresos");
                System.out.println("3. Gestionar Presupuestos");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opcion:");
                opcion = Integer.parseInt(scanner.nextLine());
                switch(opcion){
                    case 1:
                        Menu.gastos(dao);
                        break;
                    case 2:
                        System.out.println("Ahorita está en desarrollo");
                        break;
                    case 3:
                        System.out.println("Ahorita está en desarrollo tambien");
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion no valida, intente de nuevo.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println("La opcion es: "+opcion);
        }while(opcion != 0);
    }

    private static void gastos(GastoDAO dao){
        int opcion = -1;
        do{
            try{
                List<Gasto> primeros10;
                System.out.println("\n");
                System.out.println("Bienvenido al sistema de control de finanzas");
                System.out.println("Se encuentra en la sección: Gastos");
                System.out.println("1. Añadir un gasto");
                System.out.println("2. Ver todos los gastos");
                System.out.println("3. Ver un gasto mediante ID");
                System.out.println("4. Actualizar un gasto");
                System.out.println("5. Borrar un gasto");
                System.out.println("0. Volver al inicio");
                System.out.print("Seleccione una opcion:");
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion){
                    case 1:
                        System.out.println("Creando un nuuevo gasto.");
                        String[] nombreColumnas = Gasto.getCREATEColumns();
                        String[] data = new String[nombreColumnas.length];
                        for(int i=0;i<nombreColumnas.length;i++){
                            System.out.print(nombreColumnas[i]+": ");
                            data[i] = scanner.nextLine();
                        }
                        Gasto gasto = new Gasto(data[0], new BigDecimal(data[1]), data[2], data[3], java.time.LocalDate.parse(data[4]));
                        System.out.println("Este es el gasto antes de capturar:"+gasto);
                        dao.create(gasto);
                        System.out.println("Gasto añadido correctamente.");
                        break;
                    case 2:
                        System.out.println("Mostrando todos los gastos:");
                        List<Gasto> todosLosGastos = dao.read();
                        for(Gasto g: todosLosGastos){
                            System.out.println(g);
                        }
                        System.out.println("Fin de la lista de gastos.");
                        break;
                    case 3:
                        System.out.println("Gasto mediante ID");
                        System.out.print("Ingrese el ID del gasto a buscar: ");
                        int idBuscar = Integer.parseInt(scanner.nextLine());
                        Optional<Gasto> gastoEncontrado = dao.findById(idBuscar);
                        if(gastoEncontrado.isPresent()) {
                            System.out.println("Gasto encontrado: " + gastoEncontrado.get());
                        }else{
                            System.out.println("No se encontró un gasto con ID " + idBuscar);
                        }
                        break;
                    case 4:
                        System.out.println("Actualizar un gasto mediante ID");
                        System.out.println("Primeros 10:");
                        primeros10 = dao.readFirst10();
                        for(Gasto g: primeros10){
                            System.out.println(g);
                        }
                        System.out.print("Ingrese el ID del gasto a actualizar: ");
                        int idActualizar = Integer.parseInt(scanner.nextLine());
                        Gasto gastoAActualizar = dao.findById(idActualizar).orElseThrow(()->new Exception("No se encontró un gasto con ID "+idActualizar));
                        System.out.println("Gasto a actualizar: "+gastoAActualizar);
                        System.out.print("Nombre del gasto:");
                        gastoAActualizar.setDato_gastos(scanner.nextLine());
                        System.out.print("Cantidad:");
                        gastoAActualizar.setCantidad(scanner.nextLine());
                        System.out.print("Tipo de gasto (o 'null' para quitar):");
                        gastoAActualizar.setTipo_gasto(scanner.nextLine());
                        System.out.print("Forma de pago (EFECTIVO, TARJETA):");
                        gastoAActualizar.setForma_pago(scanner.nextLine());
                        System.out.print("Fecha (YYYY-MM-DD):");
                        gastoAActualizar.setFecha(scanner.nextLine());
                        dao.update(gastoAActualizar);
                        System.out.println("Gasto modificado correctamente.");
                        break;
                    case 5:
                        System.out.println("Borrando un gasto mediante ID");
                        System.out.println("Primeros 10:");
                        primeros10 = dao.readFirst10();
                        for(Gasto g: primeros10){
                            System.out.println(g);
                        }
                        System.out.print("Ingrese el ID del gasto a borrar: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        dao.delete(id);
                        System.out.println("Gasto con ID "+id+" borrado.");
                        break;
                    case 0:
                        System.out.println("Regresando atrás...");
                        break;
                    default:
                        System.out.println("Opcion no valida, intente de nuevo.");
                        break;
                }


            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }while(opcion != 0);

    }
}
