package br.senai.levi.atividadeandroid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Second: recebe o nome, pede a cidade e devolve para a Home
 * ABRINDO A HOME DE NOVO com startActivity (sem setResult e sem finish).
 */
public class SecondActivity extends AppCompatActivity {

    private EditText editCidade;
    private String nome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView txtSaudacao = findViewById(R.id.txtSaudacaoSecond);
        editCidade = findViewById(R.id.editCidade);
        Button btnEnviarCidade = findViewById(R.id.btnEnviarCidade);

        // Nome enviado pela Home
        nome = getIntent().getStringExtra(MainActivity.EXTRA_NOME);
        if (nome == null || nome.trim().isEmpty()) {
            nome = getString(R.string.visitante);
        }
        txtSaudacao.setText(getString(R.string.saudacao, nome));

        btnEnviarCidade.setOnClickListener(v -> enviarCidadeParaHome());
    }

    private void enviarCidadeParaHome() {
        String cidade = editCidade.getText().toString().trim();
        if (cidade.isEmpty()) {
            editCidade.setError(getString(R.string.erro_cidade_vazia));
            editCidade.requestFocus();
            return;
        }

        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra(MainActivity.EXTRA_CIDADE, cidade);
        intent.putExtra(MainActivity.EXTRA_NOME, nome);
        // CLEAR_TOP + SINGLE_TOP: volta para a Home que já está na pilha (ela recebe em onNewIntent)
        // em vez de empilhar uma Home nova por cima da Second.
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        // Sem setResult e sem finish(), como pede o exercício.
    }
}
