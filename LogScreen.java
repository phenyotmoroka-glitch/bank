//view
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.Parent;



public class LogScreen implements Screen
{
@Override
public Parent getRoot(){return root;}
			 BorderPane root = new BorderPane();

			public LogScreen(){
					//borderpane 
						BorderPane.setAlignment(pagelbl, Pos.CENTER);

					BorderPane.setMargin(pagelbl, new Insets(0, 0, 50, 0));

					root.setPadding(new Insets(30));
					root.setTop(pagelbl);
					root.setCenter(login);

					//others
					pagelbl.setId("pagelbl");
					pswrd.setId("password");          //setId to target it specifically mo css
					pswrd.setPromptText("Password");
					txf.setPromptText("Username");
			}


			// Login view
			 Button login_btn = new Button("Login");

			private Label pagelbl = new Label("Customer Login");

			// public Hyperlink link1 = new Hyperlink("Forgot Password");
			public Hyperlink link2 = new Hyperlink("Create Account");
			public HBox loginlinks = new HBox(50, link2);


			 PasswordField pswrd = new PasswordField();
			 TextField txf = new TextField();
			private VBox login = new VBox(20, txf, pswrd, login_btn, loginlinks);

				




			//Dashboard



}
