package br.senai.levi.atividadeandroid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Home do app.
 *
 * Compara as duas formas de receber informação de volta:
 *  - Second: devolve a cidade abrindo a Home de novo com startActivity (sem setResult/finish).
 *  - Third: devolve a cor com setResult + finish, e a Home recebe pelo launcher
 *    (registerForActivityResult), declarado como campo da classe.
 */
public class MainActivity extends AppCompatActivity {

    // Chaves usadas nos extras das Intents (compartilhadas com Second e Third)
    public static final String EXTRA_NOME = "br.senai.levi.atividadeandroid.EXTRA_NOME";
    public static final String EXTRA_CIDADE = "br.senai.levi.atividadeandroid.EXTRA_CIDADE";
    public static final String EXTRA_COR = "br.senai.levi.atividadeandroid.EXTRA_COR";

    // Chaves para guardar o estado ao girar a tela
    private static final String ESTADO_RESPOSTA_SECOND = "estado_resposta_second";
    private static final String ESTADO_RESPOSTA_THIRD = "estado_resposta_third";

    private EditText editNome;
    private TextView txtRespostaSecond;
    private TextView txtRespostaThird;

    // Launcher declarado como CAMPO da classe: precisa ser registrado antes da Activity
    // chegar ao estado STARTED, por isso não pode ser criado dentro do clique do botão.
    private final ActivityResultLauncher<Intent> thirdLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    this::tratarRetornoDaThird);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editNome = findViewById(R.id.editNome);
        txtRespostaSecond = findViewById(R.id.txtRespostaSecond);
        txtRespostaThird = findViewById(R.id.txtRespostaThird);
        Button btnAbrirSecond = findViewById(R.id.btnAbrirSecond);
        Button btnAbrirThird = findViewById(R.id.btnAbrirThird);

        // Recupera os textos de resposta se a tela foi recriada (ex.: rotação)
        if (savedInstanceState != null) {
            txtRespostaSecond.setText(savedInstanceState.getCharSequence(ESTADO_RESPOSTA_SECOND));
            txtRespostaThird.setText(savedInstanceState.getCharSequence(ESTADO_RESPOSTA_THIRD));
        }

        btnAbrirSecond.setOnClickListener(v -> abrirSecond());
        btnAbrirThird.setOnClickListener(v -> abrirThird());

        // Caso a Home tenha sido criada do zero pela Second, a cidade chega aqui
        tratarIntentRecebida(getIntent());
    }

    /**
     * Como a Home é singleTop e a Second usa FLAG_ACTIVITY_CLEAR_TOP | FLAG_ACTIVITY_SINGLE_TOP,
     * a instância que já existe é reaproveitada e a nova Intent (com a cidade) chega aqui.
     * Assim a cor vinda da Third, que já estava na tela, não se perde.
     */
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        tratarIntentRecebida(intent);
    }

    private void tratarIntentRecebida(Intent intent) {
        if (intent == null) {
            return;
        }
        String cidade = intent.getStringExtra(EXTRA_CIDADE);
        if (cidade != null) {
            txtRespostaSecond.setText(getString(R.string.cidade_recebida, cidade));
        }
        // Se a Home foi recriada, devolve também o nome ao campo
        String nome = intent.getStringExtra(EXTRA_NOME);
        if (nome != null && editNome.getText().toString().trim().isEmpty()) {
            editNome.setText(nome);
        }
    }

    /** Lê o nome digitado; mostra erro no campo e devolve null se estiver vazio. */
    private String lerNome() {
        String nome = editNome.getText().toString().trim();
        if (nome.isEmpty()) {
            editNome.setError(getString(R.string.erro_nome_vazio));
            editNome.requestFocus();
            return null;
        }
        return nome;
    }

    private void abrirSecond() {
        String nome = lerNome();
        if (nome == null) {
            return;
        }
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra(EXTRA_NOME, nome);
        // Forma 1: só startActivity. A resposta volta por outra startActivity feita pela Second.
        startActivity(intent);
    }

    private void abrirThird() {
        String nome = lerNome();
        if (nome == null) {
            return;
        }
        Intent intent = new Intent(this, ThirdActivity.class);
        intent.putExtra(EXTRA_NOME, nome);
        // Forma 2: abre pelo launcher, que recebe o resultado em tratarRetornoDaThird
        thirdLauncher.launch(intent);
    }

    /** Callback do launcher: chamado quando a Third termina. */
    private void tratarRetornoDaThird(ActivityResult resultado) {
        Intent dados = resultado.getData();
        if (resultado.getResultCode() == RESULT_OK && dados != null
                && dados.getStringExtra(EXTRA_COR) != null) {
            String cor = dados.getStringExtra(EXTRA_COR);
            txtRespostaThird.setText(getString(R.string.cor_recebida, cor));
        } else {
            // RESULT_CANCELED: usuário saiu da Third pelo botão Voltar do sistema
            txtRespostaThird.setText(R.string.nenhuma_cor);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putCharSequence(ESTADO_RESPOSTA_SECOND, txtRespostaSecond.getText());
        outState.putCharSequence(ESTADO_RESPOSTA_THIRD, txtRespostaThird.getText());
    }
}
