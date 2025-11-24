package Sensores;

import Observers.Observer;
import java.util.ArrayList;
import java.util.List;

public class Sensor {
    private List<Observer> observers = new ArrayList<Observer>();
    protected String tipo;
    protected double valorActual;
    protected double umbralAlerta;

    public Sensor(String tipo, double umbralAlerta) {
        this.tipo = tipo;
        this.umbralAlerta = umbralAlerta;
    }

    public void agregarObserver(Observer observer) {
        observers.add(observer);
        System.out.println("[Sistema] Panel (observer) agregado al sensor de " + this.tipo);
    }

    public void eliminarObserver(Observer observer) {
        observers.remove(observer);
        System.out.println("   [Sistema] Panel (observer) removido del sensor de " + this.tipo);

    }

    protected void notificarObservers() {
        for (Observer observer : observers) {
            observer.actualizar(this);
        }
    }

    // Lógica de negocio: Cambiar el valor dispara la notificación
    public void setValor(double nuevoValor) {
        this.valorActual = nuevoValor;
        System.out.println("\n>> Sensores.Sensor " + tipo + " detectó cambio: " + nuevoValor);
        notificarObservers();
    }

    // Getters para que los observadores extraigan info
    public double getValorActual() { return valorActual; }
    public String getTipo() { return tipo; }
    public double getUmbralAlerta() { return umbralAlerta; }
}
