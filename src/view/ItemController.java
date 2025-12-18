package view;

import java.io.InputStream;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.Product;

public class ItemController {

    @FXML
    private ImageView imgProduct;
    @FXML
    private Label lblName;
    @FXML
    private Label lblPrice;
    @FXML
    private Spinner<Integer> spinnerAmount;
    @FXML
    private Button btnAdd; // <--- Nuevo ID del botón

    private Product product;

    public void setData(Product product) {
        this.product = product;

        // 1. Datos básicos
        lblName.setText(product.getName());
        lblPrice.setText("€" + String.format("%.2f", product.getPrice()));

        // 2. LÓGICA DE STOCK (Limitar Spinner)
        int stockActual = product.getStock();

        if (stockActual > 0) {
            // Configura el Spinner: Mínimo 1, Máximo = Stock, Valor inicial 1
            SpinnerValueFactory<Integer> valueFactory
                    = new SpinnerValueFactory.IntegerSpinnerValueFactory(1, stockActual, 1);
            spinnerAmount.setValueFactory(valueFactory);

            // Habilitar botón
            btnAdd.setDisable(false);
            btnAdd.setText("Add to Cart");
        } else {
            // Si no hay stock (0)
            btnAdd.setDisable(true);
            btnAdd.setText("Sin Stock");
            spinnerAmount.setDisable(true); // Opcional: bloquear el spinner también
        }

        // 3. Cargar Imagen
        try {
            String path = product.getImagePath();
            if (path != null && !path.isEmpty()) {
                InputStream stream = getClass().getResourceAsStream(path);
                if (stream != null) {
                    imgProduct.setImage(new Image(stream));
                }
            }
        } catch (Exception e) {
            System.err.println("Error imagen: " + e.getMessage());
        }
    }
}
