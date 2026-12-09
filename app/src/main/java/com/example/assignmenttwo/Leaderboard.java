package com.example.assignmenttwo;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;

public class Leaderboard {
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard = new ArrayList<>();

    private Leaderboard() {
    }

    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer) {
        int position = 0;
        // A tie for fifth place goes to the earlier entry.
        while (position < leaderboard.size()
                && leaderboard.get(position).getPlayerScore() >= newPlayer.getPlayerScore()) {
            position++;
        }
        leaderboard.add(position, newPlayer);
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(MAX_LEADERBOARD_SIZE);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }

    public void save(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("scores", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("count", leaderboard.size());
        for (int i = 0; i < leaderboard.size(); i++) {
            Player player = leaderboard.get(i);
            editor.putString("name" + i, player.getPlayerName());
            editor.putInt("colour" + i, player.getAvatarIndex());
            editor.putInt("score" + i, player.getPlayerScore());
        }
        editor.apply();
    }

    public void load(Context context) {
        // Both screens share this list. Reloading after Submit would duplicate the entries.
        if (!leaderboard.isEmpty()) {
            return;
        }
        SharedPreferences prefs = context.getSharedPreferences("scores", Context.MODE_PRIVATE);
        int count = prefs.getInt("count", 0);
        for (int i = 0; i < count; i++) {
            String name = prefs.getString("name" + i, "");
            int colour = prefs.getInt("colour" + i, 0);
            int score = prefs.getInt("score" + i, 0);
            leaderboard.add(new Player(name, colour, score, context));
        }
    }
}
