package org.example.Entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.Strategies.PlayerMoveStrategy;

@Getter
@AllArgsConstructor
public class Player {
    int id;
    String name;
    PlayerMoveStrategy playerMoveStrategy;
    int curpos;
    public int makeMove(int curpos)
    {
        return playerMoveStrategy.makeMove(curpos);
    }
    public void setCurpos(int curpos)
    {
        this.curpos=curpos;
    }
}
