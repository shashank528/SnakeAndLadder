package org.example.Strategies;

public class AIPlayerStrategy implements PlayerMoveStrategy{
    @Override
    public int makeMove(int curpos) {
        int nextMove = (int)(Math.random() * 6) + 1;
        if(curpos+nextMove<=100)
            return curpos+nextMove;
        else
            return curpos;
    }
}
