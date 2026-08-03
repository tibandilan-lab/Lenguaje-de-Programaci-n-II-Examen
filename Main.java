package universidad;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner teclado = new Scanner(System.in)) {
            EstudianteDAO dao = new EstudianteDAO();
            
            ArrayList<Estudiante> estudiantes = dao.listar();
            
            int opcion;
            
            do {
                
                System.out.println();
                System.out.println("MENU PRINCIPAL");
                System.out.println("1. Mostrar estudiantes");
                System.out.println("2. Buscar estudiante");
                System.out.println("3. Ordenar por promedio");
                System.out.println("4. Filtrar estudiantes");
                System.out.println("5. Calcular promedio general");
                System.out.println("6. Mostrar cantidad de estudiantes");
                System.out.println("0. Salir");
                
                System.out.print("Ingrese una opcion: ");
                opcion = teclado.nextInt();
                
                switch (opcion) {
                    
                    case 1 -> {
                        System.out.println();
                        System.out.println("LISTA DE ESTUDIANTES");
                        
                        estudiantes.forEach(estudiante ->
                                System.out.println(estudiante)
                        );
                    }
                    
                    case 2 -> {
                        System.out.print("Ingrese el ID: ");
                        int id = teclado.nextInt();
                        
                        Estudiante encontrado = dao.buscar(id);
                        
                        if (encontrado != null) {
                            
                            System.out.println();
                            System.out.println("ESTUDIANTE ENCONTRADO");
                            System.out.println(encontrado);
                            
                        } else {
                            
                            System.out.println("Estudiante no encontrado");
                        }
                    }
                    
                    case 3 -> {
                        estudiantes.sort(
                                Comparator.comparing(
                                        Estudiante::getPromedio
                                ).reversed()
                        );
                        
                        System.out.println();
                        System.out.println("ESTUDIANTES ORDENADOS");
                        
                        estudiantes.forEach(estudiante ->
                                System.out.println(estudiante)
                        );
                    }
                    
                    case 4 -> {
                        System.out.print("Ingrese el promedio minimo: ");
                        double minimo = teclado.nextDouble();
                        
                        System.out.println();
                        System.out.println("ESTUDIANTES FILTRADOS");
                        
                        estudiantes.stream()
                                .filter(estudiante ->
                                        estudiante.getPromedio() >= minimo
                                )
                                .forEach(estudiante ->
                                        System.out.println(estudiante)
                                );
                    }
                    
                    case 5 -> {
                        if (estudiantes.isEmpty()) {
                            
                            System.out.println("No existen estudiantes");
                            
                        } else {
                            
                            double suma = estudiantes.stream()
                                    .mapToDouble(
                                            Estudiante::getPromedio
                                    )
                                    .sum();
                            
                            CalculoPromedio calculo =
                                    (s, cantidad) -> s / cantidad;
                            
                            double promedioGeneral =
                                    calculo.calcular(
                                            suma,
                                            estudiantes.size()
                                    );
                            
                            System.out.println(
                                    "Promedio general: "
                                            + promedioGeneral
                            );
                        }
                    }
                    
                    case 6 -> System.out.println(
                            "Cantidad de estudiantes: "
                                    + estudiantes.size()
                    );
                    
                    case 0 -> System.out.println("Programa finalizado");
                    
                    default -> System.out.println("Opcion incorrecta");
                }
                
            } while (opcion != 0);
        }
    }
}