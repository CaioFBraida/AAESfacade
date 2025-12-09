package padroesestruturais.facade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveRetornarPendenciaEstoqueCompra() {
        Cliente cliente = new Cliente();
        Estoque.getInstancia().addClientePendente(cliente);

        assertEquals(false, cliente.finalizarCompra());
    }

    @Test
    void deveRetornarPendenciaPagamentoCompra() {
        Cliente cliente = new Cliente();
        Pagamento.getInstancia().addClientePendente(cliente);

        assertEquals(false, cliente.finalizarCompra());
    }

    @Test
    void deveRetornarPendenciaEntregaCompra() {
        Cliente cliente = new Cliente();
        Entrega.getInstancia().addClientePendente(cliente);

        assertEquals(false, cliente.finalizarCompra());
    }

    @Test
    void deveRetornarClienteSemPendenciaCompra() {
        Cliente cliente = new Cliente();

        assertEquals(true, cliente.finalizarCompra());
    }

}

