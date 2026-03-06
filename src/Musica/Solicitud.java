package Musica;
import java.time.LocalDate;

public class Solicitud {
    private String nombreInterprete;
    private LocalDate fechaSolicitud;
    private LocalDate fechaAutorizacion;
    private String compañiaGrabacion;

    public Solicitud(String nombreInterprete, LocalDate fechaSolicitud, LocalDate fechaAutorizacion, String compañiaGrabacion) {
        this.nombreInterprete = nombreInterprete;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaAutorizacion = fechaAutorizacion;
        this.compañiaGrabacion = compañiaGrabacion;
    }

    public String getNombreInterprete() {return nombreInterprete;}
    public LocalDate getFechaSolicitud() {return fechaSolicitud;}
    public LocalDate getFechaAutorizacion() {return fechaAutorizacion;}
    public String getCompañiaGrabacion() {return compañiaGrabacion;}

    @Override
    public String toString() {
        return "\nSolicitud{" +
                "\nNombre del interprete= " + nombreInterprete +
                "\nfecha de solicitud= " + fechaSolicitud +
                "\nfecha de autorizacion= " + fechaAutorizacion +
                "\ncompañia que realiza la grabacion= " + compañiaGrabacion +
                "}\n";
    }
}
