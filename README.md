# Word Games

This project implements a collection of word-based games in Java, including Crossword Search, Wordle, and Word Puzzle. The repository contains game logic, player tracking, file management, and custom data structures.

## File Descriptions

- `Main.java`
  - Application entry point.
  - Collects the player name, displays the game mode menu, and starts the selected game.
  - Tracks rounds and updates player statistics and scores.

- `Constants.java`
  - Holds shared constants used by multiple games.
  - Defines values such as word length, maximum attempts, and file paths.

- `GameManager.java`
  - Manages game completion behavior.
  - Displays player results, lets the user change their name, and asks whether to continue or exit.

- `FileManager.java`
  - Reads word list files and loads them into `WordDictionary`.
  - Writes game results to `leaderboard.txt` and can clear the leaderboard.

- `InputValidation.java`
  - Validates user guesses for proper length and alphabetic characters.
  - Ensures Wordle guesses meet game rules.

- `WordDictionary.java`
  - Custom dictionary class backed by a linked list.
  - Stores words loaded from word list files and provides access methods.

- `RandomWordGenerator.java`
  - Picks random words from `WordDictionary` for games like Wordle.

- `CrosswordsearchGame.java`
  - Implements the crossword search game mode.
  - Loads words, generates a letter grid, places words in the puzzle, and validates player selections.
  - Tracks found words and score.

- `WordleGame.java`
  - Implements a Wordle-style game with a five-letter hidden word.
  - Validates guesses, evaluates letter feedback, and tracks game win/loss state.

- `WordPuzzle.java`
  - Implements a scrambled word puzzle mode.
  - Loads words from a word list file, chooses difficulty, scrambles the word, and validates player guesses.

- `Player.java`
  - Represents a player with name, score, and game statistics.
  - Provides score updates and exposes the player statistics object.

- `Statistics.java`
  - Tracks wins, losses, rounds played, and win percentage for a player.

- `ScoreBoard.java`
  - Holds a list of players and score data.
  - Designed to store and display player score information.

- `SearchAlgorithms.java`
  - Contains custom search utilities used by the games.
  - Includes linear search logic for validating word presence.

- `SortAlgorithms.java`
  - Contains custom sorting utilities for alphabetizing words and sorting scores.

- `LinkedList.java`
  - Generic custom linked list implementation used by `WordDictionary` and `ScoreBoard`.

- `Node.java`
  - Node implementation used by the custom linked list.

## Resource Files

- `leaderboard.txt`
  - Stores saved Crossword Search game results and player score records.

- `wordleWords.txt`
  - Word list used by `WordleGame`.

- `wordPuzzleWords.txt`
  - Word list used by `WordPuzzle`.

- `wordSearchWords.txt`
  - Word list used by `CrosswordsearchGame`.
