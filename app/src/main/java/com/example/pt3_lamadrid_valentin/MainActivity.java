package com.example.pt3_lamadrid_valentin;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private int countCreate = 0;
    private int countStart = 0;
    private int countRestart = 0;
    private int countResume = 0;
    private int countPause = 0;
    private int countStop = 0;
    private int countDestroy = 0;

    private TextView tvCreate, tvStart, tvRestart, tvResume, tvPause, tvStop, tvDestroy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCreate = findViewById(R.id.tv_onCreate);
        tvStart = findViewById(R.id.tv_onStart);
        tvRestart = findViewById(R.id.tv_onRestart);
        tvResume = findViewById(R.id.tv_onResume);
        tvPause = findViewById(R.id.tv_onPause);
        tvStop = findViewById(R.id.tv_onStop);
        tvDestroy = findViewById(R.id.tv_onDestroy);

        countCreate++;
        ActuliazarTxT();
        Toast.makeText(this, "onCreate() executat", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStart() {
        super.onStart();
        countStart++;
        ActuliazarTxT();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        countRestart++;
        ActuliazarTxT();
    }

    @Override
    protected void onResume() {
        super.onResume();
        countResume++;
        ActuliazarTxT();
    }

    @Override
    protected void onPause() {
        super.onPause();
        countPause++;
        ActuliazarTxT();
    }

    @Override
    protected void onStop() {
        super.onStop();
        countStop++;
        ActuliazarTxT();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        countDestroy++;
        ActuliazarTxT();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("countCreate", countCreate);
        outState.putInt("countStart", countStart);
        outState.putInt("countRestart", countRestart);
        outState.putInt("countResume", countResume);
        outState.putInt("countPause", countPause);
        outState.putInt("countStop", countStop);
        outState.putInt("countDestroy", countDestroy);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        countCreate = savedInstanceState.getInt("countCreate");
        countStart = savedInstanceState.getInt("countStart");
        countRestart = savedInstanceState.getInt("countRestart");
        countResume = savedInstanceState.getInt("countResume");
        countPause = savedInstanceState.getInt("countPause");
        countStop = savedInstanceState.getInt("countStop");
        countDestroy = savedInstanceState.getInt("countDestroy");
        ActuliazarTxT();
    }
    private void ActuliazarTxT() {
        tvCreate.setText(String.format(getString(R.string.create), countCreate));
        tvStart.setText(String.format(getString(R.string.start), countStart));
        tvRestart.setText(String.format(getString(R.string.restart), countRestart));
        tvResume.setText(String.format(getString(R.string.resume), countResume));
        tvPause.setText(String.format(getString(R.string.pause), countPause));
        tvStop.setText(String.format(getString(R.string.stop), countStop));
        tvDestroy.setText(String.format(getString(R.string.destroy), countDestroy));
    }

}
