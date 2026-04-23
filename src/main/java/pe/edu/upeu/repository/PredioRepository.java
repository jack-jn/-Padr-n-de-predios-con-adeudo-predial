package pe.edu.upeu.repository;

import pe.edu.upeu.model.Predio;

import java.util.ArrayList;
import java.util.List;

public class PredioRepository {

    private List<Predio> listaPredios = new ArrayList<>();

    // CREATE (guardar)
    public void guardar(Predio predio) {
        listaPredios.add(predio);
    }

    // READ (listar)
    public List<Predio> listar() {
        return listaPredios;
    }

    // UPDATE (actualizar)
    public void actualizar(int index, Predio predio) {
        listaPredios.set(index, predio);
    }

    // DELETE (eliminar)
    public void eliminar(int index) {
        listaPredios.remove(index);
    }

    // Buscar por clave catastral
    public Predio buscarPorClave(String clave) {
        for (Predio p : listaPredios) {
            if (p.getClaveCatastral().equalsIgnoreCase(clave)) {
                return p;
            }
        }
        return null;
    }
}