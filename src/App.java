import java.util.concurrent.Callable;
import java.util.function.Supplier;

public class App {
    public static void main(String[] args) throws Exception {

        App app = new App();

        medirTiempoSupplier(() -> {
            app.runFibonaci();
            return null;
        });

        medirTiempoSupplier(() -> {
            app.runFibonaciTD();
            return null;
        });

        medirTiempoSupplier(() -> {
            app.runFibonaciBU();
            return null;
        });
        medirTiempoSupplier(() -> {
            app.runFibonaciOptimo();
            return null;
        });

    }      
    

    public void runFibonaci(){

        Fibonacc fibonaci = new Fibonacc();
        int n = 47;
        long resultado = fibonaci.fibonaci(n);
        System.out.println("Fibonaci of " +  n + " is " + resultado);
    }

    public static<T> T medirTiempo(Callable<T> funcion) throws Exception {
        long inicio = System.nanoTime();

        T resultado = funcion.call();

        long finalizar = System.nanoTime();

        long duracion =  finalizar - inicio;
        System.out.println("Tiempo de ejecucion " + duracion/1_000_000_000 + " segundos");
        return resultado;
    }

    public void runFibonaciTD(){

        Fibonacc fibonaci = new Fibonacc();
        int n = 47;
        long resultado = fibonaci.fibonaciTD(n);
        System.out.println("FibonaciTD of " +  n + " is " + resultado);
    }

    public void runFibonaciBU(){

        Fibonacc fibonaci = new Fibonacc();
        int n = 47;
        long resultado = fibonaci.fibonacBU(n);
        System.out.println("FibonaciBU of " +  n + " is " + resultado);
    }

    public void runFibonaciOptimo(){

        Fibonacc fibonaci = new Fibonacc();
        int n = 47;
        long resultado = fibonaci.fibonacOptimo(n);
        System.out.println("FibonaciOptimo of " +  n + " is " + resultado);
    }



    public static<T> T medirTiempoSupplier(Supplier<T> funcion) {
        
        long inicio = System.nanoTime();

        T resultado = funcion.get();

        long finalizar = System.nanoTime();

        long duracion =  finalizar - inicio;
        System.out.println("Tiempo de ejecucion " + duracion + " nanosegundos"); //1_000_000_000
        return resultado;
    }
}
