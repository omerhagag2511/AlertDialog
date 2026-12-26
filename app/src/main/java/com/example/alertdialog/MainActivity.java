package com.example.alertdialog;
/**
 * @author     Omer Hagag omerhagag2511@gmail.com
 * @version    1.0
 * @since      26/12/2026
 * An Android app in Java that demonstrates the AlertDialog component.
 * Five buttons open different dialogs,
 * from a simple message to ones that change the screen's background color.
 */

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    View screen;
    Button button1, button2, button3, button4, button5;
    Random random = new Random();

    /**
     * Creates the screen and connects the buttons to the click listener.
     *
     * @param savedInstanceState the saved state of the screen, or null
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        screen = findViewById(R.id.screen);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);

        button1.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        button5.setOnClickListener(this);
    }

    /**
     * Opens the dialog that belongs to the button that was pressed.
     *
     * @param v the button that was pressed
     */
    @Override
    public void onClick(View v) {
        if (v == button1) {
            showMessage();
        } else if (v == button2) {
            showMessageWithPicture();
        } else if (v == button3) {
            showMessageWithCloseButton();
        } else if (v == button4) {
            showColorDialog();
        } else if (v == button5) {
            showColorAndWhiteDialog();
        }
    }

    /**
     * Button 1: shows a dialog with a message only.
     */
    private void showMessage() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("This is a message");
        builder.show();
    }

    /**
     * Button 2: shows a dialog with a message and a picture.
     */
    private void showMessageWithPicture() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Picture");
        builder.setIcon(android.R.drawable.ic_dialog_info);
        builder.setMessage("This is a message with a picture");
        builder.show();
    }

    /**
     * Button 3: shows a dialog with a message, a picture and a close button.
     */
    private void showMessageWithCloseButton() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Picture and button");
        builder.setIcon(android.R.drawable.ic_dialog_info);
        builder.setMessage("Press Close to close this message");
        builder.setNegativeButton("Close", null);
        builder.show();
    }

    /**
     * Button 4: shows a dialog with a button that changes the background
     * to a random color and a button that closes the dialog.
     */
    private void showColorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Background");
        builder.setMessage("Change the background color");
        builder.setPositiveButton("Random", null);
        builder.setNegativeButton("Close", null);

        AlertDialog dialog = builder.create();
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> setRandomColor());
    }

    /**
     * Button 5: shows a dialog with a button that changes the background
     * to a random color, a button that changes it back to white
     * and a button that closes the dialog.
     */
    private void showColorAndWhiteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Background");
        builder.setMessage("Change the background color or go back to white");
        builder.setPositiveButton("Random", null);
        builder.setNeutralButton("White", null);
        builder.setNegativeButton("Close", null);

        AlertDialog dialog = builder.create();
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> setRandomColor());
        dialog.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener(v -> screen.setBackgroundColor(Color.WHITE));
    }

    /**
     * Changes the background of the screen to a random color.
     */
    private void setRandomColor() {
        int red = random.nextInt(256);
        int green = random.nextInt(256);
        int blue = random.nextInt(256);
        screen.setBackgroundColor(Color.rgb(red, green, blue));
    }
}
