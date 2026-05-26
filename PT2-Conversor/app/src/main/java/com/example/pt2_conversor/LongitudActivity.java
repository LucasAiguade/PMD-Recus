package com.example.pt2_conversor;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Hereta de AppCompatActivity, cosa que li dona compatibilitat amb versions antigues d’Android
public class LongitudActivity extends AppCompatActivity {

    private EditText editTextValor1;
    private TextView textViewValor2;
    private Button btnCalcular;
    private RadioGroup rdGroup1;
    private RadioGroup rdGroup2;
    private RadioButton rdButton1;
    private RadioButton rdButton2;

    @Override
    // Aquí s’inicialitza la interfície i la lògica de la pantalla
    protected void onCreate(Bundle savedInstanceState) {

        //Crida el mètode de la classe pare perquè Android faci la inicialització bàsica.
        super.onCreate(savedInstanceState);

        /*Activa el mode “Edge-to-Edge” per fer que el contingut ocupi tota la pantalla
          i s’adapti correctament als dispositius amb notch o barres del sistema  */
        EdgeToEdge.enable(this);

        //Associa aquesta Activity amb el seu disseny XML
        setContentView(R.layout.activity_longitud);

        // Inicialitzem les vistes
        editTextValor1 = findViewById(R.id.textView_valor);
        textViewValor2 = findViewById(R.id.textView_valor3);
        btnCalcular = findViewById(R.id.button_Calcular4);
        rdGroup1 = findViewById(R.id.rdGroup1);
        rdGroup2 = findViewById(R.id.rdGroup2);

        /*Busca al layout l’element amb id "longitud" (normalment el contenidor principal)
          i li afegeix un “listener” per ajustar els marges segons l’espai ocupat */
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.longitud), (v, insets) -> {

            //Obté les mides (en píxels) de les barres del sistema
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            //Aplica espai que ocupen les barres com a “padding” al contenidor principal
            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
            );

            return insets;
        });

        // Desactivem el botó al principi
        btnCalcular.setEnabled(false);

        // Listener comú per als dos grups de RadioButtons
        RadioGroup.OnCheckedChangeListener listenerComun = (group, checkedId) -> {

            if (group.getId() == R.id.rdGroup1) {
                rdButton1 = findViewById(checkedId);

            } else if (group.getId() == R.id.rdGroup2) {
                rdButton2 = findViewById(checkedId);
            }

            actualitzarEstatBoto();
        };

        rdGroup1.setOnCheckedChangeListener(listenerComun);
        rdGroup2.setOnCheckedChangeListener(listenerComun);

        // Acció del botó calcular
        btnCalcular.setOnClickListener(v -> {

            // Comprovació de seguretat per evitar NullPointerException
            if (rdButton1 == null || rdButton2 == null) {

                textViewValor2.setText("Selecciona les unitats!");
                return;
            }

            try {

                String unitatOrigen = rdButton1.getText().toString();
                String unitatDesti = rdButton2.getText().toString();

                double valor = Double.parseDouble(editTextValor1.getText().toString());

                double resultat = 0;

                if (unitatOrigen.equals(unitatDesti)) {

                    // Millora: formata com a double per consistència
                    textViewValor2.setText(String.format("%.4f", valor));
                    return;
                }

                // Conversió segons la unitat d’origen
                switch (unitatOrigen) {

                    case "Km":

                        switch (unitatDesti) {

                            case "Milla":
                                resultat = valor * 0.6213712;
                                break;

                            case "Iarda":
                                resultat = valor * 1093.613;
                                break;

                            case "Polzada":
                                resultat = valor * 39370.08;
                                break;
                        }

                        break;

                    case "Milla":

                        switch (unitatDesti) {

                            case "Km":
                                resultat = valor * 1.609344;
                                break;

                            case "Iarda":
                                resultat = valor * 1760;
                                break;

                            case "Polzada":
                                resultat = valor * 63360;
                                break;
                        }

                        break;

                    case "Iarda":

                        switch (unitatDesti) {

                            case "Km":
                                resultat = valor * 0.0009144;
                                break;

                            case "Milla":
                                resultat = valor * 0.0005681818;
                                break;

                            case "Polzada":
                                resultat = valor * 36;
                                break;
                        }

                        break;

                    case "Polzada":

                        switch (unitatDesti) {

                            case "Km":
                                resultat = valor * 0.0000254;
                                break;

                            case "Milla":
                                resultat = valor * 0.00001578283;
                                break;

                            case "Iarda":
                                resultat = valor * 0.02777778;
                                break;
                        }

                        break;

                    default:

                        textViewValor2.setText("Unitat d'origen no reconeguda");
                        return;
                }

                textViewValor2.setText(String.format("%.4f", resultat));

            } catch (NumberFormatException e) {

                textViewValor2.setText("Introdueix un número vàlid!");
            }
        });
    }

    private void actualitzarEstatBoto() {

        boolean grup1Sel = rdGroup1.getCheckedRadioButtonId() != -1;
        boolean grup2Sel = rdGroup2.getCheckedRadioButtonId() != -1;

        btnCalcular.setEnabled(grup1Sel && grup2Sel);
    }
}