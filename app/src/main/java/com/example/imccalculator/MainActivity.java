package com.example.imccalculator;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    EditText input_player1, input_player2;

    TextView winner_message, game_progress, player1_name, player2_name, player1_score, player2_score;

    Button cell,btn_play,btn_history,btn_clear_history,back, btn_round_5, btn_round_10, btn_round_15, btn_start, cell_00, cell_01, cell_02, cell_10, cell_11, cell_12,cell_20,cell_21,cell_22,main_menu,exit;

    int round_count;

    String p1_name,p2_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.main_menu01);

        btn_play = findViewById(R.id.btn_play);
        btn_history = findViewById(R.id.btn_history);

        btn_play.setOnClickListener(v -> rounds());
        btn_history.setOnClickListener(v -> mhistory());

    }
    void rounds()
    {
            setContentView(R.layout.main_menu02);

            btn_round_5 = findViewById(R.id.btn_round_5);
            btn_round_10 = findViewById(R.id.btn_round_10);
            btn_round_15 = findViewById(R.id.btn_round_15);

            btn_round_5.setOnClickListener(v -> {round_count = 5;
                                                        playername();});
            btn_round_10.setOnClickListener(v -> {round_count = 10;
                                                        playername();});
            btn_round_15.setOnClickListener(v -> {round_count = 15;
                                                        playername();});
    }
    void playername() {
        setContentView(R.layout.main_menu03);

        player1_name = findViewById(R.id.player1_name);
        player2_name = findViewById(R.id.player2_name);
        btn_start = findViewById(R.id.btn_start);

        btn_start.setOnClickListener(v -> {
            p1_name = player1_name.getText().toString();
            p2_name = player2_name.getText().toString();

            Play();
        });
    }

    int p1_won_rounds = 0;
    int p2_won_rounds = 0;
    int currentRound = 1;
    int rtw;
    void Play()
    {
        setContentView(R.layout.game_screen);
        rtw = (round_count/2)+1;

        game_progress = findViewById(R.id.game_progress);
        player1_name = findViewById(R.id.player1_name);
        player2_name = findViewById(R.id.player2_name);
        player1_score = findViewById(R.id.player1_score);
        player2_score = findViewById(R.id.player2_score);
        cell_00 = findViewById(R.id.cell_00);
        cell_01 = findViewById(R.id.cell_01);
        cell_02 = findViewById(R.id.cell_02);
        cell_10 = findViewById(R.id.cell_10);
        cell_11 = findViewById(R.id.cell_11);
        cell_12 = findViewById(R.id.cell_12);
        cell_20 = findViewById(R.id.cell_20);
        cell_21 = findViewById(R.id.cell_21);
        cell_22 = findViewById(R.id.cell_22);

        player1_name.setText(p1_name);
        player2_name.setText(p2_name);

        game_progress.setText("GAME"+currentRound+"/"+round_count);
        player1_score.setText(p1_won_rounds+"/"+rtw);
        player2_score.setText(p2_won_rounds+"/"+rtw);
        cell_00.setText("");
        cell_01.setText("");
        cell_02.setText("");
        cell_10.setText("");
        cell_11.setText("");
        cell_12.setText("");
        cell_20.setText("");
        cell_21.setText("");
        cell_22.setText("");

        final boolean[] isXTurn = {true};
        View.OnClickListener cellClickListener = v -> {
            Button cell = (Button) v;
            if (cell.getText().toString().isEmpty())
            {
                if (isXTurn[0]) {
                    cell.setText("X");
                    cell.setTextSize(128);
                    cell.setTextColor(Color.parseColor("#5E0030"));
                } else {
                    cell.setText("O");
                    cell.setTextSize(128);
                    cell.setTextColor(Color.parseColor("#112734"));
                }
                isXTurn[0] = !isXTurn[0];

                if(p1won())
                {
                    p1_won_rounds++;
                    currentRound++;
                    Play();
                }
                if(p2won())
                {
                    p2_won_rounds++;
                    currentRound++;
                    Play();
                }
                if(draw())
                {
                    p1_won_rounds++;
                    p2_won_rounds++;
                    currentRound++;
                    Play();
                }
                if (p1_won_rounds == rtw) {
                    findViewById(R.id.winner_overlay).setVisibility(View.VISIBLE);
                    TextView winnerMessage = findViewById(R.id.winner_message);
                    winnerMessage.setText("Player1\nWins!");
                    winnerMessage.setTextColor(Color.parseColor("#5E0030"));

                    main_menu = findViewById(R.id.btn_main_menu);
                    exit = findViewById(R.id.btn_exit);

                    main_menu.setOnClickListener(view -> {
                        Intent intent = new Intent(MainActivity.this, MainActivity.class);
                        finish();
                        startActivity(intent);
                    });
                    exit.setOnClickListener(view -> {
                        finishAffinity();
                        System.exit(0);
                    });

                    try {
                        FileOutputStream fos = openFileOutput("match_history.txt", MODE_APPEND);
                        String data = p1_name + " vs " + p2_name + " : Winner X\n";
                        fos.write(data.getBytes());
                        fos.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                if (p2_won_rounds == rtw) {
                    findViewById(R.id.winner_overlay).setVisibility(View.VISIBLE);
                    TextView winnerMessage = findViewById(R.id.winner_message);
                    winnerMessage.setText("Player2\nWins!");
                    winnerMessage.setTextColor(Color.parseColor("#112734"));

                    main_menu = findViewById(R.id.btn_main_menu);
                    exit = findViewById(R.id.btn_exit);

                    main_menu.setOnClickListener(view -> {
                        Intent intent = new Intent(MainActivity.this, MainActivity.class);
                        finish();
                        startActivity(intent);
                    });
                    exit.setOnClickListener(view -> {
                        finishAffinity();
                        System.exit(0);
                    });

                    try {
                        FileOutputStream fos = openFileOutput("match_history.txt", MODE_APPEND);
                        String data = p1_name + " vs " + p2_name + " : Winner O\n";
                        fos.write(data.getBytes());
                        fos.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                if (p2_won_rounds == rtw && p1_won_rounds == rtw) {
                    findViewById(R.id.winner_overlay).setVisibility(View.VISIBLE);
                    TextView winnerMessage = findViewById(R.id.winner_message);
                    winnerMessage.setText("DRAW!");
                    winnerMessage.setTextColor(Color.parseColor("#FFD700"));

                    main_menu = findViewById(R.id.btn_main_menu);
                    exit = findViewById(R.id.btn_exit);

                    main_menu.setOnClickListener(view -> {
                        Intent intent = new Intent(MainActivity.this, MainActivity.class);
                        finish();
                        startActivity(intent);
                    });
                    exit.setOnClickListener(view -> {
                        finishAffinity();
                        System.exit(0);
                    });

                    try {
                        FileOutputStream fos = openFileOutput("match_history.txt", MODE_APPEND);
                        String data = p1_name + " vs " + p2_name + " : Winner XO\n";
                        fos.write(data.getBytes());
                        fos.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }


            }
            };

            Button[] cells = {cell_00, cell_01, cell_02,
                    cell_10, cell_11, cell_12,
                    cell_20, cell_21, cell_22};
            for (Button b : cells) {
                b.setOnClickListener(cellClickListener);
            }
    }
    void mhistory()
    {
        setContentView(R.layout.match_history);

        LinearLayout historyContainer = findViewById(R.id.history_container);

        try {
            FileInputStream fis = openFileInput("match_history.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            String line;

            while ((line = reader.readLine()) != null) {
                // Expected format: "Player1 vs Player2 : Winner X"
                String[] parts = line.split(": Winner ");
                String players = parts[0].trim();   // "Player1 vs Player2"
                String winner = parts.length > 1 ? parts[1].trim() : "";

                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
                row.setPadding(0, 8, 0, 8);

                TextView playersView = new TextView(this);
                LinearLayout.LayoutParams playersParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 3f);
                playersView.setLayoutParams(playersParams);
                playersView.setText(players);
                playersView.setTextSize(20);
                playersView.setGravity(Gravity.CENTER);
                playersView.setTypeface(ResourcesCompat.getFont(this, R.font.k2d_regular));

                // Color Player1 and Player2 separately
                if (players.contains("vs")) {
                    String[] playerParts = players.split("vs");
                    if (playerParts.length == 2) {
                        String player1 = playerParts[0].trim();
                        String player2 = playerParts[1].trim();
                        playersView.setText(player1 + " vs " + player2);

                        playersView.setTextColor(Color.parseColor("#5E0030")); // default Player1 colorg.
                    }
                }

                TextView winnerView = new TextView(this);
                LinearLayout.LayoutParams winnerParams = new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
                winnerView.setLayoutParams(winnerParams);
                winnerView.setText(winner);
                winnerView.setTextSize(20);
                winnerView.setGravity(Gravity.CENTER);
                winnerView.setTypeface(ResourcesCompat.getFont(this, R.font.k2d_regular));

                if (winner.equals("X")) {
                    winnerView.setTextColor(Color.parseColor("#5E0030"));
                } else if (winner.equals("O")) {
                    winnerView.setTextColor(Color.parseColor("#5E0030"));
                } else if (winner.equals("XO")) {
                    winnerView.setTextColor(Color.parseColor("#FFD700"));
                }

                row.addView(playersView);
                row.addView(winnerView);
                historyContainer.addView(row);

                View separator = new View(this);
                separator.setLayoutParams(new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, 1));
                separator.setBackgroundColor(Color.parseColor("#CCCCCC"));
                historyContainer.addView(separator);
            }

            reader.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        back = findViewById(R.id.btn_back);
        btn_clear_history = findViewById(R.id.btn_clear_history);
        back.setOnClickListener(view -> {
            Intent intent = new Intent(this, MainActivity.class);
            finish();
            startActivity(intent);
        });

// Clear History button → wipes all saved match history
        btn_clear_history.setOnClickListener(view -> {
            try {
                FileOutputStream fos = openFileOutput("match_history.txt", MODE_PRIVATE);
                fos.write("".getBytes()); // overwrite file with empty content
                fos.close();
                Toast.makeText(this, "History cleared!", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
            mhistory();
        });


    }



    void resetgamestats()
    {
        p1_won_rounds = 0;
        p2_won_rounds = 0;
        currentRound = 1;
    }
    boolean p1won()
    {
        cell_00 = findViewById(R.id.cell_00);
        cell_01 = findViewById(R.id.cell_01);
        cell_02 = findViewById(R.id.cell_02);
        cell_10 = findViewById(R.id.cell_10);
        cell_11 = findViewById(R.id.cell_11);
        cell_12 = findViewById(R.id.cell_12);
        cell_20 = findViewById(R.id.cell_20);
        cell_21 = findViewById(R.id.cell_21);
        cell_22 = findViewById(R.id.cell_22);
        String c00 = cell_00.getText().toString(),c01 = cell_01.getText().toString(),c02 = cell_02.getText().toString(),c10 = cell_10.getText().toString(),c11 = cell_11.getText().toString(),c12 = cell_12.getText().toString(),c20 = cell_20.getText().toString(),c21 = cell_21.getText().toString(),c22 = cell_22.getText().toString();
        return( (c00.equals("X") && c01.equals("X") && c02.equals("X")) ||
                (c10.equals("X") && c11.equals("X") && c12.equals("X")) ||
                (c20.equals("X") && c21.equals("X") && c22.equals("X")) ||
                (c00.equals("X") && c10.equals("X") && c20.equals("X")) ||
                (c01.equals("X") && c11.equals("X") && c21.equals("X")) ||
                (c02.equals("X") && c12.equals("X") && c22.equals("X")) ||
                (c00.equals("X") && c11.equals("X") && c22.equals("X")) ||
                (c02.equals("X") && c11.equals("X") && c20.equals("X")));
    }
    boolean p2won()
    {
        cell_00 = findViewById(R.id.cell_00);
        cell_01 = findViewById(R.id.cell_01);
        cell_02 = findViewById(R.id.cell_02);
        cell_10 = findViewById(R.id.cell_10);
        cell_11 = findViewById(R.id.cell_11);
        cell_12 = findViewById(R.id.cell_12);
        cell_20 = findViewById(R.id.cell_20);
        cell_21 = findViewById(R.id.cell_21);
        cell_22 = findViewById(R.id.cell_22);
        String c00 = cell_00.getText().toString(),c01 = cell_01.getText().toString(),c02 = cell_02.getText().toString(),c10 = cell_10.getText().toString(),c11 = cell_11.getText().toString(),c12 = cell_12.getText().toString(),c20 = cell_20.getText().toString(),c21 = cell_21.getText().toString(),c22 = cell_22.getText().toString();
        return( (c00.equals("O") && c01.equals("O") && c02.equals("O")) ||
                (c10.equals("O") && c11.equals("O") && c12.equals("O")) ||
                (c20.equals("O") && c21.equals("O") && c22.equals("O")) ||
                (c00.equals("O") && c10.equals("O") && c20.equals("O")) ||
                (c01.equals("O") && c11.equals("O") && c21.equals("O")) ||
                (c02.equals("O") && c12.equals("O") && c22.equals("O")) ||
                (c00.equals("O") && c11.equals("O") && c22.equals("O")) ||
                (c02.equals("O") && c11.equals("O") && c20.equals("O")));
    }
    boolean draw()
    {
        cell_00 = findViewById(R.id.cell_00);
        cell_01 = findViewById(R.id.cell_01);
        cell_02 = findViewById(R.id.cell_02);
        cell_10 = findViewById(R.id.cell_10);
        cell_11 = findViewById(R.id.cell_11);
        cell_12 = findViewById(R.id.cell_12);
        cell_20 = findViewById(R.id.cell_20);
        cell_21 = findViewById(R.id.cell_21);
        cell_22 = findViewById(R.id.cell_22);
        String c00 = cell_00.getText().toString(),c01 = cell_01.getText().toString(),c02 = cell_02.getText().toString(),c10 = cell_10.getText().toString(),c11 = cell_11.getText().toString(),c12 = cell_12.getText().toString(),c20 = cell_20.getText().toString(),c21 = cell_21.getText().toString(),c22 = cell_22.getText().toString();
        return((!c00.isEmpty() && !c01.isEmpty() && !c02.isEmpty() && !c10.isEmpty() && !c11.isEmpty() && !c12.isEmpty() && !c20.isEmpty() && !c21.isEmpty() && !c22.isEmpty()));
    }
}

