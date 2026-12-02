//view
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import javafx.scene.Node;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import java.util.Map;

public class DashScreen implements Screen
{


@Override
public Parent getRoot(){return root;}
		BorderPane root = new BorderPane();

			public DashScreen(){
	BorderPane.setAlignment(pagelbl, Pos.CENTER);
					BorderPane.setMargin(pagelbl, new Insets(0, 0, 50, 0));
					// BorderPane.setAlignment(nav, Pos.WEST);
					BorderPane.setMargin(nav, new Insets(-30, 0, 0, -30));
					BorderPane.setMargin(dashboard, new Insets(0, 0, 0, 20));

				pagelbl.setId("pagelbl");
					root.setPadding(new Insets(30));
					// root.setTop(pagelbl);
					root.setLeft(nav);
					root.setCenter(dashboard);
					root.setBottom(dashlinks);
					nav.setId("nav");
					cardRow.setId("cardRow");          //setId to target it specifically mo css
					pagelbl.setId("pagelbl");
					welcomelbl.setId("welcome");
					dashlinks.setId("footer");
							}


			//fills the welcome name and the account cards (called after login and after every change)
			public void loadDashboard(){

				String name = Database.get_db_name();
				welcomelbl.setText("Welcome, " + (name == null ? Controller.currentuser : name) + "!");   //name comes from currentuser

				cardRow.getChildren().clear();

				Map<String, Double> accs = Database.get_db_balances();

				if (accs.isEmpty()){
					cardRow.getChildren().add(new Label("No accounts yet. Click Open Account."));
				}

				for (Map.Entry<String, Double> acc : accs.entrySet()){     //loop
					Label type = new Label(acc.getKey());
					Label bal = new Label(String.format("P%.2f", acc.getValue()));
					VBox card = new VBox(10, type, bal);
					card.getStyleClass().add("card");   //style it in css with .card
					cardRow.getChildren().add(card);
				}
			}


			//header/navbar
			Button unlog_btn = new Button("Logout");
		Button oacc_btn = new Button("Open Account");
		Button deposit_btn = new Button("Deposit");
		Button withdraw_btn = new Button("Withdraw");
Button transfer_btn = new Button("Transfer");
private		Label pagelbl = new Label("Dashboard");
	private 	VBox nav = new VBox(oacc_btn, deposit_btn, withdraw_btn, transfer_btn, unlog_btn);
	
	


				//content
	private Label welcomelbl = new Label("Welcome, Tester!");   //name comes from Controller.currentuser (see loadDashboard)



		private HBox cardRow = new HBox(20); //empty  //loop

		private VBox dashboard = new VBox(20, pagelbl, welcomelbl, cardRow);


			//footer
	private		Hyperlink link1 = new Hyperlink("History");
			Hyperlink link2 = new Hyperlink("Settings");
	private		HBox dashlinks = new HBox(50, link1, link2);




				}