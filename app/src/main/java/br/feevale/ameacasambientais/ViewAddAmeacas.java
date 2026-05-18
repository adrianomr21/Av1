package br.feevale.ameacasambientais;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ViewAddAmeacas extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private EditText editTextEndereco, editTextData, editTextDescricao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_add_ameacas);

        dbHelper = new DatabaseHelper(this);
        editTextEndereco = findViewById(R.id.editTextEndereco);
        editTextData = findViewById(R.id.editTextData);
        editTextDescricao = findViewById(R.id.editTextDescricao);

        findViewById(R.id.btnAdicionar).setOnClickListener(v -> salvarAmeaca());
    }

    private void salvarAmeaca() {
        String endereco = editTextEndereco.getText().toString().trim();
        String data = editTextData.getText().toString().trim();
        String descricao = editTextDescricao.getText().toString().trim();

        if (endereco.isEmpty() || data.isEmpty() || descricao.isEmpty()) {
            Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        Ameaca ameaca = new Ameaca();
        ameaca.setEndereco(endereco);
        ameaca.setData(data);
        ameaca.setDescricao(descricao);

        dbHelper.insertAmeaca(ameaca);
        Toast.makeText(this, "Ameaça salva com sucesso", Toast.LENGTH_SHORT).show();
        finish();
    }
}
