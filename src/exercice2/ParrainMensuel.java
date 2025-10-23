package exercice2;

public class ParrainMensuel extends Parrain {
	private double virementMensuel;
	
	public ParrainMensuel(String nom,String prenom,int age ,double virementMensuel) {
		super(nom,prenom,age);
		this.virementMensuel=virementMensuel;
	}
	public double calculerVirementTotal() {
		return getnbenfant()*this.virementMensuel;
	}
	 public String afficherInfos() {
		 return (super.afficherInfos()+"et le virementMensuel : "+this.virementMensuel);
	 }
	 public double getvirementMensuel() {
		 return this.virementMensuel;
	 }
}

