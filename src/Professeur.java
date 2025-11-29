public final class Professeur extends Personne{
    private Integer salaire;
    public Professeur(String nom, String prenom, Integer salaire) {
        super(nom, prenom);
        this.salaire = salaire;
    }

    public Integer getSalaire() {
        return salaire;
    }

    public void setSalaire(Integer salaire) {
        this.salaire = salaire;
    }
}
