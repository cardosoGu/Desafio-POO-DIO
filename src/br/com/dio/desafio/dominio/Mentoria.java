package br.com.dio.desafio.dominio;

import java.time.LocalDate;

public class Mentoria extends Conteudo {

    private LocalDate data;
    public Mentoria(String titulo, String descricao, LocalDate dataInicio) {
        super(titulo, descricao);
        this.data = dataInicio;
    }

    @Override
    public double calcularXp() {
       return defaulXp + 20d;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Mentoria{" +
                "titulo=" + getTitulo() + '\'' +
                ", descricao=" + getDescricao() + '\'' +
                ", data=" + data +
                '}';
    }

}
