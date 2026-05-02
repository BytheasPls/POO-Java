package org.example;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //var game0 = new VideoGame("title", "genero") -> Otra manera de crear una instancia con var
        VideoGame game1 = new VideoGame("Cuphead", "Juego de disparos");
        VideoGame game2 = new VideoGame("Fortnite", "Battle Royale");
        VideoGame game3 = new VideoGame("Clash Royale", "Estrategia");

        game1.longHours(9);
        System.out.println("\n");
        game1.markAskCompleted();
        System.out.println("\n");
        game1.displayGameInfo();
        System.out.println("\n");

        game2.longHours(14);
        game2.longHours(6);
        System.out.println("\n");
//      game2.markAskCompleted();
        System.out.println("\n");
        game2.displayGameInfo();
        System.out.println("\n");

        game3.longHours(3);
        System.out.println("\n");
        game3.markAskCompleted();
        System.out.println("\n");
        game3.displayGameInfo();
    }
}