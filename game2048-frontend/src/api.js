//api.js - function to call backend APIs
const baseUrl = "http://localhost:8080"

export async function newGame(size = 4) {
    const resp = await fetch(`${baseUrl}/api/game/new?size=${size}`, {
        method: "GET"
    });
    return resp.json();
}
export async function moveGame(direction) {
    const resp = await fetch(`${baseUrl}/api/game/move?direction=${direction}`, {
        method: "GET"
    });
    return resp.json();
}
