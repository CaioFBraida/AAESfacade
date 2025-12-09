package padroesestruturais.facade;

public class Cliente {

    public boolean finalizarCompra() {
        return CheckoutFacade.verificarPendenciasCompra(this);
    }
}

