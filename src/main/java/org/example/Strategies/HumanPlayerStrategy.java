package org.example.Strategies;

import org.example.Entities.Player;

import java.util.Scanner;

public class HumanPlayerStrategy implements PlayerMoveStrategy {
    @Override
    public int makeMove(int curpos) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please roll dice");
        int dice = sc.nextInt();
        if(curpos+dice<100)
        {
            return curpos+dice;
        }
        else
        {
            System.out.println("invalid move");
            return curpos;
        }
    }
}
