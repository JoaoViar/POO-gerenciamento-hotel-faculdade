package model;

import java.time.LocalDate;

public class Reserva {

    private int id;
    private int apartamento;
    private String responsavel;
    private String telefone;
    private int quantHospedes;
    private double precoPorHospede;
    private double totalBase;
    private String observacoes;
    private LocalDate dataEntrada;
    private LocalDate dataSaida;
    private double totalConsumo;
    private double totalGeral;

    public Reserva(int id, int apartamento, String responsavel, String telefone, int quantHospedes, double precoPorHospede, double totalBase, String observacoes, LocalDate dataEntrada, LocalDate dataSaida, double totalConsumo, double totalGeral) {
        this.id = id;
        this.apartamento = apartamento;
        this.responsavel = responsavel;
        this.telefone = telefone;
        this.quantHospedes = quantHospedes;
        this.precoPorHospede = precoPorHospede;
        this.totalBase = totalBase;
        this.observacoes = observacoes;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.totalConsumo = totalConsumo;
        this.totalGeral = totalGeral;
    }

    public Reserva() {

    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getApartamento() { return apartamento; }
    public void setApartamento(int apartamento) { this.apartamento = apartamento; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public int getQuantHospedes() { return quantHospedes; }
    public void setQuantHospedes(int quantHospedes) { this.quantHospedes = quantHospedes; }

    public double getPrecoPorHospede() { return precoPorHospede; }
    public void setPrecoPorHospede(double precoPorHospede) { this.precoPorHospede = precoPorHospede; }

    public double getTotalBase() { return totalBase; }
    public void setTotalBase(double totalBase) { this.totalBase = totalBase; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public LocalDate getDataEntrada() { return dataEntrada; }
    public void setDataEntrada(LocalDate dataEntrada) { this.dataEntrada = dataEntrada; }

    public LocalDate getDataSaida() { return dataSaida; }
    public void setDataSaida(LocalDate dataSaida) { this.dataSaida = dataSaida; }

    public double getTotalConsumo() { return totalConsumo; }
    public void setTotalConsumo(double totalConsumo) { this.totalConsumo = totalConsumo; }

    public double getTotalGeral() { return totalGeral; }
    public void setTotalGeral(double totalGeral) { this.totalGeral = totalGeral; }

}