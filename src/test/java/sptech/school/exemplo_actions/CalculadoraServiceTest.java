package sptech.school.exemplo_actions;

import org.junit.jupiter.api.Test;
import sptech.school.exemplo_actions.service.CalculadoraService;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraServiceTest {

    private final CalculadoraService service = new CalculadoraService();

    @Test
    void dividir_valido() {
        double resultado = service.dividir(10, 2);
        assertEquals(5.0, resultado, 1e-9);
    }

    @Test
    void dividir_por_zero_deve_lancar() {
        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> service.dividir(1, 0));
        assertEquals("Divisão por zero não permitida", ex.getReason());
    }
}

