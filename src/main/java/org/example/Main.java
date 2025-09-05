package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Simple CLI to run Game of Life. */
public class Main {
    public static void main(String[] args) throws Exception {
        int generations = args.length >= 1 ? Integer.parseInt(args[0]) : 10;
        List<Position> initial = new ArrayList<>();

        if (args.length >= 2) {
            Path path = Path.of(args[1]);
            if (!Files.exists(path)) {
                System.err.println("Fichier introuvable: " + path);
                System.exit(1);
            }
            try (BufferedReader br = new BufferedReader(new FileReader(path.toFile()))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) continue;
                    String[] parts = line.split("\\s+");
                    if (parts.length != 2) continue;
                    int x = Integer.parseInt(parts[0]);
                    int y = Integer.parseInt(parts[1]);
                    initial.add(new Position(x, y));
                }
            }
        } else {
// Démo: un glider centré près de l'origine
            initial = List.of(
                    new Position(1, 0),
                    new Position(2, 1),
                    new Position(0, 2), new Position(1, 2), new Position(2, 2)
            );
        }

        GameOfLife life = new GameOfLife(initial);

// Fenêtre d'affichage (modifiable)
        int minX = -10, maxX = 10, minY = -10, maxY = 10;

        System.out.println("Génération 0");
        System.out.println(life.renderWindow(minX, maxX, minY, maxY));
        for (int g = 1; g <= generations; g++) {
            life.step();
            System.out.println("\nGénération " + g);
            System.out.println(life.renderWindow(minX, maxX, minY, maxY));
        }
    }
}