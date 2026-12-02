//view
import javafx.scene.Parent;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.Node;
import java.util.Set;



public class TransScreen implements Screen
{

@Override
public Parent getRoot(){ return root;}


String transname = "u didnt come here from dashboard";

 BorderPane root = new BorderPane();
TransScreen()
{

	BorderPane.setAlignment(pagelbl, Pos.CENTER);
	BorderPane.setAlignment(back, Pos.CENTER);
	BorderPane.setAlignment(transaction, Pos.CENTER);
	transaction.setAlignment(Pos.CENTER);
	BorderPane.setMargin(pagelbl, new Insets(0, 0, 50, 0));
	root.setPadding(new Insets(30));
  root.setTop(pagelbl);
  root.setCenter(transaction);
  root.setBottom(back);
  	txf.setPromptText("Enter amount: ");
  	pagelbl.setId("pagelbl");


}

//fills the account boxes with the user's accounts
void loadAccounts(Set<String> accs){

	acctBox.getItems().setAll(accs);
	toBox.getItems().setAll(accs);
	acctBox.getSelectionModel().selectFirst();
	toBox.getSelectionModel().select(accs.size() > 1 ? 1 : 0);   //transfer goes to a different account by default
}

 Label pagelbl =  new Label(transname);
 Label translbl = new Label("How much are you-(Currently testing)");  //concatinate name of transaction transname
 ComboBox<String> acctBox = new ComboBox<>();   //which account (from account for transfer)
 ComboBox<String> toBox = new ComboBox<>();     //transfer only: to account
 TextField txf = new TextField();
 Button cont = new Button("continue");
 Button back = new Button("Return to Dashboard");
private HBox transaction = new HBox(10, translbl, acctBox, toBox, txf, cont);




}