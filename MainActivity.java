package com.example.headshot;

import android.app.Activity;
import android.graphics.PixelFormat;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private WindowManager windowManager;
    private View overlayView;
    private boolean isPanelVisible = true;
    private boolean headshotEnabled = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        overlayView = LayoutInflater.from(this).inflate(R.layout.panel_layout, null);
        
        // Configurações do Overlay
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        );
        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 50;
        params.y = 50;

        windowManager.addView(overlayView, params);

        Button btnToggle = overlayView.findViewById(R.id.btn_toggle);
        Button btnActivate = overlayView.findViewById(R.id.btn_activate);
        TextView tvStatus = overlayView.findViewById(R.id.tv_status);

        btnActivate.setOnClickListener(v -> {
            headshotEnabled = !headshotEnabled;
            if (headshotEnabled) {
                tvStatus.setText("HS: ATIVO");
                Toast.makeText(MainActivity.this, "Headshot no Pescoço: Ligado", Toast.LENGTH_SHORT).show();
            } else {
                tvStatus.setText("HS: DESLIGADO");
                Toast.makeText(MainActivity.this, "Headshot no Pescoço: Desligado", Toast.LENGTH_SHORT).show();
            }
        });

        btnToggle.setOnClickListener(v -> {
            if (isPanelVisible) {
                windowManager.removeView(overlayView);
                isPanelVisible = false;
            } else {
                windowManager.addView(overlayView, params);
                isPanelVisible = true;
            }
        });
    }
}
