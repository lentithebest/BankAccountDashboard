package bankingAppProject.main;



import javax.swing.SwingUtilities;
import bankingAppProject.view.BankAccountGUI;

public class BankingApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankAccountGUI());
    }
}