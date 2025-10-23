package exercice2;

public class Enfant extends Personne {
  private int idEnfant;
  private String classe;
  private static int compteur=0;
  
  public Enfant(String nom,String prenom,int age) {
	  super(nom,prenom,age);
	  this.compteur++;
	  this.idEnfant=compteur;
  }
  public Enfant(String nom,String prenom,int age,String classe) {
	  super(nom,prenom,age);
	  this.classe=classe;
	  this.compteur++;
	  this.idEnfant=compteur;
  }
  public String afficherInfos() {
	  return ( super.afficherInfos() + "et la classe :" +this.classe);
	  
  }
  public String getClasse() {
	  return this.classe;
  }
}
