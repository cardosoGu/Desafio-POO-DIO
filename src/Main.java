import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Bootcamp javaDevelop = new Bootcamp("JavaBootcamp", "Learn java easily");

        Curso curso1 = new Curso("POO", "HOW TO DO POO", 3);
        Curso curso2 = new Curso("sintaxe", "java sintaxe", 2);
        Curso curso3 = new Curso("IDE", "how to install IDE",4);
        Mentoria mentoria = new Mentoria("Logical program", "think equals a senior developer", LocalDate.now());

        javaDevelop.getConteudos().add(curso1);
        javaDevelop.getConteudos().add(curso2);
        javaDevelop.getConteudos().add(curso3);
        javaDevelop.getConteudos().add(mentoria);


        Dev dev1 = new Dev("joao");
        dev1.increverBootcamp(javaDevelop);
        dev1.progredir();
        System.out.println(dev1.calcularTotalXp());

        Dev dev2 = new Dev("Pedro");
        dev2.increverBootcamp(javaDevelop);
        System.out.println(dev2.calcularTotalXp());
        System.out.println(dev1);
    }
}