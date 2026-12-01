package com.example.testwyboru;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RadioGroup radioGroup;
    private ArrayList<Pytanie> pytaniaArrayList;
    private RadioButton radioButton1, radioButton2, radioButton3, radioButton4;
    private RadioButton[] radioButtons;
    private TextView textView;
    private Button button;
    private int aktualnePytanie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        radioGroup = findViewById(R.id.radioGroup);
        radioButton1 = findViewById(R.id.radioButtonA);
        radioButton2 = findViewById(R.id.radioButtonB);
        radioButton3 = findViewById(R.id.radioButtonC);
        radioButton4 = findViewById(R.id.radioButtonD);
        button = findViewById(R.id.button);
        textView = findViewById(R.id.textView);
        radioButtons = new RadioButton[]{
                radioButton1,radioButton2,radioButton3, radioButton4
        };
        utworzPytania();
        wypelnijWidokPytania(0);

        button.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (aktualnePytanie<pytaniaArrayList.size()-1){
                            aktualnePytanie++;
                            wypelnijWidokPytania(aktualnePytanie);
                        }
                    }
                }
        );

    }
    private void utworzPytania(){
      pytaniaArrayList = new ArrayList<>();
        pytaniaArrayList.add(
                new Pytanie("System android powstał w oparciu o ",
                        "System Windows",
                        "System Linux",
                        "Mac OS",
                        "Został napisany od zera",
                        1
                )
        );
        pytaniaArrayList.add(
                new Pytanie("Kolejne wersje androidu mają czesto ",
                        "Jabko",
                        "Pomidor",
                        "Ciastko",
                        "Paela",
                        2
                )
        );
        pytaniaArrayList.add(
                new Pytanie(
                        "W jakim jezyku nie programuje sie w android? ",
                        "w javie",
                        "W kotlinie",
                        "dgsg","fgfg",3



                )
        );
    }
    private void wypelnijWidokPytania(int ktorePytanie){
        Pytanie aktualnePytanie = pytaniaArrayList.get(ktorePytanie);
        textView.setText(aktualnePytanie.getTrescPytania());
        for (int i = 0; i < radioButtons.length; i++) {
            radioButtons[i].setText(aktualnePytanie.getOdpowiedzi()[i]);
        }

    }



}