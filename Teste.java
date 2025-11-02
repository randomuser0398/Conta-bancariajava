public class Teste {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria(600);

        System.out.println("Saldo atual: " + minhaConta.consultarSaldo());
        System.out.println("Limite cheque especial: " + minhaConta.consultarChequeEspecial());

        minhaConta.sacar(700);
        System.out.println("Saldo após saque: " + minhaConta.consultarSaldo());
        System.out.println("Cheque especial restante: " + minhaConta.consultarChequeEspecial());
        System.out.println("Está usando o cheque especial? " + minhaConta.estaUsandoChequeEspecial());

        minhaConta.depositar(200);
        System.out.println("Saldo após depósito: " + minhaConta.consultarSaldo());
        System.out.println("Está usando cheque especial? " + minhaConta.estaUsandoChequeEspecial());
    }
}

class ContaBancaria {
    // 1. Atributos privados
    private double saldo;
    private double chequeEspecial;
    private boolean usandoChequeEspecial;

    // 2. Construtor
    public ContaBancaria(double depositoInicial) {
        saldo = depositoInicial;
        if (depositoInicial <= 500) {
            chequeEspecial = 50;
        } else {
            chequeEspecial = depositoInicial * 0.5;
        }
        usandoChequeEspecial = false;
    }

    // 3. Métodos de consulta
    public double consultarSaldo() {
        return saldo;
    }

    public double consultarChequeEspecial() {
        return chequeEspecial;
    }

    public boolean estaUsandoChequeEspecial() {
        return usandoChequeEspecial;
    }

    // 4. Depósito
    public void depositar(double valor) {
        saldo += valor;

        // Se estava usando cheque especial e o saldo voltou ao positivo, desativa
        if (usandoChequeEspecial && saldo > 0) {
            usandoChequeEspecial = false;
        }
    }

    // 5. Saque
    public void sacar(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
        } else {
            double restante = valor - saldo;
            if (restante <= chequeEspecial) {
                saldo = 0;
                chequeEspecial -= restante;
                usandoChequeEspecial = true;
            } else {
                System.out.println("Saldo insuficiente");
            }
        }
    }

    // 6. Pagar boleto
    public void pagarBoleto(double valor) {
        sacar(valor);
    }
}
