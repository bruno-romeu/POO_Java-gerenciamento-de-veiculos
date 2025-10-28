public class Carro extends Veiculo {
    public int numeroPortas;

    public Carro(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }

    @Override
    public String informacoesVeiculo() {
        return marca + " " + modelo + " - " + getAno() + " - " +  numeroPortas + " Portas.";
    }
}
