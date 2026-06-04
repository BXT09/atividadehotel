package entitie;

import applications.FormaPagamento;

public class Pagamento {
    private FormaPagamento formaPagamento;

    public Pagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public boolean validarPagamento() {
        return true;
    }
}