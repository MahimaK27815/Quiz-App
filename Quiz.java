import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Quiz {
    private List<Question> questions;
    private Player player;
    private Scanner scanner;
    private int totalAsked; // ✅ track how many questions asked

    public Quiz(Player player) {
        this.player = player;
        this.questions = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        loadQuestions();
    }

    private void loadQuestions() {
        questions.add(new Question("What is the capital of India?",
            new String[]{"Mumbai", "Delhi", "Chennai", "Kolkata"}, 2));

        questions.add(new Question("Which language runs in a web browser?",
            new String[]{"Java", "C", "Python", "JavaScript"}, 4));

        questions.add(new Question("What is 2 + 2?",
            new String[]{"3", "4", "5", "6"}, 2));

        questions.add(new Question("Which planet is known as the Red Planet?",
            new String[]{"Earth", "Mars", "Jupiter", "Saturn"}, 2));

        questions.add(new Question("Who invented Java?",
            new String[]{"Dennis Ritchie", "James Gosling", "Bjarne Stroustrup", "Guido van Rossum"}, 2));

        questions.add(new Question("Which data structure uses FIFO?",
            new String[]{"Stack", "Queue", "Tree", "Graph"}, 2));

        questions.add(new Question("Which keyword is used to inherit a class in Java?",
            new String[]{"this", "super", "extends", "implements"}, 3));

        questions.add(new Question("Which company developed Java?",
            new String[]{"Microsoft", "Sun Microsystems", "Google", "Apple"}, 2));

        questions.add(new Question("Which loop runs at least once?",
            new String[]{"for", "while", "do-while", "none"}, 3));

        questions.add(new Question("Which symbol is used for comments in Java?",
            new String[]{"//", "##", "**", "%%"}, 1));
    }

    public void start() {
        Collections.shuffle(questions); // ✅ Randomize all questions

        int numberOfQuestions = 5; // ✅ only ask 5 questions
        totalAsked = numberOfQuestions;

        for (int i = 0; i < numberOfQuestions; i++) {
            Question q = questions.get(i);

            q.displayQuestion();

            int answer = getUserAnswerWithTimer(10);

            if (answer == -1) {
                System.out.println("⏰ Time's up!");
                continue;
            }

            if (q.isCorrect(answer)) {
                System.out.println("✅ Correct!");
                player.incrementScore();
            } else {
                System.out.println("❌ Wrong!");
            }
        }

        showResult();
    }

    // ✅ TIMER METHOD
    private int getUserAnswerWithTimer(int seconds) {
        final int[] answer = {-1};

        Thread inputThread = new Thread(() -> {
            System.out.print("\n👉 Your answer (1-4): ");
            try {
                if (scanner.hasNextInt()) {
                    answer[0] = scanner.nextInt();
                    scanner.nextLine(); // clear buffer
                }
            } catch (Exception e) {
                scanner.nextLine();
            }
        });

        inputThread.start();

        for (int i = seconds; i > 0; i--) {
            System.out.print("\r⏳ Time left: " + i + "s      ");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // ignore
            }

            if (!inputThread.isAlive()) break;
        }

        if (inputThread.isAlive()) {
            inputThread.interrupt();
            try {
                inputThread.join();
            } catch (InterruptedException e) {
                // ignore
            }
            return -1;
        }

        System.out.println();
        return answer[0];
    }

    // ✅ SAVE SCORE
    private void saveScore() {
        try (FileWriter writer = new FileWriter("scores.txt", true)) {
            writer.write(player.getName() + " - " + player.getScore() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving score.");
        }
    }

    // ✅ SHOW LEADERBOARD
    private void showLeaderboard() {
        System.out.println("\n🏆 Leaderboard:");

        List<String> scores = new ArrayList<>();

        try {
            File file = new File("scores.txt");
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                scores.add(fileScanner.nextLine());
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("No scores yet.");
            return;
        }

        // sort descending
        scores.sort((a, b) -> {
            int scoreA = Integer.parseInt(a.split(" - ")[1]);
            int scoreB = Integer.parseInt(b.split(" - ")[1]);
            return scoreB - scoreA;
        });

        int rank = 1;
        for (String s : scores) {
            System.out.println(rank + ". " + s);
            rank++;
        }
    }

    // ✅ FINAL RESULT
    private void showResult() {
        System.out.println("\n🎯 Final Score: " + player.getScore() + "/" + totalAsked);
        saveScore();
        showLeaderboard();
    }
}