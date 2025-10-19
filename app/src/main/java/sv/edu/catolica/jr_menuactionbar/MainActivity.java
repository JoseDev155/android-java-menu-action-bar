package sv.edu.catolica.jr_menuactionbar;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView info;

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

        info = findViewById(R.id.info);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.add) {
            info.setText("Se eligio la opcion Agregar");
        }
        if (item.getItemId() == R.id.search) {
            info.setText("Se eligio la opcion Buscar");
        }
        if (item.getItemId() == R.id.edit) {
            info.setText("Se eligio la opcion Modificar");
        }
        if (item.getItemId() == R.id.delete) {
            info.setText("Se eligio la opcion Eliminar");
        }
        if (item.getItemId() == R.id.actions_settings) {
            info.setText("Se eligio la opcion Configurar");
        }
        return super.onOptionsItemSelected(item);
    }
}