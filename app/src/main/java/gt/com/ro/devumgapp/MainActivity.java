package gt.com.ro.devumgapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.text.InputType;
import android.widget.EditText;
import android.widget.ImageButton;

public class MainActivity extends AppCompatActivity {

    private EditText edtPassword;
    private ImageButton btnShowPassword;
    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Forzar colores de barra de estado para modo oscuro/azul
        getWindow().setStatusBarColor(getResources().getColor(R.color.bg_blue_darkest, getTheme()));
        getWindow().setNavigationBarColor(getResources().getColor(R.color.bg_blue_darkest, getTheme()));

        edtPassword = findViewById(R.id.edtPassword);
        btnShowPassword = findViewById(R.id.btnShowPassword);

        btnShowPassword.setOnClickListener(v -> {
            if (isPasswordVisible) {
                // Ocultar contraseña
                edtPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                btnShowPassword.setImageResource(R.drawable.ic_visibility);
            } else {
                // Mostrar contraseña
                edtPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                btnShowPassword.setImageResource(R.drawable.ic_visibility_off);
            }
            isPasswordVisible = !isPasswordVisible;
            edtPassword.setSelection(edtPassword.getText().length());
        });
    }
}