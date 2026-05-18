package br.feevale.ameacasambientais;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ViewEditAmeacas extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private EditText editTextEndereco, editTextData, editTextDescricao;
    private Ameaca ameaca;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_edit_ameacas);

        dbHelper = new DatabaseHelper(this);
        editTextEndereco = findViewById(R.id.editTextEndereco);
        editTextData = findViewById(R.id.editTextData);
        editTextDescricao = findViewById(R.id.editTextDescricao);

        ameaca = (Ameaca) getIntent().getSerializableExtra("ameaca");
        if (ameaca != null) {
            editTextEndereco.setText(ameaca.getEndereco());
            editTextData.setText(ameaca.getData());
            editTextDescricao.setText(ameaca.getDescricao());
        }

        findViewById(R.id.btnAtualizar).setOnClickListener(v -> atualizarAmeaca());
        findViewById(R.id.btnExcluir).setOnClickListener(v -> confirmarExclusao());
    }

    private void confirmarExclusao() {
        new AlertDialog.Builder(this)
                .setTitle("Excluir Ameaça")
                .setMessage("Deseja realmente excluir esta ameaça?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    dbHelper.deleteAmeaca(ameaca.getId());
                    Toast.makeText(this, "Ameaça excluída com sucesso", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("Não", null)
                .show();
    }

    private void atualizarAmeaca() {
        String endereco = editTextEndereco.getText().toString().trim();
        String data = editTextData.getText().toString().trim();
        String descricao = editTextDescricao.getText().toString().trim();

        if (endereco.isEmpty() || data.isEmpty() || descricao.isEmpty()) {
            Toast.makeText(this, "Por favor, preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        ameaca.setEndereco(endereco);
        ameaca.setData(data);
        ameaca.setDescricao(descricao);

        dbHelper.updateAmeaca(ameaca);
        Toast.makeText(this, "Ameaça atualizada com sucesso", Toast.LENGTH_SHORT).show();
        finish();
    }
}
