package com.example.assignmenttwo;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class PlayerActivity extends Activity {
    private TextView tv_playerscore;
    private int finalScore;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        finalScore = getIntent().getIntExtra("score", 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
    }
}
