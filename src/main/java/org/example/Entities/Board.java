package org.example.Entities;

import lombok.Getter;

import javax.annotation.processing.Generated;

@Getter
public class Board {
    public int[][]grid;
    private static Board board;
    public static Board getInstance(int n)
    {
        if(board==null)
        {
            board = new Board(n);
        }
        return board;
    }
    private Board(int n)
    {
        grid=new int[n][n];
    }
}
