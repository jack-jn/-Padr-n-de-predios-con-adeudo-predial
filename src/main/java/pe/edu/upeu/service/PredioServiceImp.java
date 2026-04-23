package pe.edu.upeu.service;

import pe.edu.upeu.enums.EstadoPago;
import pe.edu.upeu.model.Predio;
import pe.edu.upeu.repository.PredioRepository;

import java.util.ArrayList;
import java.util.List;

public class PredioServiceImp implements PredioServiceInter {

    private PredioRepository repository = new PredioRepository();

    // CRUD

    @Override
    public void guardar(Predio predio) {
        repository.guardar(predio);
    }

    @Override
    public List<Predio> listar() {
        return repository.listar();
    }

    @Override
    public void actualizar(int index, Predio predio) {
        repository.actualizar(index, predio);
    }

    @Override
    public void eliminar(int index) {
        repository.eliminar(index);
    }

    // FILTRO POR MONTO
    @Override
    public List<Predio> filtrarPorMonto(double monto) {
        List<Predio> resultado = new ArrayList<>();

        for (Predio p : repository.listar()) {
            if (p.getMontoAdeudado() >= monto) {
                resultado.add(p);
            }
        }

        return resultado;
    }

    // FILTRO POR AÑOS
    @Override
    public List<Predio> filtrarPorAnios(int anios) {
        List<Predio> resultado = new ArrayList<>();

        for (Predio p : repository.listar()) {
            if (p.getAniosDeuda() >= anios) {
                resultado.add(p);
            }
        }

        return resultado;
    }

    // ACTUALIZAR ESTADO DE PAGO
    @Override
    public void actualizarEstadoPago(int index, String estado) {
        Predio predio = repository.listar().get(index);

        if (estado.equalsIgnoreCase("PAGADO")) {
            predio.setEstadoPago(EstadoPago.PAGADO);
            predio.setMontoAdeudado(0); // si paga, deuda = 0
            predio.setAniosDeuda(0);
        } else {
            predio.setEstadoPago(EstadoPago.PENDIENTE);
        }

        repository.actualizar(index, predio);
    }
}