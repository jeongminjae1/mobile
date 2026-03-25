package com.example.app0324;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main4);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ProgressBar progressBar = findViewById(R.id.progressBar);
        progressBar.setProgress(30);
        progressBar.setSecondaryProgress(70);
        TextView textView = findViewById(R.id.textView2);
        textView.setText("진행률 : " + progressBar.getProgress());
        SeekBar seekBar = findViewById(R.id.seekBar);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                textView.setText("진행률 : " + progress);
                ImageView imageView = findViewById(R.id.imageView6);
                ImageView imageView2 = findViewById(R.id.imageView7);
                ImageView imageView3 = findViewById(R.id.imageView8);
                if (progress <= 30) {
                    imageView.setVisibility(ImageView.VISIBLE);
                    imageView2.setVisibility(ImageView.INVISIBLE);
                    imageView3.setVisibility(ImageView.INVISIBLE);
                }else if (progress <= 70) {
                    imageView.setVisibility(ImageView.INVISIBLE);
                    imageView2.setVisibility(ImageView.VISIBLE);
                    imageView3.setVisibility(ImageView.INVISIBLE
                }else {
                    imageView.setVisibility(ImageView.INVISIBLE);
                    imageView2.setVisibility(ImageView.INVISIBLE);
                    imageView3.setVisibility(ImageView.VISIBLE);


            }


        }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            });
    }
}