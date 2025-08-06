package org.example;

import org.example.Controller.SnakeAndLadder;
import org.example.Entities.Board;
import org.example.Entities.Player;
import org.example.Interfaces.BoardGame;
import org.example.Strategies.AIPlayerStrategy;
import org.example.Strategies.HumanPlayerStrategy;
import org.example.Strategies.PlayerMoveStrategy;

import java.util.HashMap;
import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        HashMap<Integer,Integer> snake = new HashMap<>();
        HashMap<Integer,Integer> ladder = new HashMap<>();
        Board board = Board.getInstance(10);
        snake.put(73,23);
        ladder.put(23,98);
        snake.put(99,9);
        ladder.put(12,100);
        PlayerMoveStrategy playerMoveStrategy1 = new HumanPlayerStrategy();
        PlayerMoveStrategy playerMoveStrategy2 = new AIPlayerStrategy();
        Player player1 = new Player(1,"shashank",playerMoveStrategy1,0);
        Player player2 = new Player(1,"sushu",playerMoveStrategy2,0);
        BoardGame boardGame = new SnakeAndLadder(board, List.of(player1,player2),snake,ladder);
        boardGame.play();
    }
}
