package dev.indy.pizzaorderer;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_summary);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent summary = this.getIntent();

        ((TextView) this.findViewById(R.id.tvSummarySize)).setText(
            this.getString(R.string.formatSummarySize, summary.getStringExtra(MainActivity.EXTRA_SIZE))
        );
        ((TextView) this.findViewById(R.id.tvSummaryToppings)).setText(
            this.getString(R.string.formatSummaryToppings, Arrays.stream(
                    Objects.requireNonNull(summary.getStringArrayExtra(MainActivity.EXTRA_TOPPINGS))
                ).map(topping -> this.getString(R.string.formatSummaryTopping, topping))
                .collect(Collectors.joining("\n"))
            )
        );
        ((TextView) this.findViewById(R.id.tvSummaryAmount)).setText(
            this.getString(R.string.formatSummaryAmount, summary.getIntExtra(MainActivity.EXTRA_AMOUNT, 0))
        );
        ((TextView) this.findViewById(R.id.tvSummaryPizzaForKruk)).setText(
            this.getString(R.string.formatSummaryPizzaForKruk, summary.getBooleanExtra(MainActivity.EXTRA_PIZZA_FOR_KRUK, true) ?
                this.getString(R.string.yes) :
                this.getString(R.string.no)
            )
        );
        ((TextView) this.findViewById(R.id.tvSummaryAddress)).setText(
            this.getString(R.string.formatSummaryAddress, summary.getStringExtra(MainActivity.EXTRA_ADDRESS))
        );

        Snackbar.make(this.findViewById(R.id.main), R.string.orderPlaced, Snackbar.LENGTH_LONG)
            .setAction(R.string.undo, v -> this.undoSubmit())
            .show();

        this.findViewById(R.id.btnOrderAgain).setOnClickListener(v -> this.goBack());
        this.findViewById(R.id.btnCall).setOnClickListener(v -> this.call());

        Toolbar toolbar = this.findViewById(R.id.toolbar);
        this.setSupportActionBar(toolbar);
        Objects.requireNonNull(this.getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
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
            return true;
        } else if(id == R.id.actionAbout) {
            return true;
        } else if(id == R.id.actionClear) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void undoSubmit() {
        this.setResult(RESULT_CANCELED);
        this.finish();
    }

    private void goBack() {
        this.setResult(RESULT_OK);
        this.finish();
    }

    private void call() {
        try {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse(
                    String.format("tel:%s", this.getString(R.string.phoneNumber))
            ));
            this.startActivity(intent);
        } catch(ActivityNotFoundException e) {
            Toast.makeText(this, R.string.errorNoApp, Toast.LENGTH_SHORT).show();
        }
    }
}