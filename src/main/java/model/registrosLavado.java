package model;

import java.sql.Date;
import java.sql.Time;

public class registrosLavado {
    private int registroID;
    private int vehiculoID;
    private int servicioID;
    private Date fechaLavado;
    private Time horaInicio;
    private Time horaFin;
    private double precioTotal;

    public registrosLavado() {
    }

    public registrosLavado(int registroID, int vehiculoID, int servicioID, Date fechaLavado, Time horaInicio, Time horaFin, double precioTotal) {
        this.registroID = registroID;
        this.vehiculoID = vehiculoID;
        this.servicioID = servicioID;
        this.fechaLavado = fechaLavado;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.precioTotal = precioTotal;
    }

    public int getRegistroID() {
        return registroID;
    }

    public void setRegistroID(int registroID) {
        this.registroID = registroID;
    }

    public int getVehiculoID() {
        return vehiculoID;
    }

    public void setVehiculoID(int vehiculoID) {
        this.vehiculoID = vehiculoID;
    }

    public int getServicioID() {
        return servicioID;
    }

    public void setServicioID(int servicioID) {
        this.servicioID = servicioID;
    }

    public Date getFechaLavado() {
        return fechaLavado;
    }

    public void setFechaLavado(Date fechaLavado) {
        this.fechaLavado = fechaLavado;
    }

    public Time getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Time horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Time getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Time horaFin) {
        this.horaFin = horaFin;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    @Override
    public String toString() {
        return "registrosLavado{" +
                "registroID=" + registroID +
                ", vehiculoID=" + vehiculoID +
                ", servicioID=" + servicioID +
                ", fechaLavado=" + fechaLavado +
                ", horaInicio=" + horaInicio +
                ", horaFin=" + horaFin +
                ", precioTotal=" + precioTotal +
                '}';
    }
}
