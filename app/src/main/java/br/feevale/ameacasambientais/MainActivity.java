package br.feevale.ameacasambientais;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listViewAmeacas;
    private AmeacaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        listViewAmeacas = findViewById(R.id.listViewAmeacas);

        loadAmeacas();

        listViewAmeacas.setOnItemClickListener((parent, view, position, id) -> {
            Ameaca ameaca = adapter.getItem(position);
            Intent intent = new Intent(this, ViewEditAmeacas.class);
            intent.putExtra("ameaca", ameaca);
            startActivity(intent);
        });

        listViewAmeacas.setOnItemLongClickListener((parent, view, position, id) -> {
            Ameaca ameaca = adapter.getItem(position);
            confirmDelete(ameaca);
            return true;
        });

        Button btnNovaAmeaca = findViewById(R.id.btnNovaAmeaca);
        btnNovaAmeaca.setOnClickListener(v -> {
            Intent intent = new Intent(this, ViewAddAmeacas.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAmeacas();
    }

    private void loadAmeacas() {
        List<Ameaca> ameacas = dbHelper.getAllAmeacas();
        adapter = new AmeacaAdapter(this, ameacas);
        listViewAmeacas.setAdapter(adapter);
    }

    private void confirmDelete(Ameaca ameaca) {
        new AlertDialog.Builder(this)
                .setTitle("Excluir Ameaça")
                .setMessage("Deseja realmente excluir esta ameaça?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    dbHelper.deleteAmeaca(ameaca.getId());
                    loadAmeacas();
                    Toast.makeText(this, "Ameaça excluída", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Não", null)
                .show();
    }
}
