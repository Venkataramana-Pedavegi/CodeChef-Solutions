# JSWINGJDBC - Rating 1260

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Quiz Application Using Java Swing and JDBC

The Java Swing quiz interface is already implemented. Currently, the quiz needs database support so that questions can be loaded using JDBC and completed quiz results can be stored.

Use an  **H2 database with JDBC**  to add database functionality to the existing application.

 **Your Task** 

You need to complete the JDBC functionality in the following files.

 **`QuizDatabase.java`** 

Implement all database operations according to the specifications below. Ensure proper resource management and connection handling using JDBC.

 **1. `getConnection()`** 

- Create and return a JDBC connection to the configured H2 database using DriverManager.

 **2. `loadQuestions()`** 

- Retrieve all questions from the questions table.
- For every database row:
- Read the question text.
- Read all four answer options.
- Read the correct option index.
- Create a Question object.
- Return all loaded questions as a List<Question>.

 **3. `saveResult(int score, int totalQuestions)`** 

- Insert the completed quiz result into the quiz_results table.
- Store:
- The obtained score.
- The total_questions count.
- Use a parameterized PreparedStatement to prevent SQL injection.

 **`Main.java`** 

Complete `createQuestions()`.

You must:

- Initialize the database using QuizDatabase.
- Retrieve the questions from the database.
- Return the retrieved questions to the existing Swing application.

Do not create hardcoded `Question` objects in this file.

 **`QuizPanel.java`** 

The Swing quiz logic is already implemented.

Complete `showResult()` so that the final score is stored using `QuizDatabase.saveResult()` before the result is displayed.

Do not write SQL directly inside `QuizPanel.java`.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T13:52:06.297Z  

```cpp
        }
    }

    private void showResult() {

        // Task completed: Store the result using JDBC.
        QuizDatabase.saveResult(
                score,
                questions.size());

        statusLabel.setText(
                "Quiz Completed! Score: "
                        + score
                        + "/"
                        + questions.size());

        for (JRadioButton button :
                optionButtons) {

            button.setEnabled(false);
        }

        nextButton.setEnabled(false);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JSWINGJDBC)