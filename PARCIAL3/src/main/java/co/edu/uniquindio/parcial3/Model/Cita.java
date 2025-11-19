package co.edu.uniquindio.parcial3.Model;

import java.util.Date;

public class Cita {

    private Date fecha;
    private Paciente paciente;
    private Medico medico;
    private double precio;

    public Cita(Date fecha, Medico medico, Paciente paciente, double precio) {
        this.fecha = fecha;
        this.paciente = paciente;
        this.medico = medico;
        this.precio = precio;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
