package com.example.mintychat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvInisialProfile, tvNamaProfile, tvNegaraProfile, tvBioProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvInisialProfile = findViewById(R.id.tvInisialProfile);
        tvNamaProfile = findViewById(R.id.tvNamaProfile);
        tvNegaraProfile = findViewById(R.id.tvNegaraProfile);
        tvBioProfile = findViewById(R.id.tvBioProfile);

        muatDataProfil();

        // Klik ikon edit atau bio untuk mengisi/mengubah bio jika diinginkan
        findViewById(R.id.btnEditProfile).setOnClickListener(v -> tampilkanDialogBio());
        tvBioProfile.setOnClickListener(v -> tampilkanDialogBio());

        findViewById(R.id.btnShareProfile).setOnClickListener(v ->
                Toast.makeText(this, "Profil " + tvNamaProfile.getText(), Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnCariProfile).setOnClickListener(v ->
                Toast.makeText(this, "Cari pengaturan profil", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.menuLangganan).setOnClickListener(v ->
                Toast.makeText(this, "Langganan MintyChat", Toast.LENGTH_SHORT).show()
        );
        findViewById(R.id.menuPerangkatTertaut).setOnClickListener(v ->
                Toast.makeText(this, "Perangkat tertaut", Toast.LENGTH_SHORT).show()
        );
        findViewById(R.id.menuAkun).setOnClickListener(v ->
                Toast.makeText(this, "Pengaturan akun", Toast.LENGTH_SHORT).show()
        );
        findViewById(R.id.menuPrivasi).setOnClickListener(v ->
                Toast.makeText(this, "Pengaturan privasi", Toast.LENGTH_SHORT).show()
        );
        findViewById(R.id.menuTampilan).setOnClickListener(v ->
                Toast.makeText(this, "Pengaturan tampilan", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.navChat).setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
        findViewById(R.id.navStory).setOnClickListener(v -> {
            startActivity(new Intent(this, StoryActivity.class));
            finish();
        });
        findViewById(R.id.navCommunity).setOnClickListener(v -> {
            startActivity(new Intent(this, CommunityActivity.class));
            finish();
        });
        findViewById(R.id.navCall).setOnClickListener(v -> {
            startActivity(new Intent(this, CallActivity.class));
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        muatDataProfil();
    }

    private void muatDataProfil() {
        String namaLogin = UserSessionManager.getNama(this);
        String namaTampil = (namaLogin == null || namaLogin.trim().isEmpty())
                ? "Pengguna MintyChat"
                : namaLogin.trim();

        String negaraTampil = UserSessionManager.getNegara(this);
        String bioTampil = UserSessionManager.getBio(this);

        tvNamaProfile.setText(namaTampil);
        tvNegaraProfile.setText(negaraTampil);
        tvBioProfile.setText(bioTampil); // Tetap kosong "" jika belum diisi

        String inisial = namaTampil.substring(0, 1).toUpperCase();
        tvInisialProfile.setText(inisial);
    }

    private void tampilkanDialogBio() {
        EditText inputBio = new EditText(this);
        inputBio.setHint("Tulis bio kamu...");
        inputBio.setText(UserSessionManager.getBio(this));

        new AlertDialog.Builder(this)
                .setTitle("Edit Bio")
                .setView(inputBio)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    UserSessionManager.simpanBio(this, inputBio.getText().toString());
                    muatDataProfil();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
