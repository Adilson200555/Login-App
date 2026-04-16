package br.edu.ifsuldeminas.mch.pdm.login;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String USER_NAME = "emerson";
    private static final String PW = "admin";
    private static final String LOG_TAG = "login_activity_main";

    private Button buttonLogin;
    private Button buttonRegister;
    private Button buttonForgotPW;

    private EditText editTextUser;
    private EditText editTextPW;

    // 1. Variável para o ImageView que exibirá a foto retornada
    private ImageView imageViewFoto;

    // 2. Novo Launcher usando StartActivityForResult (o contrato padrão para retorno de dados)
    private ActivityResultLauncher<Intent> startWelcomeActLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                            // Pega a foto que veio da WelcomeActivity
                            Bundle extras = result.getData().getExtras();
                            if (extras != null && extras.containsKey("data")) {
                                Bitmap imageBitmap = (Bitmap) extras.get("data");

                                // Exibe a foto no ImageView
                                imageViewFoto.setImageBitmap(imageBitmap);
                                imageViewFoto.setVisibility(View.VISIBLE);
                            }
                        }
                    });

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

        // Inicialização dos componentes
        buttonLogin = findViewById(R.id.buttonLoginId);
        buttonRegister = findViewById(R.id.buttonRegisterId);
        buttonForgotPW = findViewById(R.id.buttonForgotPWId);
        editTextUser = findViewById(R.id.textInputEditTextUserId);
        editTextPW = findViewById(R.id.textInputEditTextPwId);

        // 3. Vinculando o ImageView do XML (lembre-se de criar este ID no activity_main.xml)
        imageViewFoto = findViewById(R.id.imageViewCircularId);

        // Ação do botão Login
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userName = editTextUser.getText().toString();
                String userPW = editTextPW.getText().toString();

                if (USER_NAME.equals(userName) && PW.equals(userPW)) {
                    // 4. Chamando a WelcomeActivity esperando resultado
                    Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
                    intent.putExtra("USER_NAME", userName);
                    startWelcomeActLauncher.launch(intent);
                } else {
                    Toast.makeText(getBaseContext(), R.string.invalid_user_or_pw, Toast.LENGTH_LONG).show();
                    editTextUser.requestFocus();
                }
            }
        });

        // Outros botões
        buttonRegister.setOnClickListener(new RegisterClickListener());
        buttonForgotPW.setOnClickListener(view -> {
            Toast.makeText(view.getContext(), R.string.button_forgot_pw_clicked, Toast.LENGTH_SHORT).show();
        });

        Log.i(LOG_TAG, "Método onCreate executou!");
    }

    // Métodos de ciclo de vida mantidos para log
    @Override protected void onDestroy() { super.onDestroy(); Log.i(LOG_TAG, "Fechada."); }
    @Override protected void onStart() { super.onStart(); Log.i(LOG_TAG, "onStart."); }
    @Override protected void onResume() { super.onResume(); Log.i(LOG_TAG, "onResume."); }
    @Override protected void onStop() { super.onStop(); Log.i(LOG_TAG, "onStop."); }
    @Override protected void onPause() { super.onPause(); Log.i(LOG_TAG, "onPause."); }
}