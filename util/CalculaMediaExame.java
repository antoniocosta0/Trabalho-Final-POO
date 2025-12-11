package util;

import model.Exame;

@FunctionalInterface
public interface CalculaMediaExame {
    double extrairValor(Exame e);
}
