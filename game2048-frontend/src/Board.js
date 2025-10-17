import React from "react";
// Board component shows the 2D grid of tiles

function Board({ grid }) {
    if (!Array.isArray(grid) || grid.length === 0){
        return <div>Loading board...</div> //guard so map doesn't crash
    }
    return (
        <div>
            {grid.map((row, i) => (
                <div key={i} style={{ display: "flex" }}>
                    {row.map((v, j) => (
                        <div key={j}
                            style={{
                                width: "60px",
                                height: "60px",
                                border: "1px solid #444",
                                margin: "2px",
                                display: "flex",
                                justifyContent: "center",
                                alignItems: "center",
                                background: v === 0 ? "#ddd" : "#eee",
                                fontSize: "24px"
                            }}
                        >
                            {v === 0 ? "" : v}
                        </div>
                    ))}

                </div>
            ))}
        </div>
    );
}

export default Board;
