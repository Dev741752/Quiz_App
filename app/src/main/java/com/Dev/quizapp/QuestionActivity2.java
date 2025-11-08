package com.Dev.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class QuestionActivity2 extends AppCompatActivity {

    int flag = 0;
    int marks = 0;
    public static int correct = 0;
    int wrong = 0;
    String[] questions = {
            "1 Which of the following is not a Java feature?",
            "2 Which of these keywords is used to define a subclass in Java?",
            "3 What is the size of the int data type in Java?",
            "4 Which of the following methods is the entry point of a Java program?",
            "5 Which of these is used to handle exceptions in Java?"
    };
    String[] options = {
            "object oriented","portable","use of pointer","robust",
            "super","extends","implements","inherits",
            "8 bit","16 bit","32 bit","64 bit",
            "main()","start()","init()","run()"
    };
    String[] answers ={
            "Use of pointers",
            "extends",
            "32 bits",
            "main()",

    };


    TextView quitBtn, dispNo, score, question;
    Button NextButton;
    RadioGroup radio_9;
    RadioButton rb1,rb2,rb3,rb4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        quitBtn = findViewById(R.id.quitBtn);
        dispNo = findViewById(R.id.dispNo);
        question = findViewById(R.id.Question);
        score = findViewById(R.id.score);
        NextButton = findViewById(R.id.NextButton);
        radio_9 = findViewById(R.id.answerGroup);
        rb1 = findViewById(R.id.radioBtn1);
        rb2 = findViewById(R.id.radioBtn2);
        rb3 = findViewById(R.id.radioBtn3);
        rb4 = findViewById(R.id.radioBtn4);

        question.setText(questions[flag]);
        rb1.setText(options[0]);
        rb2.setText(options[1]);
        rb3.setText(options[2]);
        rb4.setText(options[3]);

        NextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(radio_9.getCheckedRadioButtonId() == -1){
                    Toast.makeText(QuestionActivity2.this, "Please select an option", Toast.LENGTH_SHORT).show();
                    return;
                }
                RadioButton uAnswer =findViewById(radio_9.getCheckedRadioButtonId());
                String ansText = uAnswer.getText().toString();

                if(ansText.equals(answers[flag])){
                    correct++;
                    Toast.makeText(QuestionActivity2.this, "Hurrry!! it was correct", Toast.LENGTH_SHORT).show();

                }else{
                    wrong++;
                    Toast.makeText(QuestionActivity2.this, "ohh!! it was incorrect", Toast.LENGTH_SHORT).show();

                }

                flag++;
                if(score!= null){
                    score.setText(correct);
                    if(flag<questions.length){
                        question.setText(questions[flag]);
                        rb1.setText(options[flag*4]);
                        rb2.setText(options[flag*4 + 1]);
                        rb3.setText(options[flag*4 + 2]);
                        rb4.setText(options[flag*4 + 3]);

                        dispNo.setText((flag + 1) + "/" + questions.length);
                    }else{
                        marks = correct;
                        Intent intent = new Intent(QuestionActivity2.this,ResultActivity.class);
                        intent.putExtra("attempted", flag);
                        intent.putExtra("correct",correct);
                        intent.putExtra("wrong",wrong);
                        startActivity(intent);
                        finish();
                    }
                    radio_9.clearCheck();
                }

            }
        });
        quitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(QuestionActivity2.this, ResultActivity.class);
                intent.putExtra("attempted", flag);
                intent.putExtra("correct",correct);
                intent.putExtra("wrong",wrong);
                startActivity(intent);
                finish();
            }
        });
    }
}