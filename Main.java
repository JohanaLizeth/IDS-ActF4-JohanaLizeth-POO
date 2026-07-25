import java.util.ArrayList;
import java.util.List;

// CLASE ABSTRACTA: El molde genérico de la jerarquía
// =========================================================================
abstract class Producto { // 'abstract' impide que se creen objetos directos
    protected String nombre;
    protected double precioInicial;

    public Producto(String nombre, double precioInicial) {
    // Constructor público para que el sistema inicie los valores comunes
        this.nombre = nombre;
        this.precioInicial = precioInicial;
    }
    // Método abstracto: no tiene código ({}), obliga a la subclase a definirlo
    public abstract double calcularPrecioFinal();

    // Método común 
    public void mostrarDetalles() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio Inicial: $" + precioInicial);
    }
}
// SUBCLASE ÚNICA: Especialización de Producto 'extends'
// =========================================================================
class Vehiculo extends Producto { // 'extends' conecta a Vehiculo con la clase padre Producto (Herencia)
    private double impuesto; // Atributo propio y privado de esta subclase

    public Vehiculo (String nombre, double precioInicial, double impuesto) {
        super(nombre, precioInicial); // 'super' transfiere el nombre y precio al constructor del padre
        this.impuesto = impuesto;
    }

    @Override // avisa al compilador que se reescribe el método abstracto del padre
    public double calcularPrecioFinal() {
        // Aplica el polimorfismo calculando el precio con su impuesto específico
        return this.precioInicial + this.impuesto;
    }
    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles(); // Llama a la impresión básica de la clase padre
        System.out.println("Impuesto aplicado: $" + impuesto);
        System.out.println("Precio Final: $" + calcularPrecioFinal());
    }
}
// CLASE PRINCIPAL: Punto de entrada para la ejecución
// =========================================================================
public class Main { // 'public class Main' es el punto de inicio para arrancar
    public static void main(String[] args) {
        // Colección de almacenamiento basada en la superclase abstracta 'Producto'
        List<Producto> listaInventario = new ArrayList<>();

        // DEMOSTRACIÓN DE POLIMORFISMO:
        // Se guarda el objeto dentro de la lista genérica 'Producto'
        listaInventario.add(new Vehiculo ("Automovil", 150000.0, 27899.0));

        System.out.println("=== SISTEMA DE GESTIÓN DE INVENTARIOS CON POLIMORFISMO ===");

        // El ciclo trata al objeto como 'Producto' y Java ejecuta el comportamiento
        for (Producto prod : listaInventario) {
            prod.mostrarDetalles();
            System.out.println("----------------------------------------");
        }
    }
}
