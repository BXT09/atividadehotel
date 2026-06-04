package applications;

import entitie.Hospede;
import entitie.Quarto;

public class SistemaHotel {
    public static void main(String[] args) {
        Hospede hospede = new Hospede("João", "joao@email.com");
        Quarto quarto = new Quarto(101, 200, true);

        if (!quarto.isDisponivel()) {
            System.out.println("Nenhum quarto disponível.");
            return;
        }

        Reserva reserva = new Reserva(hospede, quarto, 6);

        System.out.println("Valor Total: R$ " + reserva.calcularValorTotal());

        Cliente.Pagamento pagamento = new Cliente.Pagamento(FormaPagamento.CARTAO);

        if (!pagamento.validarPagamento()) {
            System.out.println("Cliente.entitie.Pagamento recusado.");
        } else {
            System.out.println("entitie.Reserva confirmada.");
        }
    }
}