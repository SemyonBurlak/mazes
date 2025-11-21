package backend.academy;

import backend.academy.maze.game.Game;
import lombok.experimental.UtilityClass;

@UtilityClass public class Main {
    public static void main(String[] args) {
        Game game = new Game(System.in, System.out);
        game.init();
    }
}


