package com.example.game2048;
import java.util.*;
public class Board {
    private int size;
    private int[][] grid;
    private int score;

    //constructor
    public Board(int size) {
        this.size = size;
        this.grid = new int[size][size];
        this.score = 0;
    }

    //getters so frntend can read
    public int getSize() {
        return size;
    }

    public int[][] getGrid() {
        return grid;
    }

    public int getScore() {
        return score;
    }

    //initialize by placing two random tiles
    public void init() {
        addRandomTile();
        addRandomTile();

    }

    //Add a random tile(2 or 4 ) in an empty spot
    public void addRandomTile() {
        List<int[]> empties = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == 0) {
                    empties.add(new int[]{i, j});
                }

            }
        }
        if (empties.isEmpty()) {
            return;
        }
        int[] pos = empties.get(new Random().nextInt(empties.size()));
        grid[pos[0]][pos[1]] = (Math.random() < 0.9) ? 2 : 4;
    }

    //Slide/ merge left. / Return true if something changed
    public boolean slideLeft() {
        boolean moved = false;

        for (int i = 0; i < size; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < size; j++) {
                if (grid[i][j] != 0) {
                    row.add(grid[i][j]);
                }
            }
            List<Integer> merged = new ArrayList<>();
            for (int k = 0; k < row.size(); k++) {
                if (k + 1 < row.size() && row.get(k).equals(row.get(k + 1))) {
                    int v = row.get(k) * 2;
                    merged.add(v);
                    score += v;
                    k++;
                    moved = true;
                } else {
                    merged.add(row.get(k));
                }
            }
            while (merged.size() < size) {
                merged.add(0);
            }
            for (int j = 0; j < size; j++) {
                if (grid[i][j] != merged.get(j)) {
                    moved = true;
                }
                grid[i][j] = merged.get(j);

            }
        }
        return moved;
    }

    //Reflect horizontally (for right move)
    public void reflectHorizontally() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size / 2; j++) {
                int tmp = grid[i][j];
                grid[i][j] = grid[i][size - 1 - j];
                grid[i][size - 1 - j] = tmp;
            }
        }
    }

    /**
     * Rotate board 90° clockwise (for up / down moves)
     */

    public void rotateClockwise() {
        int[][] newGrid = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j< size; j++) {
                newGrid[j][size - 1 - i] = grid[i][j];
            }
        }
        grid = newGrid;
    }

    //Move in a direction "left", "right", "up", "down"
    public boolean move(String dir) {
        boolean moved = false;
        if ("left".equals(dir)) {
            moved = slideLeft();
//            reflectHorizontally();
        }else if("right".equals(dir)){
            reflectHorizontally();
            moved = slideLeft();
            reflectHorizontally();
        }

        else if ("up".equals(dir)) {
            //rotate so that "up" becomes left
            rotateClockwise();
            rotateClockwise();
            rotateClockwise();
            moved = slideLeft();
            rotateClockwise(); // rotate back to normal
        } else if ("down".equals(dir)) {
            rotateClockwise();
            moved = slideLeft();
            rotateClockwise();
            rotateClockwise();
            rotateClockwise();
        }
        if (moved) {
            addRandomTile();
        }
        return moved;
    }

    // check if any move is still possible
    public boolean canMove() {
        //any empty
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == 0) {
                    return true;
                }
            }
        }
        //horizontal merges
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size - 1; j++) {
                if (grid[i][j] == grid[i][j + 1]) {
                    return true;
            }
        }
    }
        //vertical merges
        for(int j = 0;j<size;j++){
            for(int i = 0;i<size-1;i++){
                if(grid[i][j] == grid[i+1][j]){
                    return true;
                }
            }
        }
        return false;
    }

}


