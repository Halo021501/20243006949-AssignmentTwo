package com.example.assignmenttwo;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class LeaderboardActivity extends Activity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getResources().getConfiguration().screenHeightDp < 520) {
            setContentView(R.layout.leaderboard_scroll);
        } else {
            setContentView(R.layout.activity_leaderboard);
        }

        Leaderboard scores = Leaderboard.getInstance();
        scores.load(this);
        ArrayList<Player> players = scores.getLeaderboard();
        if (players.isEmpty()) {
            TextView message = findViewById(R.id.tv_leaderboard_name1);
            message.setText(R.string.no_scores);
            return;
        }

        int[] avatars = {
            R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2, R.id.iv_leaderboard_avatar3,
            R.id.iv_leaderboard_avatar4, R.id.iv_leaderboard_avatar5
        };
        int[] names = {
            R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2, R.id.tv_leaderboard_name3,
            R.id.tv_leaderboard_name4, R.id.tv_leaderboard_name5
        };
        int[] scoreIds = {
            R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2, R.id.tv_leaderboard_score3,
            R.id.tv_leaderboard_score4, R.id.tv_leaderboard_score5
        };

        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            ImageView avatar = findViewById(avatars[i]);
            TextView name = findViewById(names[i]);
            TextView score = findViewById(scoreIds[i]);
            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(getString(R.string.scored, player.getPlayerName()));
            score.setText(String.valueOf(player.getPlayerScore()));
        }
    }
}
