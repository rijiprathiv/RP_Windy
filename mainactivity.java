package com.example.fanny;
import android.content.Context;
import android.hardware.Consumer IrManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.widget.ImageView;
import android.animation.ObjectAnimator;
import android.animation. ValueAnimator;
import android.view.animation. Linear Interpolator;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
public class MainActivity extends AppCompatActivity {
    private ImageView imgFan;
    Consumer IrManager irManager;
    ObjectAnimator fanAnimator;
    private void startFan (long duration) {
        if (fanAnimator != null) {
        }
        fanAnimator.cancel();
        fanAnimator = ObjectAnimator.ofFloat(imgFan, "rotation", Of, 360f);
        fanAnimator.setDuration (duration);
        fanAnimator.setRepeatCount(ValueAnimator. INFINITE);
        fanAnimator.setInterpolator (new Linear Interpolator()); fanAnimator.start();
    }
    private void stopFan() {
        if (fanAnimator != null) {
            fanAnimator.cancel();
        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imgFan findViewById(R.id.imgFan);
        imgFan findViewById(R.id.imgFan);
        imgFan.setPivotX(imgFan.getWidth() / 2f);
        imgFan.setPivotY(imgFan.getHeight() / 2f);
        TextView txtStatus = findViewById(R.id.txtStatus);
        Button btn0nOff = findViewById(R.id.btn0n0ff);
        Button btnSpeed1 = findViewById(R.id.btnSpeed1);
        Button btnSpeed2 = findViewById(R.id.btnSpeed2);
        Button btnSpeed3 = findViewById(R.id.btnSpeed3);
// Initialize IR Manager
        irManager (Consumer IrManager) getSystemService(Context.CONSUMER_IR_SERVICE);
        if (irManager == null || ! irManager.hasIrEmitter()) {
            Toast.makeText(this, " IR Blaster NOT available", Toast.LENGTH_LONG).show();
            return;
        } else {
            Toast.makeText(this, " IR Blaster READY", Toast.LENGTH_SHORT).show();
        }
// IR frequency (standard)
        int frequency = 38000;
// Example NEC-style patterns (TEMP TEST SIGNALS)
        int[] IR_ON (9000, 4500, 560, 560, 560, 1690, 560, 560, 560, 560};
        int[] IR_S1 = {9000, 4500, 560, 560, 560, 560, 560, 1690, 560, 560};
        int[] IR_S2 = 9000, 4500, 560, 1690, 560, 560, 560, 560, 560, 560};
        int[] IR_S3 = 9000, 4500, 560, 560, 560, 560, 560, 560, 560, 1690};
        btn0nOff.setOnClickListener(v -> {
stopFan();
txtStatus.setText("Current speed: OFF");
irManager.transmit (frequency, IR_ON);
Toast.makeText(this, "ON signal sent", Toast.LENGTH_SHORT).show();
});
        btnSpeed1.setOnClickListener(v -> {
startFan (1000);
txtStatus.setText("Current speed: Speed 1");
irManager.transmit (frequency, IR_S1);
Toast.makeText(this, "Speed 1 sent", Toast.LENGTH_SHORT).show();
});
        btnSpeed2.setOnClickListener (v -> {
startFan (700);
txtStatus.setText("Current speed: Speed 2");
irManager.transmit (frequency, IR_S2);
});
        Toast.makeText(this, "Speed 2 sent", Toast.LENGTH_SHORT).show();
btnSpeed3.setOnClickListener(v -> {
startFan (400);
txtStatus.setText("Current speed: Speed 3");
irManager.transmit (frequency, IR_S3);
Toast.makeText(this, "Speed 3 sent", Toast.LENGTH_SHORT).show();
});
        imgFan.getViewTreeObserver().addOnGlobalLayoutListener(() -> {
            imgFan.setPivotX(imgFan.getWidth() / 2f);
        });
        imgFan.setPivotY(imgFan.getHeight() / 2f);
        }
        }
