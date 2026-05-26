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

public class TemperaturaActivity extends AppCompatActivity {
    private EditText editTextValor1;
    private TextView textViewValor2;
    private Button btnCalcular;
    private RadioGroup rdGroup1;
    private RadioGroup rdGroup2;
    private RadioButton rdButton1;
    private RadioButton rdButton2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_temperatura);

        //Inicializamos las vistas
        editTextValor1 = findViewById(R.id.textView_valor1);
        textViewValor2 = findViewById(R.id.textView_valor2);
        btnCalcular = findViewById(R.id.button_Calcular);
        rdGroup1 = findViewById(R.id.rdGroup1);
        rdGroup2 = findViewById(R.id.rdGroup2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.temperatura), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Deshabilitamos el botón al iniciar
        btnCalcular.setEnabled(false);

        //Creamos un listener común para ambos grupos
        RadioGroup.OnCheckedChangeListener listenerComun = new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {

                // Si hay un RadioButton seleccionado en el grupo actual
                if (group.getId() == R.id.rdGroup1) {
                    rdButton1 = findViewById(checkedId);
                } else if (group.getId() == R.id.rdGroup2) {
                    rdButton2 = findViewById(checkedId);
                }

                //Llamamos a un método que actualiza si el botón debe habilitarse
                actualizarEstadoBoton();
            }
        };

        //Asignamos el mismo listener a ambos grupos
        rdGroup1.setOnCheckedChangeListener(listenerComun);
        rdGroup2.setOnCheckedChangeListener(listenerComun);

        //Acción del botón Calcular
        btnCalcular.setOnClickListener(v -> {
            try {
                String unidadOrigen = rdButton1.getText().toString();
                String unitatDestino = rdButton2.getText().toString();
                double valor = Double.parseDouble(editTextValor1.getText().toString());
                double resultado = 0;

                // Si ambas unidades son iguales, devolvemos el mismo valor
                if (unidadOrigen.equals(unitatDestino)) {
                    textViewValor2.setText(editTextValor1.getText());
                    return;
                }

                // Switch principal según la unidad de origen
                switch (unidadOrigen) {
                    case "Kelvin":
                        switch (unitatDestino) {
                            case "Celsius":
                                resultado = valor - 273.15;
                                break;
                            case "Fahrenheit":
                                resultado = (valor - 273.15) * 9 / 5 + 32;
                                break;
                            default: // Rankine
                                resultado = valor * 1.8;
                                break;
                        }
                        break;

                    case "Celsius":
                        switch (unitatDestino) {
                            case "Kelvin":
                                resultado = valor + 273.15;
                                break;
                            case "Fahrenheit":
                                resultado = valor * 9 / 5 + 32;
                                break;
                            default: // Rankine
                                resultado = (valor + 273.15) * 1.8;
                                break;
                        }
                        break;

                    case "Fahrenheit":
                        switch (unitatDestino) {
                            case "Celsius":
                                resultado = (valor - 32) * 5 / 9;
                                break;
                            case "Kelvin":
                                resultado = (valor - 32) * 5 / 9 + 273.15;
                                break;
                            default: // Rankine
                                resultado = valor + 459.67;
                                break;
                        }
                        break;

                    case "Rankine":
                        switch (unitatDestino) {
                            case "Kelvin":
                                resultado = valor / 1.8;
                                break;
                            case "Celsius":
                                resultado = (valor - 491.67) * 5 / 9;
                                break;
                            default: // Fahrenheit
                                resultado = valor - 459.67;
                                break;
                        }
                        break;

                    default:
                        textViewValor2.setText("Unidad desconocida");
                        return;
                }

                // Mostramos el resultado con 2 decimales
                textViewValor2.setText(String.format("%.2f", resultado));

            } catch (NumberFormatException e) {
                textViewValor2.setText("Error");
            }
        });
    }

    private void actualizarEstadoBoton() {
        boolean grupo1Seleccionado = rdGroup1.getCheckedRadioButtonId() != -1;
        boolean grupo2Seleccionado = rdGroup2.getCheckedRadioButtonId() != -1;

        //Habilitamos solo si los dos grupos tienen selección
        btnCalcular.setEnabled(grupo1Seleccionado && grupo2Seleccionado);
    }
}
