public class Moto extends Veiculo{
    private int cilindrada;

    public Moto(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public String informacoesVeiculo() {
        return marca + " " + modelo + " - " + getAno() + " - " +  cilindrada + " cilindradas.";

    }
}
