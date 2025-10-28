//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro(4);
        Moto moto1 = new Moto(125);

        carro1.marca = "Renault";
        carro1.modelo = "Sandero";
        carro1.setAno(2014);

        moto1.marca = "Honda";
        moto1.modelo = "Biz";
        moto1.setAno(2021);

        Carro carro2 = new Carro(3);
        Moto moto2 = new Moto(296);

        carro2.marca = "Fiat";
        carro2.modelo = "Strada";
        carro2.setAno(2024);

        moto2.marca = "Kawasaki";
        moto2.modelo = "Ninja 300";
        moto2.setAno(2018);

        System.out.println(carro1.informacoesVeiculo());
        System.out.println(moto1.informacoesVeiculo());

        System.out.println(carro2.informacoesVeiculo());
        System.out.println(moto2.informacoesVeiculo());
    }
}