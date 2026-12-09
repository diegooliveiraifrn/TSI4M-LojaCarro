
package br.org.edu.ifrn.LojaCarro.services;

import br.org.edu.ifrn.LojaCarro.model.Carro;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CarroServiceTest {

    @Test
    public void saveCarro() {
        Carro carro = new Carro();
        carro.setModelo("modelo");
        carro.setAnoFabricacao(1990);
        carro.setAnoModelo(1991);
        carro.setId(1L);
        carro.setPreco(10000.0);

        assertEquals(true, carro.getAnoFabricacao() > 1980);
        assertEquals(false, carro.getAnoFabricacao() > 2026);
        assertEquals(true, carro.getPreco() > 0);
        assertEquals(true, carro.getId() > 0);
    }
}
