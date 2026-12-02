//view
import javafx.scene.Parent;
import javafx.scene.layout.VBox;
import javafx.scene.layout.BorderPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class SettScreen implements Screen
{

@Override
public Parent getRoot(){ return root;}

BorderPane root = new BorderPane();

SettScreen()
{
	BorderPane.setAlignment(pagelbl, Pos.CENTER);
	BorderPane.setAlignment(back, Pos.CENTER);
	BorderPane.setMargin(pagelbl, new Insets(0, 0, 50, 0));
	settings.setAlignment(Pos.CENTER);
	root.setPadding(new Insets(30));
	root.setTop(pagelbl);
	root.setCenter(settings);
	root.setBottom(back);
	pagelbl.setId("pagelbl");
}

Label pagelbl = new Label("Settings");
Button delete_btn = new Button("Delete an Account");
Button back = new Button("Return to Dashboard");
private VBox settings = new VBox(20, delete_btn);


}