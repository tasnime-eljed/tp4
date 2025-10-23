package exercice2;

public class Parrain extends Personne{
    protected int idParrain;
    protected static int compteur=0;
    protected int nombreEnfantsParraines;
    protected final int MAX=100;
    protected Enfant mesEnfant[];
    
    public Parrain(String nom,String prenom,int age) {
  	  super(nom,prenom,age);
  	mesEnfant=new Enfant[MAX];
  	  this.compteur++;
  	  this.idParrain=compteur;
    }
    public void ajouterEnfant(Enfant enfant) {
    	this.mesEnfant[this.nombreEnfantsParraines]=enfant;
    	this.nombreEnfantsParraines++;
    }
    
    public String afficherInfos() {
    	String msg="";
    	for(int i=0;i<this.nombreEnfantsParraines;i++) {
  	       msg=msg+this.mesEnfant[i].afficherInfos()+
  	    		   "le id parrain est : "+this.idParrain+
  	    		   "le nb d'enfant parrainés :"+
  	    		   this.nombreEnfantsParraines;
    	}
    	  return msg ;
}
    public int getnbenfant() {
    	return this.nombreEnfantsParraines;
    }
    }

