package br.senai.levi.atividadeandroid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Third: aberta pela Home através do launcher (registerForActivityResult).
 * Recebe o nome, pede a cor favorita e devolve com setResult(RESULT_OK, ...) + finish().
 * Se o usuário sair pelo botão Voltar do sistema, o resultado é RESULT_CANCELED
 * (comportamento padrão) e a Home mostra "Nenhuma cor escolhida".
 */
public class ThirdActivity extends AppCompatActivity {

    private EditText editCor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        TextView txtSaudacao = findViewById(R.id.txtSaudacaoThird);
        editCor = findViewById(R.id.editCor);
        Button btnDevolverCor = findViewById(R.id.btnDevolverCor);

        // Nome enviado pela Home
        String nome = getIntent().getStringExtra(MainActivity.EXTRA_NOME);
        if (nome == null || nome.trim().isEmpty()) {
            nome = getString(R.string.visitante);
        }
        txtSaudacao.setText(getString(R.string.saudacao, nome));

        btnDevolverCor.setOnClickListener(v -> devolverCor());
    }

    private void devolverCor() {
        String cor = editCor.getText().toString().trim();
        if (cor.isEmpty()) {
            editCor.setError(getString(R.string.erro_cor_vazia));
            editCor.requestFocus();
            return;
        }

        Intent dados = new Intent();
        dados.putExtra(MainActivity.EXTRA_COR, cor);
        setResult(RESULT_OK, dados);
        finish();
    }
}
