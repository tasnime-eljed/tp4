package exercice2;

public class ProgrammeParrainage {

	public static void main(String[] args) {
		 Parrain[] parrains = new Parrain[10];
		 parrains[0] = new Parrain("ali", "ben ali", 40);
		 parrains[1] = new Parrain("salah","ben salah", 35);
		 parrains[2] = new ParrainMensuel("tounes","ben tounes", 45, 100.0);

		  Enfant[] enfants = new Enfant[1025];
		  enfants[0] = new Enfant("farah","ben farah",10,"quatrieme annee");
		  enfants[1] = new Enfant("amel","ben amel",12,"sixieme annee");
	      enfants[2] = new Enfant("fady","ben fady",11,"sixieme annee");
		  enfants[3] = new Enfant("sarra","ben sarra",9,"troisieme annee");
		  
		  parrains[0].ajouterEnfant(enfants[0]);
		  parrains[2].ajouterEnfant(enfants[1]);
		  parrains[2].ajouterEnfant(enfants[2]);
		  
		  parrains[0].getnbenfant();
		  parrains[1].getnbenfant();
		  parrains[2].getnbenfant();
		  
		  
		   int totaleenfantsparraines=0;
		  for(int i=0;i<parrains.length;i++) {
			  if (parrains[i]!= null) {
			  totaleenfantsparraines+= parrains[i].getnbenfant();
		  }}
		  
		  System.out.println( "nombre totale d'enfant parraines "+totaleenfantsparraines);
		  
		  
		  for(int i=0;i<enfants.length && enfants[i] != null ;i++) {
			if(enfants[i].getClasse().equals("sixieme annee")) {
				System.out.println(enfants[i].afficherInfos());
			         }
			  }
		  
		  double total =0;
		  for(int i=0;i<parrains.length;i++) {
			  if(parrains[i] != null) {
			  if(parrains[i] instanceof ParrainMensuel ) {
				  total+=((ParrainMensuel) parrains[i]).calculerVirementTotal();
			  }
		  }}
		  
		  System.out.println("mentant totale = "+total+"td");
	}

}
