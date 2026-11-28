package rpg.test;
import rpg.dominio.Inventario;
import rpg.dominio.Heroi;
import rpg.dominio.Arma;

import java.nio.file.attribute.UserPrincipalNotFoundException;

public class InventarioTest01 {
    public static void main(String[] args) {
        Heroi max = new Heroi();

        max.nome = "Max";
        max.vida = 100;
        max.ataque = 15;

        Inventario inventario = new Inventario();
        inventario.quantidadePocoes = 3;

        Arma espada = new Arma();
        espada.nome = "Espada de Ferro";
        espada.bonusAtaque = 8;
        espada.preco = 150;

        inventario.armaEquipada = espada;
        max.inventario = inventario;

        System.out.printf("""
                Heroí %s
                
                [Vida]: %d
                [Ataque]: %d
                [Poções]: %d 
                [Arma Equipada]: %s 
                [Bonus de Ataque]: + %d pontos
                [Preço da Arma]: %d moedas de ouro
                """, max.nome, max.vida, max.ataque, max.inventario.quantidadePocoes, max.inventario.armaEquipada.nome, max.inventario.armaEquipada.bonusAtaque, max.inventario.armaEquipada.preco);
    }
}
