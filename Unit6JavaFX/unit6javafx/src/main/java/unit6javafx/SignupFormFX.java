package unit6javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class SignupFormFX extends Application {

    @Override
    public void start(Stage win) {
        win.setTitle("FX Signup Form");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        TextField     userBox    = new TextField();
        TextField     mailBox    = new TextField();
        PasswordField pwdBox     = new PasswordField();
        PasswordField confirmBox = new PasswordField();

        Button signupBtn = new Button("Sign Up");
        Button clearBtn  = new Button("Clear");
        Label  feedback  = new Label();
        feedback.setWrapText(true);

        grid.add(new Label("Username:"), 0, 0); grid.add(userBox,    1, 0);
        grid.add(new Label("Email:"),    0, 1); grid.add(mailBox,    1, 1);
        grid.add(new Label("Password:"), 0, 2); grid.add(pwdBox,     1, 2);
        grid.add(new Label("Confirm:"),  0, 3); grid.add(confirmBox, 1, 3);

        VBox btnRow = new VBox(8, signupBtn, clearBtn);
        grid.add(btnRow, 1, 4);
        grid.add(feedback, 0, 5, 2, 1);

        signupBtn.setOnAction(ev -> {
            String u = userBox.getText().trim();
            String m = mailBox.getText().trim();
            String p = pwdBox.getText();
            String c = confirmBox.getText();

            String err = validate(u, m, p, c);
            if (err != null) {
                feedback.setTextFill(Color.CRIMSON);
                feedback.setText("X  " + err);
            } else {
                feedback.setTextFill(Color.GREEN);
                feedback.setText("OK  Account ready for: " + u);
            }
        });

        clearBtn.setOnAction(ev -> {
            userBox.clear();
            mailBox.clear();
            pwdBox.clear();
            confirmBox.clear();
            feedback.setText("");
        });

        win.setScene(new Scene(grid, 420, 320));
        win.show();
    }

    // Returns null if all good, otherwise an error message
    private String validate(String user, String mail, String pwd, String confirm) {
        if (user.length() < 3)                 return "Username must be 3+ characters.";
        if (!mail.matches("^[\\w.\\-]+@[\\w.\\-]+\\.[a-zA-Z]{2,}$"))
            return "Invalid email format.";
        if (pwd.length() < 6)                  return "Password must be 6+ characters.";
        if (!pwd.equals(confirm))              return "Password and confirmation do not match.";
        return null;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
