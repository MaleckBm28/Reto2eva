package view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import dao.DBImplementation;
import model.GameType;
import model.Product;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class MarketWindowController implements Initializable {

    @FXML
    private GridPane grid;

    @FXML
    private ComboBox<GameType> comboGameType;

    private List<Product> allProducts = new ArrayList<>();
    
    private DBImplementation db = new DBImplementation(); 

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("controlador");

        try {
            comboGameType.getItems().addAll(GameType.values());
        } catch (Exception e) {
            System.err.println("Error cargando ComboBox: " + e.getMessage());
        }
        
        cargarDatosBBDD();
    }

    private void cargarDatosBBDD() {
        try {
            // Llamamos al método de DBImplementation
            // ¡Asegúrate de que este método existe y devuelve la lista!
            allProducts = db.getAllProducts(); 
            
            if (allProducts.isEmpty()) {
                System.out.println("La base de datos devolvió 0 productos.");
            } else {
                System.out.println("Productos cargados: " + allProducts.size());
            }

            // Pintamos el Grid con todos los productos
            populateGrid(allProducts);

        } catch (Exception e) {
            System.err.println("Error al conectar a BD: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @FXML
    private void reloadMarket() {
        System.out.println("Filtrando productos...");
        GameType selectedType = comboGameType.getValue();
        
        if (selectedType == null) {
            populateGrid(allProducts); 
        } else {
            List<Product> filteredList = new ArrayList<>();
            for (Product p : allProducts) {
                if (p.getGameType() == selectedType) {
                    filteredList.add(p);
                }
            }
            populateGrid(filteredList);
        }
    }

    private void populateGrid(List<Product> productsToShow) {
       
        grid.getChildren().clear(); 
        
        int column = 0;
        int row = 1;

        try {
            for (Product p : productsToShow) {
               
                FXMLLoader fxmlLoader = new FXMLLoader();
               
                fxmlLoader.setLocation(getClass().getResource("/view/Item.fxml"));
                
                AnchorPane anchorPane = fxmlLoader.load();

                ItemController itemController = fxmlLoader.getController();
                itemController.setData(p);

               
                if (column == 4) { 
                    column = 0;
                    row++;
                }

                grid.add(anchorPane, column++, row); 
                
              
                GridPane.setMargin(anchorPane, new Insets(10));
            }
        } catch (IOException e) {
            System.err.println("Error cargando Item.fxml. ¿Existe el archivo en /view/Item.fxml?");
            e.printStackTrace();
        }
    }
}