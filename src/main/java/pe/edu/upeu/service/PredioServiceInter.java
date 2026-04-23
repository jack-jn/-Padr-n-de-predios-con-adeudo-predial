package pe.edu.upeu.service;

import pe.edu.upeu.model.Predio;

import java.util.List;

public interface PredioServiceInter {

    // CRUD
    void guardar(Predio predio);

    List<Predio> listar();

    void actualizar(int index, Predio predio);

    void eliminar(int index);

    // Funcionalidades del problema
    List<Predio> filtrarPorMonto(double monto);

    List<Predio> filtrarPorAnios(int anios);

    void actualizarEstadoPago(int index, String estado);
}