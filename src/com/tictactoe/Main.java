package com.tictactoe;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Main extends Application {

    private GameController game;
    private Button[][] buttons;
    private GameMode currentMode;
    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        showModeMenu();
    }

    /* ================= MODE MENU ================= */
    private void showModeMenu() {
        Button aiBtn = new Button("Human vs AI");
        Button multiBtn = new Button("Human vs Human");


        aiBtn.setPrefWidth(220);
        multiBtn.setPrefWidth(220);
        aiBtn.setMaxWidth(Double.MAX_VALUE);
        multiBtn.setMaxWidth(Double.MAX_VALUE);

        aiBtn.setTextOverrun(javafx.scene.control.OverrunStyle.CLIP);
        multiBtn.setTextOverrun(javafx.scene.control.OverrunStyle.CLIP);
        aiBtn.setWrapText(false);
        multiBtn.setWrapText(false);

        aiBtn.setOnAction(e -> startGame(GameMode.HUMAN_VS_AI));
        multiBtn.setOnAction(e -> startGame(GameMode.HUMAN_VS_HUMAN));
        aiBtn.getStyleClass().add("menu-button");
        multiBtn.getStyleClass().add("menu-button");

        GridPane menu = new GridPane();
        menu.setHgap(20);
        menu.setVgap(20);
        menu.setStyle("-fx-alignment: center;");

        menu.add(aiBtn, 0, 0);
        menu.add(multiBtn, 1, 0);

        Scene scene = new Scene(menu, 480, 220);
        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        primaryStage.setTitle("Choose Game Mode");
        primaryStage.setScene(scene);
        primaryStage.show();
    }



    /* ================= GAME UI ================= */

    private void startGame(GameMode mode) {
        this.currentMode = mode;
        game = new GameController(mode);
        buttons = new Button[3][3];

        GridPane grid = new GridPane();

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Button btn = new Button("");
                btn.setFont(Font.font(36));
                btn.setPrefSize(120, 120);

                int row = r;
                int col = c;

                btn.setOnAction(e -> handleMove(btn, row, col));

                buttons[r][c] = btn;
                grid.add(btn, c, r);
            }
        }

        Button restartBtn = new Button("Restart");
        restartBtn.getStyleClass().add("restart-button");
        restartBtn.setOnAction(e -> startGame(currentMode));
        Button backBtn = new Button("Back to Menu");
        backBtn.setOnAction(e -> showModeMenu());
        GridPane topBar = new GridPane();
        topBar.setHgap(10);
        topBar.setStyle("-fx-alignment: center;");

        topBar.add(backBtn, 0, 0);
        topBar.add(restartBtn, 1, 0);

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(grid);

        Scene scene = new Scene(root, 360, 400);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        backBtn.getStyleClass().add("menu-button");
        primaryStage.setTitle("Tic Tac Toe");
        primaryStage.setScene(scene);
    }

    /* ================= GAME LOGIC ================= */

    private void handleMove(Button button, int row, int col) {

        if (!game.makeMove(row, col)) return;

        button.setText(String.valueOf(game.getCurrentPlayer()));

        if (game.isGameOver()) {
            showGameResult();
            disableBoard();
            return;
        }

        game.switchPlayer();

        if (game.isAITurn()) {
            int[] move = game.getBestMove();
            Button aiBtn = buttons[move[0]][move[1]];
            game.makeMove(move[0], move[1]);
            aiBtn.setText("O");

            if (game.isGameOver()) {
                showGameResult();
                disableBoard();
            } else {
                game.switchPlayer();
            }
        }
    }

    /* ================= HELPERS ================= */

    private void showGameResult() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(game.getGameResult());
        alert.showAndWait();
    }

    private void disableBoard() {
        for (Button[] row : buttons) {
            for (Button btn : row) {
                btn.setDisable(true);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}


