package exercice2;

public class Personne {
    protected String nom;
    protected String prenom;
    protected int age;
    public Personne(String nom,String prenom,int age) {
    	this.nom=nom;
    	this.prenom=prenom;
    	this.age=age;
    }
    public String afficherInfos() {
    	return ("le nom : "+this.nom+"le prenom : "+ this.prenom +"et l'age : "+this.age);
    }
    public void setage(int age) {
    	if(age>0) {
    	this.age=age;
    }}
    
}
