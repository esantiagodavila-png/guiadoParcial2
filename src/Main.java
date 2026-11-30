//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Paso 1: comprobar un módulo y sus getters
        Modulo prueba = new Modulo("Prueba", "Java", 50, false);
        System.out.println("=== Prueba de getters ===");
        System.out.println("Nombre: " + prueba.getNombre());
        System.out.println("Progreso: " + prueba.getProgreso());
        System.out.println("Terminado: " + prueba.isTerminado());
        System.out.println(prueba.mostrarInformacion());
        System.out.println();

        // Crear el arreglo de cinco módulos
        Modulo[] modulos = new Modulo[5];
        modulos[0] = new Modulo("Autenticación", "Java", 100, true);
        modulos[1] = new Modulo("Inventario", "Java", 75, false);
        modulos[2] = new Modulo("Reportes", "Python", 100, true);
        modulos[3] = new Modulo("Pagos", "JavaScript", 40, false);
        modulos[4] = new Modulo("Notificaciones", "Kotlin", 20, false);

        // Asociación: el analizador recibe el arreglo en el constructor
        Analizador analizador = new Analizador(modulos);

        System.out.println("=== Listado de módulos ===");
        System.out.println(analizador.listarModulos());

        System.out.println("Módulos terminados: " + analizador.contarTerminados());
        System.out.printf("Progreso promedio: %.2f%%%n", analizador.calcularProgresoPromedio());
        System.out.println();

        // Búsqueda de un módulo existente
        System.out.println("=== Búsqueda ===");
        Modulo encontrado = analizador.buscarModulo("Autenticación");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        } else {
            System.out.println("Autenticación no encontrado");
        }

        // Búsqueda de un módulo inexistente
        Modulo noExiste = analizador.buscarModulo("Facturación");
        if (noExiste == null) {
            System.out.println("Facturación: no existe (retornó null)");
        } else {
            System.out.println("Encontrado: " + noExiste.mostrarInformacion());
        }
        System.out.println();

        // Desafío adicional
        System.out.println("=== Desafío ===");
        Modulo menor = analizador.obtenerMenorProgreso();
        if (menor != null) {
            System.out.println("Módulo con menor progreso: " + menor.mostrarInformacion());
        }
    }
}