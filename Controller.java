import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import java.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javafx.scene.Scene;
import javafx.scene.Node;


public class Controller
//Constructor, Alert, page switch, actions


{

	static String entered_use;
	static String entered_pass;
	static String currentuser;   //who is logged in, cleared on logout

private String adpass = "676767"; 
	private String aduse = "phenyo";


private Scene scn;

private LogScreen logview;  //one new per screen
private RegScreen regView;
private DashScreen dashView; // private OpenAccountScreen oAccView = new OpenAccountScreen();
private SettScreen settView;

private TransScreen transView = new TransScreen();
// private HistoryScreen hisView = new HistoryScreen();

//1.Constructor
Controller(LogScreen logview, Scene scn, TransScreen transView, DashScreen dashView, RegScreen regView, SettScreen settView)
{
this.scn = scn;
this.dashView = dashView;
this.logview = logview;
this.transView = transView;
this.regView = regView;
this.settView = settView;

	actions();
	// showAlert();

	//entered_pass and entered_use are now read when login is clicked (the boxes are empty here)
}


//2.ALert

private boolean showAlert(AlertType type, String title, String message) {  /* */
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    Optional<ButtonType> result = alert.showAndWait();
    return result.isPresent() && result.get() == ButtonType.OK;
}

//pick one option from a list (for open account, delete, transfer destination)
private Optional<String> pick(String title, String message, Collection<String> options){
    ChoiceDialog<String> d = new ChoiceDialog<>(options.iterator().next(), options);
    d.setTitle(title);
    d.setHeaderText(null);
    d.setContentText(message);
    return d.showAndWait();
}


//3.Screens
// 			public interface Screen 
// {

// Node bringTop();
// Node bringCentre();

// }
public void pageswitch(Screen s){

	scn.setRoot(s.getRoot());
 
}


//opens the deposit/withdraw/transfer screen, but only if the user has an account
private void openTrans(String name, String text){

	Set<String> accs = Database.get_db_balances().keySet();

	if (accs.isEmpty()){
		showAlert(AlertType.INFORMATION, "No account", "You don't have an account yet. Click Open Account first.");
		return;
	}
	if (name.equals("Transfer") && accs.size() < 2){
		showAlert(AlertType.INFORMATION, "Transfer", "You need at least 2 accounts to transfer. Open another one first.");
		return;
	}

	transView.transname = name;
	transView.pagelbl.setText(transView.transname);
	transView.translbl.setText(text);
	transView.loadAccounts(accs);
	transView.toBox.setVisible(name.equals("Transfer"));   //only transfer needs a 2nd account
	transView.toBox.setManaged(name.equals("Transfer"));
	transView.txf.clear();

	pageswitch(transView);
}




//them buttons 
public void actions(){


logview.link2.setOnAction(e -> pageswitch(regView));

regView.backlink.setOnAction(e -> pageswitch(logview));

regView.create_btn.setOnAction(e -> {

	if (regView.txf.getText().trim().isEmpty() || regView.pswrd.getText().isEmpty()
		|| regView.txf2.getText().trim().isEmpty() || regView.txf3.getText().trim().isEmpty()){
		showAlert(AlertType.ERROR, "Missing details", "Fill in at least username, password, name and surname.");
		return;
	}

	if (Database.register(regView.txf.getText().trim(), regView.pswrd.getText(), regView.txf2.getText().trim(),
		regView.txf3.getText().trim(), regView.txf4.getText().trim(), regView.txf5.getText().trim())){

		showAlert(AlertType.INFORMATION, "Account created", "You can now log in.");
		regView.txf.clear(); regView.pswrd.clear(); regView.txf2.clear();
		regView.txf3.clear(); regView.txf4.clear(); regView.txf5.clear();
		pageswitch(logview);
	} else {
		showAlert(AlertType.ERROR, "Registration failed", "That username is already taken.");
	}
});


dashView.unlog_btn.setOnAction(e -> {

	currentuser = null;       //clear everything
	entered_use = null;
	entered_pass = null;
	logview.txf.clear();
	logview.pswrd.clear();

	pageswitch(logview);
});

	//dashscreen
logview.login_btn.setOnAction(e -> {

		entered_pass = logview.pswrd.getText();
		entered_use = logview.txf.getText();

		//admin

		if (entered_pass.equals(adpass) && entered_use.equals(aduse)){

	currentuser = entered_use;
	dashView.loadDashboard();
	pageswitch(dashView);
	return;

} 
 		if (Database.get_db_password()){
 			currentuser = entered_use;
 			dashView.loadDashboard();
 			pageswitch(dashView)	;

 		} else {
 			showAlert(AlertType.ERROR, "Login failed", "Invalid username or password");
 		}

}


);


	//open account
dashView.oacc_btn.setOnAction(e -> {

	List<String> free = new ArrayList<>(List.of("Cheque", "Savings", "Investment"));
	free.removeAll(Database.get_db_balances().keySet());

	if (free.isEmpty()){
		showAlert(AlertType.INFORMATION, "Open Account", "You already have all 3 accounts.");
		return;
	}

	pick("Open Account", "Which account do you want to open?", free).ifPresent(type -> {
		Database.open_account(type);
		dashView.loadDashboard();
	});
});


	dashView.withdraw_btn.setOnAction(e -> {

		openTrans("Withdraw", "How much are you withdrawing?");

	});

	dashView.deposit_btn.setOnAction(e -> {

		openTrans("Deposit", "How much are you depositing?");

	});


	dashView.transfer_btn.setOnAction(e -> {

		openTrans("Transfer", "How much are you transfering?");

	});

transView.back.setOnAction(e -> {

		pageswitch(dashView);

	});


	//continue button on the transaction screen
transView.cont.setOnAction(e -> {

	double amt;
	try {
		amt = Double.parseDouble(transView.txf.getText().trim());
	} catch (NumberFormatException ex) {
		showAlert(AlertType.ERROR, "Invalid amount", "Enter a number, e.g. 250.50");
		return;
	}

	String acc = transView.acctBox.getValue();
	boolean ok;

	if (transView.transname.equals("Deposit")){
		ok = Database.deposit(acc, amt);
	} else if (transView.transname.equals("Withdraw")){
		ok = Database.withdraw(acc, amt);
	} else {
		ok = Database.transfer(acc, transView.toBox.getValue(), amt);
	}

	if (ok){
		showAlert(AlertType.INFORMATION, transView.transname, transView.transname + " successful.");
		dashView.loadDashboard();
		pageswitch(dashView);
	} else {
		showAlert(AlertType.ERROR, "Failed", "Check the amount, your balance, and that the accounts are different.");
	}
});


	//settings
dashView.link2.setOnAction(e -> pageswitch(settView));

settView.back.setOnAction(e -> pageswitch(dashView));

settView.delete_btn.setOnAction(e -> {

	Set<String> accs = Database.get_db_balances().keySet();

	if (accs.isEmpty()){
		showAlert(AlertType.INFORMATION, "Delete Account", "You don't have any accounts.");
		return;
	}

	Optional<String> chosen = pick("Delete Account", "Which account do you want to delete?", accs);
	if (!chosen.isPresent()) return;

	String type = chosen.get();
	double bal = Database.get_balance(type);
	String to = null;

	if (bal > 0){     //money left, ask where it should go
		List<String> others = new ArrayList<>(accs);
		others.remove(type);

		if (others.isEmpty()){
			showAlert(AlertType.ERROR, "Can't delete", "This is your only account and it still has P" + String.format("%.2f", bal) + ". Withdraw it first.");
			return;
		}

		Optional<String> dest = pick("Transfer balance", "Your " + type + " account has P" + String.format("%.2f", bal) + ". Where should it go?", others);
		if (!dest.isPresent()) return;
		to = dest.get();
	}

	if (showAlert(AlertType.CONFIRMATION, "Confirm", "Delete your " + type + " account?")){
		Database.delete_account(type, to);
		dashView.loadDashboard();
	}
});


}
}