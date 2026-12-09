package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;
    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = -1;
    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random = new Random();
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning;
    private final Context context;

    /** The timer calls {@link Activity#finish()} on {@code context}, so it must be the game activity. */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;

        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);
            mole.getImageView().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (isGameRunning && mole.getIndex() == currentMoleIndex && mole.isVisible()) {
                        currentScore++;
                        hideMole();
                        updateScoreText();
                    }
                }
            });
        }
    }

    public void startGame() {
        if (isGameRunning) {
            return;
        }
        isGameRunning = true;
        currentScore = 0;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        gameTimer.cancel();
    }

    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                // With 1 ms left, the clock should still show 1.
                timeRemaining = (int) ((millisUntilFinished + 999) / 1000);
                timerTextView.setText(context.getString(R.string.time_format, timeRemaining));
            }

            @Override
            public void onFinish() {
                stopGame();
                Activity game = (Activity) context;
                if (!game.isFinishing()) {
                    Intent intent = new Intent(game, PlayerActivity.class);
                    intent.putExtra("score", currentScore);
                    game.startActivity(intent);
                    game.finish();
                }
            }
        };
        gameTimer.start();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                hideMole();
                showMole(random.nextInt(moles.size()));
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex != -1) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }
}
