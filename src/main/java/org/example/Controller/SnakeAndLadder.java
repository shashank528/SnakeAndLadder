package org.example.Controller;

import lombok.AllArgsConstructor;
import org.example.Entities.Board;
import org.example.Entities.Player;
import org.example.Interfaces.BoardGame;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@AllArgsConstructor
public class SnakeAndLadder implements BoardGame {
    Board board;
    List<Player> players;
    HashMap<Integer,Integer> snake;
    HashMap<Integer,Integer> ladder;

    @Override
    public void play() {
        Queue<Player> q = new LinkedList<>();
        int position=1;
        for(Player player:players)
        {
            q.add(player);
        }
        while(q.size()>1)
        {
             Player rem = q.remove();
             System.out.println("please roll dice "+rem.getName());
             int nextmove = rem.makeMove(rem.getCurpos());

                 int nextpos = calculateNextPosition(nextmove);
                 if(nextpos==100)
                 {
                     System.out.println(rem.getName()+" wins the game at "+position);
                     position++;
                 }
                 else
                 {
                     rem.setCurpos(nextpos);
                     q.add(rem);
                     System.out.println("next pos made by "+rem.getName()+" "+nextmove);
                 }

        }
    }

    private int calculateNextPosition(int nextmove) {
        if(snake.containsKey(nextmove) || ladder.containsKey(nextmove))
        {

            while(snake.containsKey(nextmove)||ladder.containsKey(nextmove))
            {
                if(snake.containsKey(nextmove))
                {
                    nextmove = snake.get(nextmove);
                }
                else
                {
                    nextmove = ladder.get(nextmove);
                }
            }
        }
        return nextmove;
    }
}
