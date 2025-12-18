package view;

import java.io.InputStream; // <--- IMPORTANTE: Añade este import
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.Product;

public class ItemController {

    @FXML private ImageView imgProduct;
    @FXML private Label lblName;
    @FXML private Label lblPrice;
    @FXML private Spinner<Integer> spinnerAmount;

    private Product product;

    public void setData(Product product) {
        this.product = product;
        
        // 1. Poner textos
        this.lblName.setText(product.getName());
        this.lblPrice.setText("€" + product.getPrice());

        // 2. Configurar Spinner
        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1);
        spinnerAmount.setValueFactory(valueFactory);

        // 3. CARGAR IMAGEN (Corregido)
        try {
            String rutaImagen = product.getImagePath(); 
            
            if (rutaImagen != null && !rutaImagen.isEmpty()) {
                // CAMBIO: Usamos 'InputStream' explícitamente en vez de 'var'
                InputStream stream = getClass().getResourceAsStream(rutaImagen);
                
                if (stream != null) {
                    Image image = new Image(stream);
                    this.imgProduct.setImage(image);
                } else {
                    // ESTO ES VITAL: Si sale este mensaje en rojo en tu consola,
                    // es que la ruta está mal o la carpeta no se ha refrescado.
                    System.err.println("❌ IMAGEN NO ENCONTRADA: " + rutaImagen);
                }
            }
        } catch (Exception e) {
            System.err.println("Error cargando imagen: " + e.getMessage());
        }
    }
}