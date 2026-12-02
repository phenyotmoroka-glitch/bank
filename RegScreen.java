//view
import javafx.scene.Parent;
import org.mindrot.jbcrypt.BCrypt;//larp
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
		import javafx.scene.control.Separator;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import javafx.geometry.Pos;



public class RegScreen implements Screen
{

@Override
public Parent getRoot(){return root;}
			BorderPane root = new BorderPane();

			public RegScreen(){

					//Borderpane

					root.setPadding(new Insets(30));
					root.setTop(pagelbl);
					root.setCenter(create);
						BorderPane.setAlignment(pagelbl, Pos.CENTER);
					BorderPane.setMargin(pagelbl, new Insets(0, 0, 50, 0));

						// others
					pswrd.setId("password");          
					  pagelbl.setId("pagelbl");                                                    
					  	pswrd.setPromptText("Password");
					txf.setPromptText("Username");
					txf2.setPromptText("Name");
					txf3.setPromptText("Surname");
					txf4.setPromptText("Omang or Passport ID");
					txf5.setPromptText("Email");
			}


			// Registration view
			Button create_btn = new Button("Create");
			Hyperlink backlink = new Hyperlink("Back to Login");

	private		Label pagelbl = new Label("Customer Registration");


			PasswordField pswrd = new PasswordField();
			TextField txf = new TextField();
			TextField txf2 = new TextField();
			TextField txf3 = new TextField();
			TextField txf4 = new TextField();
			TextField txf5 = new TextField();
	private		VBox create = new VBox(20, txf2, txf3, txf4, txf5, txf, pswrd, create_btn, backlink);   //THERE SHOULD BE A LOOP,checks of these ae true

				




			//Dashboard
}