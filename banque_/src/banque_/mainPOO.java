package banque_;



import java.util.ArrayList;

public class mainPOO {

	public static void main(String[] args) {
		CATEGORIE cadre = new CATEGORIE ("cadre");
		CATEGORIE ouvrier = new CATEGORIE ("ouvrier");

		COMPTE compte1 = new COMPTE ("N°C01", 1000, "euro", null);
		COMPTE compte2 = new COMPTE ("N°C02", 2000, "dollar", null);


		CLIENT Monsieur_Duck = new CLIENT ("Duck", "Donald", 1, null, null, "  Monde des rêves JAVA", null, null, null);

		Monsieur_Duck.setCateg(cadre);

		compte1.setLetitulaire(Monsieur_Duck);
		compte2.setLetitulaire(Monsieur_Duck);

		ArrayList<COMPTE> lstcompte = new ArrayList<COMPTE>();
		lstcompte.add(compte1);
		lstcompte.add(compte2);

		Monsieur_Duck.setLstcompte(lstcompte);


		for (int i = 0; i != lstcompte.size(); i++) {
			System.out.println("Devise : " + lstcompte.get(i).getDevise());
			System.out.println("Numéro : " + lstcompte.get(i).getNumero());
			System.out.println("Solde : " + lstcompte.get(i).getSolde());
			System.out.println();

		}

		System.out.println("Nombre de compte créés : " + lstcompte.size());
	}

}