package dev.indy.aplikacja;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private EditText _etMessage;
    private TextView _tvSettings;
    private Switch[] _switches;

    private Map<Integer, Integer> _sections;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        this._etMessage = this.findViewById(R.id.etMessage);
        this._tvSettings = this.findViewById(R.id.tvSettings);

        this._sections = Map.of(
            R.id.navForm, R.id.layoutForm,
            R.id.navSettings, R.id.layoutSettings
        );
        this._switches = new Switch[] {
            this.findViewById(R.id.swNotifications),
            this.findViewById( R.id.swDarkMode),
            this.findViewById(R.id.swSound),
            this.findViewById(R.id.swAutoSave)
        };

        for(Switch sw : this._switches) sw.setOnClickListener(v -> this.updateSettings());

        this.setSupportActionBar(this.findViewById(R.id.toolbar));
        this.setUpBottomNavigation();

        this.updateSettings();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        this.getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if(id == R.id.actionShare) {
            this.share();
            return true;
        } else if(id == R.id.actionClear) {
            this.clear();
            return true;
        } else if(id == R.id.actionDefault) {
            this.restoreDefault();
            return true;
        } else if(id == R.id.actionAbout) {
            this.about();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void setUpBottomNavigation() {
        BottomNavigationView nav = this.findViewById(R.id.bottomNavigationView);
        nav.setOnItemSelectedListener(item -> this.showSection(item.getItemId()));
    }

    private void updateSettings() {
        StringBuilder settings = new StringBuilder();
        for(Switch sw : this._switches)
            settings.append(String.format("%s: %s\n", sw.getText().toString(), sw.isChecked() ? "ON" : "OFF"));

        this._tvSettings.setText(settings.toString());
    }

    private void share() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, this._etMessage.getText().toString());

        this.startActivity(intent);
    }

    private void clear() {
        this._etMessage.setText("");
    }

    private void restoreDefault() {
        new AlertDialog.Builder(this)
            .setTitle(R.string.defaultConfirmTitle)
            .setMessage(R.string.defaultConfirmMessage)
            .setPositiveButton(R.string.yesDefault, (dialog, which) -> {
                for(Switch sw : this._switches)
                    sw.setChecked(false);

                this.updateSettings();
            }).setNegativeButton(R.string.cancel, null)
            .show();
    }

    private void about() {
        Intent intent = new Intent(this, AboutActivity.class);
        this.startActivity(intent);
    }

    private boolean showSection(int id) {
        if(!this._sections.containsKey(id)) return false;

        for(Map.Entry<Integer, Integer> section : this._sections.entrySet()) {
            int sId = section.getKey();
            View v = this.findViewById(section.getValue());
            if(sId == id) v.setVisibility(View.VISIBLE);
            else v.setVisibility(View.GONE);
        }

        return true;
    }
}