/**
 * la classe {@code Compte} permet de representer un compte bancaire simple.
 * <p>Un Compte est caractérisé par <br>
 *     <ul>
 *         <li>Un titulaire (nom du propriétaire)</li>
 *         <li>Un solde (montant disponible dans le compte)</li>
 *     </ul>
 * </p>
 * <p>Cette classe permet d'effectuer des opérations de depot, retrait, transfert dans un compte
 * </p>
 * @Author
 * @version 1.0
 */

public class Compte {
    /** nom du titulaire du compte */
    private String titulaire;

    /** Solde courant du compte du compte en FCFA */
    private double solde;

    /**
     * Constructeur de la classe {@code Compte}.
     * <p>
     *     Cree un nouveau compte bancaire avec un constructeur et un solde initialise
     * </p>
     * @param titulaire : proprietaire du compte
     * @param solde : montant initiale lors de la creation du compte
     * @throws IllegalArgumentException si le titulaire est null ou vide
     *                                  ou si le solde est negatif
     */
    public Compte(String titulaire, double solde) {
        if (titulaire == null || titulaire.trim().isEmpty()){
            throw new IllegalArgumentException(
                    "Le titulaire ne peut pas etre vide"
            );
        }
        if (solde <= 0){
            throw new IllegalArgumentException(
                    "Le solde initial ne peut pas etre negatif"
            );
        }
        this.titulaire = titulaire;
        this.solde = solde;
    }

    /**
     * Retourne le nom du titulaire du compte
     *
     * @return le nom du titulaire
     */
    public String getTitulaire() {
        return titulaire;
    }

    /**
     * Modifie le proprietaire du compte
     *
     * @param titulaire : Nouveau nom du titulaire du compte
     */
    public  void  setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    /**
     * Retourne le solde actuel du compte
     *
     * @return Solde actuel
     */
    public double getSolde() {
        return solde;
    }

    /**
     * Modifie la valeur du solde courant
     *
     * @param solde : Nouveau solde du compte
     */
    public void setSolde(double solde) {
        this.solde = solde;
    }

    /**
     * Effectuer un depot sur notre compte
     *
     * <p>
     *     le montant déposé est ajouté au solde du compte
     * </p>
     *
     * @param montant le montant à déposer (doit etre > 0)
     */
    public void deposer(double montant) {
        solde += montant;
    }

    /**
     * Effectuer un retrait sur notre compte
     *
     * <p>
     *     le montant retiré est soustrait au solde du compte
     * </p>
     * @param montant le montant retiré doit etre inférieur ou égale au solde
     */
    public void retrait(double montant) {
        if (montant > solde){
            throw new IllegalArgumentException(
                    "Le montant de retrait doit etre inférieur qu solde actuel"
            );
        }
        solde -= montant;
    }

    /**
     * Afficher le nom du titulaire et son solde actuel
     *
     * @return nom du titulaire et le rendu du compte
     */
    @Override
    public String toString() {
        return "Compte{" +
                "titulaire='" + titulaire + '\'' +
                ", solde=" + solde +
                '}';
    }
}
