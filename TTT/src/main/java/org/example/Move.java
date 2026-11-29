package org.example;

public class Move {

    private  Player player;
    private  int col;
    private int row;

    public Move(Player player, int row, int col)
    {
        this.player = player;
        this.row = row;
        this.col = col;
    }

    public  Player getPlayer()
    {
        return player;
    }

    public int getRow()
    {
        return  row;
    }
    public  int getCol()
    {
        return col;
    }

}
