package com.yazidsistems.app.downloadsimulator;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class MainController {

    @FXML private ProgressBar barraProgreso;
    @FXML private Label lblEstado;
    @FXML private Label lblPorcentaje;
    @FXML private Button btnIniciar;
    @FXML private Button btnCancelar;

    // Referencia global para poder cancelarla desde otro método
    private Task<Void> tareaDescarga;
    @FXML
    private void iniciarDescarga() {
        btnIniciar.setDisable(true);
        btnCancelar.setDisable(false); // Activa el botón cancelar

        tareaDescarga = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                for (int i = 0; i <= 100; i++) {
                    // Verifica constantemente si el usuario presionó cancelar
                    if (isCancelled()) {
                        break;
                    }

                    updateProgress(i, 100);
                    updateMessage(String.format("Descargado: %d MB / 50 MB", (i * 50) / 100));

                    Thread.sleep(100);
                }
                return null;
            }

            @Override
            protected void succeeded() {
                super.succeeded();
                lblEstado.setText("¡Descarga completada con éxito!");
                restaurarBotones();
            }

            @Override
            protected void cancelled() {
                super.cancelled();
                // Desvincula las propiedades para escribir texto personalizado manualmente
                lblEstado.textProperty().unbind();
                barraProgreso.progressProperty().unbind();

                lblEstado.setText("Descarga cancelada por el usuario.");
                lblPorcentaje.setText("0%");
                barraProgreso.setProgress(0.0);
                restaurarBotones();
            }
        };

        // Enlaces (Bindings)
        barraProgreso.progressProperty().bind(tareaDescarga.progressProperty());
        lblEstado.textProperty().bind(tareaDescarga.messageProperty());

        tareaDescarga.progressProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.doubleValue() >= 0) {
                lblPorcentaje.setText(String.format("%.0f%%", newVal.doubleValue() * 100));
            }
        });

        Thread hilo = new Thread(tareaDescarga);
        hilo.setDaemon(true);
        hilo.start();
    }

    @FXML
    private void cancelarDescarga() {
        if (tareaDescarga != null && tareaDescarga.isRunning()) {
            tareaDescarga.cancel(); // Detiene el hilo de forma segura
        }
    }

    private void restaurarBotones() {
        btnIniciar.setDisable(false);
        btnCancelar.setDisable(true);
    }
}
