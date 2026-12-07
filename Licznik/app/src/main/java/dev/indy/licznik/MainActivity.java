package dev.indy.licznik;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView _tvCounter;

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

        this._tvCounter = this.findViewById(R.id.tvCounter);

        Toolbar toolbar = this.findViewById(R.id.toolbar);
        this.setSupportActionBar(toolbar);

        this.reset();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        this.getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if(id == R.id.actionSubtract) {
            this.decrement();
            return true;
        } else if(id == R.id.actionAdd) {
            this.increment();
            return true;
        } else if(id == R.id.actionReset) {
            this.reset();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private int getCurrent() {
        return Integer.parseInt(this._tvCounter.getText().toString());
    }

    private void decrement() {
        this._tvCounter.setText(String.valueOf(this.getCurrent() - 1));
    }

    private void increment() {
        this._tvCounter.setText(String.valueOf(this.getCurrent() + 1));
    }

    private void reset() {
        this._tvCounter.setText("0");
    }
}