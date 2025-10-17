package com.example.game2048;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
@RestController
@CrossOrigin(origins = "http://localhost:3000") //allow react front end
@RequestMapping("/api/game")
public class GameController {
private Board board;

@RequestMapping(value = "/new", method = { RequestMethod.POST, RequestMethod.GET})
    public GameResponse newGame(@RequestParam(defaultValue = "4") int size){
    board = new Board(size);
    board.init();
    //return grid, score, gameOver = false
    return new GameResponse(board.getGrid(), board.getScore(),false);
}
@RequestMapping(value = "/move", method = { RequestMethod.POST, RequestMethod.GET })
    public GameResponse move(@RequestParam String direction){
    if(board == null){
        //board not created yet, return some default
        return new GameResponse(new int[0][0], 0, true);
    }
    board.move(direction);
    boolean over = !board.canMove();
    return new GameResponse(board.getGrid(), board.getScore(), over);
}
public static class GameResponse{
    public int[][] grid;
    public int score;
    public boolean gameOver;
    public GameResponse(int[][] g, int s, boolean over){
        this.grid = g;
        this.score = s;
        this.gameOver = over;
    }
}

}
