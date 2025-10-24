package POO3;

public class ContaBancaria {


    private int numeroDaConta;
    private String nome;
    private double saldo;

    public ContaBancaria(int numeroDaConta, String nome){
        this.numeroDaConta = numeroDaConta;
        this.nome = nome;
        this.saldo = 0;
    }

    public void depositar(double valor){
        if(valor > 0){
            saldo += valor;
            System.out.println("----Deposito realizado----");
        }
        else{
            System.out.println("Valor invalido");
        }
    }

    public void sacar(double saque){
        if(saldo >= saque){
            saldo -= saque;
            System.out.println("----Saque realizado----");
        }
        else{
            System.out.println("Saldo de saque indisponivel");
        }
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public String toString(){
        return "ContaBancaria \n" +
                "Titular: " + nome + "\n" +
                "Número: " + numeroDaConta + "\n" +
                "Saldo: R$ " + String.format("%.2f", saldo);
    }
}

