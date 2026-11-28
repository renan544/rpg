package rpg.test;
import rpg.dominio.Heroi;
import rpg.dominio.Inventario;

public class HeroiTest01 {
    public static void main(String[] args) {
        Heroi aizza = new Heroi();
        Heroi nina = new Heroi();
        Inventario inventario = new Inventario ();

        aizza.nome = "Aizza";
        aizza.vida = 100;
        aizza.ataque = 18;
        aizza.defesa = 5;
        aizza.inventario.armaEquipada.nome = "Espada de Ouro";
        aizza.inventario.armaEquipada.bonusAtaque = 7;
        aizza.calcularDano(10);

        nina.nome = "Nina";
        nina.vida = 80;
        nina.ataque = 20;
        nina.defesa = 3;
        nina.inventario.armaEquipada.nome = "Espada de Ferro";
        nina.inventario.armaEquipada.bonusAtaque = 5;

        int aizzaAtaqueTotal = aizza.calcularAtaqueTotal();
        int aizzaDanoCausado = aizza.calcularDano(10);
        int ninaAtaqueTotal = nina.calcularAtaqueTotal();

        System.out.printf("""
                Heroí %s
                
                [Vida]: %d
                [Ataque Base]: %d
                [Defesa]: %d
                [Bonus de ataque]: %d
                [Ataque Total]: %d
                [Dano Causado]: %d
                """, aizza.nome, aizza.vida, aizza.ataque, aizza.defesa, aizza.inventario.armaEquipada.bonusAtaque, aizzaAtaqueTotal, aizzaDanoCausado);
        System.out.println("-----------------------");
        System.out.printf("""
                Herói %s
                
                [Vida]: %d
                [Ataque Base]: %d
                [Defesa]: %d
                [Bonus de ataque]: %d
                [Ataque Total]: %d
                """, nina.nome, nina.vida, nina.ataque, nina.defesa, nina.inventario.armaEquipada.bonusAtaque, ninaAtaqueTotal);
    }
}
