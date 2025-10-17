import React, {useState, useEffect} from "react";
import {newGame, moveGame} from './api';
import Board from './Board';

function App(){
  const [grid, setGrid] = useState([]); // holds the board
  const[score, setScore ] = useState(0); //score
  const [gameOver, setGameOver] = useState(false);

  //on first load, start a new game 
  useEffect(() => {
    (async () => {
      const resp = await newGame(4);
      setGrid(resp.grid);
      setScore(resp.score);
      setGameOver(resp.gameOver);
    })();
  }, []);

  //Listen for arow key presses 
  useEffect(() => {
    const handleKey = async (e) => {
      if (gameOver) return;  //if game over, dont respond 
      let dir = null;
      if (e.key === "ArrowLeft") dir = "left";
      else if (e.key === "ArrowRight") dir = "right";
      else if (e.key === "ArrowUp") dir = "up";
      else if(e.key === "ArrowDown") dir = "down";
      if(dir){
        const resp = await moveGame(dir);
        setGrid(resp.grid);
        setScore(resp.score);
        if(resp.gameOver){
          setGameOver(true);
          alert("Game Over!");
        }
      }
    };
    window.addEventListener("keydown", handleKey);
    return () => window.removeEventListener("keydown", handleKey);
  }, [gameOver]);

  //Restart button logic
  const handleRestart = async () =>{
    const resp = await newGame(4);
    setGrid(resp.grid);
    setScore(resp.score);
    setGameOver(resp.gameOver);
  };
  return (
    <div style = {{ textAlign: "center", marginTop: "30px"}}>
      <h1> 2048 Game</h1>
      <div> Score: {score}</div>
      <Board grid={grid} />
      <br />
      <button onClick={handleRestart}>Restart</button>
    </div>
  );
  }
export default App;
