package model;

import java.time.LocalDate;

public class Consumo {
    private int id;
    private int apartamento;
    private LocalDate dataConsumo;
    private int refrigerante;
    private int aguaComGas;
    private int aguaSemGas;
    private int cerveja;
    private int waffer;
    private int bolacha;
    private int salgadinho;
    private double total;

    // Construtores
    public Consumo() {
        this.dataConsumo = LocalDate.now();
    }

    public Consumo(int apartamento) {
        this();
        this.apartamento = apartamento;
    }

    public Consumo(int id, int apartamento, LocalDate dataConsumo,
                   int refrigerante, int aguaComGas, int aguaSemGas,
                   int cerveja, int waffer, int bolacha, int salgadinho,
                   double total) {
        this.id = id;
        this.apartamento = apartamento;
        this.dataConsumo = dataConsumo;
        this.refrigerante = refrigerante;
        this.aguaComGas = aguaComGas;
        this.aguaSemGas = aguaSemGas;
        this.cerveja = cerveja;
        this.waffer = waffer;
        this.bolacha = bolacha;
        this.salgadinho = salgadinho;
        this.total = total;
    }

    public void calcularTotal() {
        // Preços fixos (mesmos do DAO)
        double PRECO_REFRIGERANTE = 5.00;
        double PRECO_AGUA_GAS = 3.00;
        double PRECO_AGUA_SEM_GAS = 3.00;
        double PRECO_CERVEJA = 5.00;
        double PRECO_WAFFER = 5.00;
        double PRECO_BOLACHA = 5.50;
        double PRECO_SALGADINHO = 5.00;

        this.total = (refrigerante * PRECO_REFRIGERANTE) +
                (aguaComGas * PRECO_AGUA_GAS) +
                (aguaSemGas * PRECO_AGUA_SEM_GAS) +
                (cerveja * PRECO_CERVEJA) +
                (waffer * PRECO_WAFFER) +
                (bolacha * PRECO_BOLACHA) +
                (salgadinho * PRECO_SALGADINHO);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getApartamento() { return apartamento; }
    public void setApartamento(int apartamento) { this.apartamento = apartamento; }

    public LocalDate getDataConsumo() { return dataConsumo; }
    public void setDataConsumo(LocalDate dataConsumo) { this.dataConsumo = dataConsumo; }

    public int getRefrigerante() { return refrigerante; }
    public void setRefrigerante(int refrigerante) { this.refrigerante = refrigerante; }

    public int getAguaComGas() { return aguaComGas; }
    public void setAguaComGas(int aguaComGas) { this.aguaComGas = aguaComGas; }

    public int getAguaSemGas() { return aguaSemGas; }
    public void setAguaSemGas(int aguaSemGas) { this.aguaSemGas = aguaSemGas; }

    public int getCerveja() { return cerveja; }
    public void setCerveja(int cerveja) { this.cerveja = cerveja; }

    public int getWaffer() { return waffer; }
    public void setWaffer(int waffer) { this.waffer = waffer; }

    public int getBolacha() { return bolacha; }
    public void setBolacha(int bolacha) { this.bolacha = bolacha; }

    public int getSalgadinho() { return salgadinho; }
    public void setSalgadinho(int salgadinho) { this.salgadinho = salgadinho; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    @Override
    public String toString() {
        return "Consumo [id=" + id + ", apartamento=" + apartamento +
                ", data=" + dataConsumo + ", total=R$ " + total + "]";
    }
}