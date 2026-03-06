package Musica;
import java.time.LocalDate;
public class Main {
    public static void main(String args[]){
        Composicion composicion1 = new Composicion("La flaca", 3, 23, "Salsa",
                LocalDate.of(1990,12,5),LocalDate.of(1991,2,24));

        Solicitud solicitud1 = new Solicitud("Juan Carlo", LocalDate.of(1991,5,2),
                LocalDate.of(1991,5,10),"Sony");

        Solicitud solicitud2 = new Solicitud("Miguel Herrera", LocalDate.of(1991,10,20),
                LocalDate.of(1991,10,30),"Sony");

        System.out.println(composicion1);

        composicion1.setInterpretes(solicitud1);
        System.out.println(solicitud1);

        System.out.println(composicion1);

        composicion1.setInterpretes(solicitud2);
        System.out.println(solicitud2);

        System.out.println(composicion1);
    }
}
