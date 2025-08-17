package org.gic.io;

import org.gic.Game;
import org.gic.domain.Position;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

public final class Cli {
    private final Scanner in;
    private final PrintStream out;

    public Cli(InputStream in, PrintStream out) {
        this.in = new Scanner(in);
        this.out = out;
    }

    public void run() {
        out.println("Welcome to Minesweeper!");
        while (true) {
            int size = promptForInt("Enter the size of the grid (e.g. 4 for a 4x4 grid): ", 2, 26);
            int maxMines = (int)Math.floor(size * size * 0.35);
            int mines = promptForInt("Enter the number of mines to place on the grid (maximum is 35% of the total squares): ",
                    1, Math.max(1, maxMines));

            Game game = new Game(size, mines, new Random());
            BoardRenderer renderer = new BoardRenderer();
            CoordinateParser parser = new CoordinateParser();

            out.println("\nHere is your minefield:");
            out.print(renderer.render(game.board()));

            while (game.status() == Game.Status.IN_PROGRESS) {
                out.print("\nSelect a square to reveal (e.g. A1, or Q to quit): ");
                String token = in.nextLine();
                if (token == null) return;
                token = token.trim();
                if (token.equalsIgnoreCase("Q")) {
                    out.println("Bye!");
                    return;
                }

                Position pos = parser.parse(token, game.board().size());
                if (pos == null) {
                    out.println("Invalid input. Try again (e.g. C3).");
                    continue;
                }

                String msg = game.reveal(pos);
                out.println(msg + "\n");
                out.println("Here is your updated minefield:");
                out.print(renderer.render(game.board()));
            }

            if (game.status() == Game.Status.WON) {
                out.println("Congratulations, you have won the game!");
            } else {
                out.println("Oh no, you detonated a mine! Game over.");
            }

            out.print("Press ENTER to play again, or type Q to quit: ");
            String again = in.nextLine();
            if (again != null && again.trim().equalsIgnoreCase("Q")) {
                out.println("Thanks for playing!");
                return;
            }
        }
    }

    private int promptForInt(String prompt, int min, int max) {
        while (true) {
            out.println();
            out.print(prompt + "\n");
            String line = in.nextLine();
            try {
                int v = Integer.parseInt(line.trim());
                if (v < min || v > max) {
                    out.printf("Please enter a number between %d and %d.%n", min, max);
                } else return v;
            } catch (Exception e) {
                out.println("Please enter a valid number.");
            }
        }
    }
}
