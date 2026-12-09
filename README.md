# Java Quiz Program

A quiz that runs in the terminal. It reads its questions from a text file, shuffles them, asks each one, and adds up your score at the end.

I wrote this code for a class project. This README was written by Claude (an AI assistant).

## Question types

There are three kinds of question. Each is a subclass of `Question`:

| Class | Type | You answer with |
|-------|------|-----------------|
| `TFQuestion` | True / False | `true` or `false` |
| `MCQuestion` | Multiple choice | a letter, like `b` |
| `FBQuestion` | Fill in the blank | one word |

## How to run it

From this folder:

```
javac -d bin src/*.java
java -cp bin QuizProgramTester
```

Run it from this folder so it can find `QuizQuestions.txt`.

## The questions file

The first line of `QuizQuestions.txt` is the number of questions. Each question then has:

1. its type (`1` = true/false, `2` = multiple choice, `3` = fill in the blank)
2. the question text (two lines for types 1 and 2, one line for type 3)
3. the answer
4. how many points it's worth

## Files

- `src/Question.java`: the parent class with the parts every question shares. My notes on the project are at the bottom.
- `src/TFQuestion.java`, `src/MCQuestion.java`, `src/FBQuestion.java`: the three question types
- `src/QuizProgramTester.java`: reads the file, shuffles the questions, runs the quiz, and prints the results
- `QuizQuestions.txt`: the questions
