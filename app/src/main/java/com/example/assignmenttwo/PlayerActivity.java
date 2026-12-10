package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class PlayerActivity extends Activity {
    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getResources().getConfiguration().screenHeightDp < 760) {
            setContentView(R.layout.player_scroll);
        } else {
            setContentView(R.layout.activity_player);
        }

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        finalScore = getIntent().getIntExtra("score", 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
        leaderboardInstance = Leaderboard.getInstance();
        leaderboardInstance.load(this);
    }

    public void onclickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            et_playername.setError(getString(R.string.enter_name));
            et_playername.requestFocus();
            return;
        }

        int checkedId = rg_avatar.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, R.string.choose_avatar, Toast.LENGTH_SHORT).show();
            return;
        }

        view.setEnabled(false);
        int colour = rg_avatar.indexOfChild(rg_avatar.findViewById(checkedId));
        Player player = new Player(name, colour, finalScore, this);
        leaderboardInstance.updateLeaderboard(player);
        leaderboardInstance.save(this);
        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }
}
