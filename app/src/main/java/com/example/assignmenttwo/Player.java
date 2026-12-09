package com.example.assignmenttwo;

import android.content.Context;
import android.graphics.drawable.Drawable;

public class Player {
    private static final int[] AVATARS = {
        R.drawable.img_grey_mole, R.drawable.img_blue_mole, R.drawable.img_orange_mole,
        R.drawable.img_green_mole, R.drawable.img_purple_mole, R.drawable.img_pink_mole
    };
    private int avatarIndex;
    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    public Player(String name, Drawable avatar, int score) {
        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
    }

    public Player(String name, int colour, int score, Context context) {
        this(name, context.getDrawable(AVATARS[colour]), score);
        avatarIndex = colour;
    }

    public int getAvatarIndex() {
        return avatarIndex;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
