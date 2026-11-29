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