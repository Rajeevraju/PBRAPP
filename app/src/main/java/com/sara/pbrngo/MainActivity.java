package com.sara.pbrngo;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.sara.pbrngo.usermanagement.Login;

public class MainActivity extends AppCompatActivity {
    private static final long SPLASH_DURATION_MS = 2000; // total time on splash;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ImageView logo = findViewById(R.id.logo);
        TextView appTitle = findViewById(R.id.appTitle);
        TextView tagline = findViewById(R.id.tagline);
        ProgressBar progress = findViewById(R.id.progress);

        Animation fade = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        animateIn(logo, fade, 0);
        animateIn(appTitle, fade, 120);
        animateIn(tagline, fade, 240);
        animateIn(progress, fade, 360);


        // Move to MainActivity after delay
        new Handler().postDelayed(() -> {
            startActivity(new Intent(MainActivity.this, Login.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, SPLASH_DURATION_MS);
    }

    private void animateIn(View v, Animation anim, long startOffset) {
        anim.setStartOffset(startOffset);
        v.startAnimation(anim);
        v.setAlpha(1f);
    }
}