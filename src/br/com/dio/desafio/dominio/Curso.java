package br.com.dio.desafio.dominio;

public class Curso extends Conteudo {
    private int cargaHoraria;

    public Curso(String titulo, String descricao,  int cargaHoraria) {
        super(titulo, descricao);
        this.cargaHoraria = cargaHoraria;
    }

    public double calcularXp(){
        return defaulXp + cargaHoraria;
    };

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() {
        return "Mentoria{" +
                "titulo=" + getTitulo() + '\'' +
                ", descricao=" + getDescricao() + '\'' +
                ", carga horaria=" + cargaHoraria +
                '}';
    }
}
