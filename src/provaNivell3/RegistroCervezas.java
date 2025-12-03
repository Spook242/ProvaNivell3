package provaNivell3;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RegistroCervezas {

    private final List<Cerveza> cervezas = new ArrayList<>();

    public void registrar(Cerveza cerveza) {
        cervezas.add(cerveza);
    }

    public List<Cerveza> getAll() {
        return new ArrayList<>(cervezas); // copia defensiva
    }


    public List<Cerveza> filtrarAlcohol(int alcohol) {
        return cervezas.stream()
                .filter(cerveza -> cerveza.getPorcentajeAlcohol() > alcohol)
                .collect(Collectors.toList());
    }

}
