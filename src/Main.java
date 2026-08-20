//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /**
         * Créer une instance de la classe compte
         * <p>
         *     les attributs de la nouvelle instance sont initialisés par défaut
         *     et la méthode toString() permet de présenter un compte (le nom du titulaire et le rendu du compte)
         * </p>
         */
        Compte compte1 = new Compte("Franklin", 1500000);
        System.out.println(compte1.toString());
    }
}