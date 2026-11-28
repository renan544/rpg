package rpg.test;
import rpg.dominio.Jogo;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;

public class JogoTest01 {
    public static void main(String[] args) {
        Jogo jogo = new Jogo();
        Heroi aizza = new Heroi();
        Monstro louco = new Monstro();

        jogo.titulo = "A Jornada em Eldoria!";

        aizza.nome = "Aizza";
        aizza.vida = 15;

        louco.nome = "Louco";
        louco.vida = 30;

        String heroiEstaVivo = aizza.isVivo() ? "Vivo" : "Morto";
        String monstroEstaVivo = louco.isVivo() ? "Vivo" : "Morto";

        System.out.printf("""
                Bem Vindo ao RPG %s
                Jogador: %s
                [status]: %s
                [vida]: %d
                
                Monstro %s
                [status]: %s
                [vida]: %d
                """, jogo.titulo, aizza.nome, heroiEstaVivo, aizza.vida, louco.nome, monstroEstaVivo, louco.vida);
    }
}
