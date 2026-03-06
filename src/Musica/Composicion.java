package Musica;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Composicion {
    private String titulo;
    private int duracionMinutos;
    private int duracionSegundos;
    private String generoMusical;
    private LocalDate fechaRegisto;
    private LocalDate fechaEstreno;
    private List<Solicitud> interpretes;

    public Composicion(String titulo, int duracionMinutos, int duracionSegundos,
                       String generoMusical, LocalDate fechaRegisto, LocalDate fechaEstreno) {
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
        this.duracionSegundos = duracionSegundos;
        this.generoMusical = generoMusical;
        this.fechaRegisto = fechaRegisto;
        this.fechaEstreno = fechaEstreno;
        this.interpretes = new ArrayList<>();
    }

    public void setInterpretes(Solicitud interprete) {
        interpretes.add(interprete);
    }

    public String getTitulo() {return titulo;}
    public int getDuracionMinutos() {return duracionMinutos;}
    public int getDuracionSegundos() {return duracionSegundos;}
    public String getGeneroMusical() {return generoMusical;}
    public LocalDate getFechaRegisto() {return fechaRegisto;}
    public LocalDate getFechaEstreno() {return fechaEstreno;}

    @Override
    public String toString() {
        return "Composicion{" +
                "\ntitulo= " + titulo +
                "\nDuracion= " + duracionMinutos + "min "+
                 duracionSegundos + "seg"+
                "\ngenero musical= " + generoMusical +
                "\nfecha de registo= " + fechaRegisto +
                "\nfecha de estreno= " + fechaEstreno +
                "\ninterpretes=" + interpretes +
                "}\n";
    }
}
