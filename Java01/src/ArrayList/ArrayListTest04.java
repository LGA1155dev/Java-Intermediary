package ArrayList;

import java.util.ArrayList;

public class ArrayListTest04 {

   static class Jogador {
        private String name;
        private String posicao;

        public Jogador() {}

        public Jogador(String name, String posicao) {
            this.name = name;
            this.posicao = posicao;
        }

       public String getName() {
           return name;
       }

       public void setName(String name) {
           this.name = name;
       }

       public String getPosicao() {
           return posicao;
       }

       public void setPosicao(String posicao) {
           this.posicao = posicao;
       }

       @Override
        public String toString() {
            return "Jogador {" +
                    "name='" + name + '\'' +
                    ", posicao='" + posicao + '\'' +
                    '}';
        }

    }

    public static void main(String[] args) {
        ArrayList<Jogador> jogadores = new ArrayList<>();
        jogadores.add(new Jogador("caça rato", "Meia"));
        jogadores.add(new Jogador("Ribamar", "Atacante"));
        jogadores.add(new Jogador("Robinho", "Centro-Avante (de mulher)"));
        jogadores.add(new Jogador("Romario", "Ponta-Direita"));

        for (Jogador jogador : jogadores) {
            System.out.println(jogador.name + " - " + jogador.posicao );
        }
    }
}
