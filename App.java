import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.MenuBar;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.text.Text;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.SelectionModel;

public class App extends Application {
    private ListView<String> listView;
    private TextArea textArea;
    private Text text;
    private ObservableList<String> trainChoices = 
        FXCollections.observableArrayList();
            
    public static void main(String[] args) throws Exception {
       launch(args);
    }

    @Override
    public void start(Stage aStage) throws Exception {
        VBox root = new VBox();
        Scene aScene = new Scene(root, 600, 300);
        buildContentArea(root);
        aStage.setScene(aScene);
        aStage.setTitle("Hello GUI");
        aStage.show();
    }

    public void buildContentArea(VBox root){
        buildMenuBar(root);
        buildExplorerView(root);
    }

    public void buildButtonBar(VBox root){
        HBox row = new HBox();
        Button aButton = new Button("Add Item");
        aButton.setOnAction((mouseEvent)->addItemToList());
        row.getChildren().add(aButton);
        Button removeButton = new Button("Remove Item");
        removeButton.setOnAction((mouseEvent)->removeItem());
        row.getChildren().add(removeButton);
        root.getChildren().add(row);
    }

    private void removeItem(){
        SelectionModel<String> selectionModel = listView.getSelectionModel();
        int selectedIndex = selectionModel.getSelectedIndex();
        if(selectedIndex == -1){
            return;
        }
        trainChoices.remove(selectedIndex);
    }

    private void addItemToList(){
        String aString = textArea.getText();
        trainChoices.add(aString);
        SelectionModel<String> selectionModel = listView.getSelectionModel();
        selectionModel.selectLast();
    }

    private void transferSelectedStringToEditor(){
        SelectionModel<String> selectionModel = listView.getSelectionModel();
        String aString = selectionModel.getSelectedItem();
        if(aString == null){
            aString = "";
        }
        textArea.setText(aString);
        text.setText(aString);
    }

    private void informUser(String headerText, String message){
        Alert msgBox = new Alert(AlertType.INFORMATION);
        msgBox.setHeaderText(headerText);
        msgBox.setContentText(message);
        msgBox.showAndWait();
    }

    public void buildExplorerView(VBox root){
        HBox row = new HBox();
        buildListView(row);
        buildTextArea(row);
        root.getChildren().add(row);
    }

    public void buildListView(HBox parent){
        listView = new ListView<String>(trainChoices);
        SelectionModel<String> selectionModel = listView.getSelectionModel();
        selectionModel
            .selectedItemProperty()
            .addListener((model,oldValue,newValue)->transferSelectedStringToEditor());
        parent.getChildren().add(listView);
    }

    public void buildTextArea(HBox parent){
        VBox column = new VBox();
        textArea = new TextArea();
        text = new Text();
        String msg = "It was the best of times, it was the worst of times...";
        textArea.setText(msg);
        text.setText(msg);
        column.getChildren().add(textArea);
        column.getChildren().add(text);
        parent.getChildren().add(column);
    }

    public void buildMenuBar(VBox root){
        MenuBar menuBar = new MenuBar();
        buildFileMenu(menuBar);
        buildEditMenu(menuBar);
        root.getChildren().add(menuBar);
    }

    public void buildFileMenu(MenuBar menuBar){
        Menu fileMenu = new Menu("File");
        MenuItem trainsItem = new MenuItem("Trains");
        trainsItem.setOnAction((event)->informUser("Menu Pick", "n-gauge or HO?"));
        fileMenu.getItems().add(trainsItem);
        menuBar.getMenus().add(fileMenu);
    }

    public void buildEditMenu(MenuBar menuBar){
        Menu editMenu = new Menu("Edit");
        MenuItem addItem = new MenuItem("Add Item");
        addItem.setOnAction((event)->addItemToList());
        MenuItem removeItem = new MenuItem("Remove Item");
        removeItem.setOnAction((event)->removeItem());
        editMenu.getItems().add(addItem);
        editMenu.getItems().add(removeItem);
        menuBar.getMenus().add(editMenu);
    }        
}