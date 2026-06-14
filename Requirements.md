1. **Board** size should be n*n, where n is a positive integer.
2. The **game** should ask number of players playing and should allow a maximum of n-1 players to play, where n is the size of the board.
3. Each **player** should have a unique **symbol** (e.g., color or symbol).
4. Should verify for unique symbols for each player, builder design pattern can be used to create players with unique symbols.
5. Players can opt of bot player, if they want to play against the computer. The bot player should have a unique symbol as well.
6. There should be difficulty levels for the bot player (e.g., easy, medium, hard) that determine the bot's strategy and decision-making, we can use strategy design pattern.
7. The game should have a turn-based system where players take turns to make their **moves**.
8. Who will play and how will be decided randomly at the start of the game.
9. The game stops when a player wins or a draw occurs.
10. Winning strategies would be row, column, diagonal, anti-diagonal, and the player who first achieves any of these wins the game.
11. So, again strategy design pattern can be used to implement the winning strategies, and the game should check for these winning conditions after each move.
12. When to declare a draw, if all the cells on the board are filled and no player has achieved a winning condition, the game should declare a draw.
13. There should be a undo feature that allows players to undo their last move.
14. Will be using command line interface for the game.