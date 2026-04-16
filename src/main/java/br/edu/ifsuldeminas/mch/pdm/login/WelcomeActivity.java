package br.edu.ifsuldeminas.mch.pdm.login;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import java.text.MessageFormat;

public class WelcomeActivity extends AppCompatActivity {

    private Button buttonTakePicture;
    private ImageView imageViewPicture;
    private Bitmap fotoTirada;

    // 1. Definindo o Launcher para a Câmera (ActivityResult API)
    private ActivityResultLauncher<Void> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.TakePicturePreview(),
            bitmap -> {
                if (bitmap != null) {
                    fotoTirada = bitmap;
                    // Exibe a foto na tela de Welcome
                    imageViewPicture.setImageBitmap(fotoTirada);

                    // 2. Prepara o retorno para a MainActivity
                    Intent returnIntent = new Intent();
                    returnIntent.putExtra("data", fotoTirada); // A chave deve ser "data"
                    setResult(Activity.RESULT_OK, returnIntent);

                    // Opcional: Se quiser que volte sozinho após tirar a foto, descomente a linha abaixo:
                    // finish();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity_welcome_id), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Recupera o nome do usuário vindo da Main
        String userName = getIntent().getStringExtra("USER_NAME");
        if (userName == null) userName = "";

        String finalMessage = MessageFormat.format("{0} {1}!",
                getText(R.string.welcome_message), userName);

        View viewLayout = findViewById(R.id.activity_welcome_id);
        Snackbar.make(viewLayout, finalMessage, Snackbar.LENGTH_LONG).show();

        buttonTakePicture = findViewById(R.id.buttonTakePictureId);
        imageViewPicture = findViewById(R.id.imageViewPictureId);

        // 3. Aciona a câmera usando a nova API
        buttonTakePicture.setOnClickListener(view -> {
            cameraLauncher.launch(null);
        });

        // Botão opcional para confirmar e voltar (caso não queira que volte automático)
        // Você pode usar o botão de voltar do próprio Android ou o Up Navigation
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}