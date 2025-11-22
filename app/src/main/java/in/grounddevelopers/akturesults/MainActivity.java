package in.grounddevelopers.akturesults;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText inputName;
    private Spinner spinnerRoastType;
    private AppCompatButton btnGenerateRoast, btnCopyRoast, btnShareRoast, btnResetRoast;
    private CardView resultCardRoast;
    private TextView textRoastResult;

    private String roastResult = "";

    private final String[] roastTypes = {"Normal", "Medium", "Hard"};
    private final String[][] roasts = {
            { // Normal
                    "%s, you’re so bright, you make a lightbulb jealous!",
                    "If being kind was an Olympic sport, %s, you’d win silver — because you’d be too polite to take gold.",
                    "%s, even your mirror rolls its eyes sometimes.",
                    "%s, if I wanted to hear from someone smarter, I’d talk to my shoe.",
                    "%s, your vibes are so soft you could star in a marshmallow commercial."
            },
            { // Medium
                    "%s, you have the unique talent of making Wi-Fi signals weaker.",
                    "If awkwardness was a superpower, %s, you’d be in the Avengers.",
                    "%s, people like you are the reason we have instructions on shampoo.",
                    "%s, even your GPS can’t figure you out.",
                    "%s, your sense of humor is like a software update: no one asked for it, but we all have to live with it."
            },
            { // Hard
                    "%s, if laziness was contagious, you’d be Patient Zero.",
                    "Some people bring happiness wherever they go. You, %s, bring Wi-Fi drops.",
                    "%s, you’re proof that evolution can go in reverse.",
                    "%s, if there was an award for doing nothing, you’d probably not even bother to collect it.",
                    "%s, your spirit animal is a pillow."
            }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputName = findViewById(R.id.inputName);
        spinnerRoastType = findViewById(R.id.spinnerRoastType);
        btnGenerateRoast = findViewById(R.id.btnGenerateRoast);
        btnCopyRoast = findViewById(R.id.btnCopyRoast);
        btnShareRoast = findViewById(R.id.btnShareRoast);
        btnResetRoast = findViewById(R.id.btnResetRoast);
        resultCardRoast = findViewById(R.id.resultCardRoast);
        textRoastResult = findViewById(R.id.textRoastResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, roastTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRoastType.setAdapter(adapter);

        btnGenerateRoast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateRoast();
            }
        });

        btnCopyRoast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyRoast();
            }
        });

        btnShareRoast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareRoast();
            }
        });

        btnResetRoast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetRoast();
            }
        });
    }

    private void generateRoast() {
        String name = inputName.getText().toString().trim();
        int type = spinnerRoastType.getSelectedItemPosition();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter a name!", Toast.LENGTH_SHORT).show();
            return;
        }

        Random random = new Random();
        String format = roasts[type][random.nextInt(roasts[type].length)];
        roastResult = String.format(format, name);

        textRoastResult.setText(roastResult);
        resultCardRoast.setVisibility(View.VISIBLE);
    }

    private void copyRoast() {
        if (roastResult.isEmpty()) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SoftRoast Result", roastResult);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareRoast() {
        if (roastResult.isEmpty()) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, roastResult);
        startActivity(Intent.createChooser(shareIntent, "Share SoftRoast Result"));
    }

    private void resetRoast() {
        inputName.setText("");
        spinnerRoastType.setSelection(0);
        roastResult = "";
        textRoastResult.setText("A friendly roast will appear here!");
        resultCardRoast.setVisibility(View.GONE);
    }
}