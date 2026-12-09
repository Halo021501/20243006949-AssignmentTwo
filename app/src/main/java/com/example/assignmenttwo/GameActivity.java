package com.example.assignmenttwo;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class GameActivity extends Activity {
    private GameLogic gameLogic;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        int[] holes = {
            R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
            R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
            R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
        };
        ArrayList<ImageView> moleViews = new ArrayList<>();
        for (int id : holes) {
            moleViews.add(findViewById(id));
        }

        TextView score = findViewById(R.id.tv_score_text);
        TextView timer = findViewById(R.id.tv_timer_text);
        gameLogic = new GameLogic(this, moleViews, score, timer);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        gameLogic.stopGame();
        super.onDestroy();
    }
}
