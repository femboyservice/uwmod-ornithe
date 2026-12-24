package io.github.femboyservice.uwmod.util;

import net.minecraft.text.Formatting;

import java.util.Optional;

public enum Roles {
	//<editor-fold desc="Village">
	Analyste("analyste", "Analyste", Formatting.GREEN, Descriptions.Villageois_Info),
	Ancien("ancien", "Ancien", Formatting.DARK_GREEN, Descriptions.Villageois),
	Astronome("astronome", "Astronome", Formatting.GREEN, Descriptions.Villageois_Info),
	Aubergiste("aubergiste", "Aubergiste", Formatting.DARK_GREEN, Descriptions.Villageois),
	Avocat("avocat", "Avocat", Formatting.DARK_GREEN, Descriptions.Villageois),
	Bienfaiteur("bienfaiteur", "Bienfaiteur", Formatting.DARK_GREEN, Descriptions.Villageois),
	Bohemienne("bohemienne", "Bohemienne", Formatting.GREEN, Descriptions.Villageois_Info),
	BoucEmissaire("bouc_emissaire", "Bouc Émissaire", Formatting.DARK_GREEN, Descriptions.Villageois),
	Braconnier("braconnier", "Braconnier", Formatting.DARK_GREEN, Descriptions.Villageois),
	Chaman("chaman", "Chaman", Formatting.GREEN, Descriptions.Villageois_Info),
	Chasseur("chasseur", "Chasseur", Formatting.DARK_GREEN, Descriptions.Villageois),
	Citoyen("citoyen", "Citoyen", Formatting.DARK_GREEN, Descriptions.Villageois),
	Conteuse("conteuse", "Conteuse", Formatting.GREEN, Descriptions.Villageois_Info),
	Corbeau("corbeau", "Corbeau", Formatting.DARK_GREEN, Descriptions.Villageois),
	Detective("detective", "Détective", Formatting.GREEN, Descriptions.Villageois_Info),
	Druide("druide", "Druide", Formatting.GREEN, Descriptions.Villageois_Info),
	Ermite("ermite", "Ermite", Formatting.DARK_GREEN, Descriptions.Villageois),
	Espion("espion", "Espion", Formatting.GREEN, Descriptions.Villageois_Info),
	Fossoyeur("fossoyeur", "Fossoyeur", Formatting.GREEN, Descriptions.Villageois_Info),
	Garde("garde", "Garde", Formatting.DARK_GREEN, Descriptions.Villageois),
	IdiotDuVillage("idiot_du_village", "Idiot du Village", Formatting.DARK_GREEN, Descriptions.Villageois),
	Illusionniste("illusionniste", "Illusionniste", Formatting.GREEN, Descriptions.Villageois_Info),
	Interprete("interprete", "Interprète", Formatting.GREEN, Descriptions.Villageois_Info),
	Jumeau("jumeau", "Jumeau", Formatting.GREEN, Descriptions.Villageois_Info),
	Lapin("lapin", "Lapin", Formatting.DARK_GREEN, Descriptions.Villageois),
	Mire("mire", "Mire", Formatting.DARK_GREEN, Descriptions.Villageois),
	MontreurDOurs("montreur_dours", "Montreur d'Ours", Formatting.GREEN, Descriptions.Villageois_Info),
	Occultiste("occultiste", "Occultiste", Formatting.GREEN, Descriptions.Villageois_Info),
	Oracle("oracle", "Oracle", Formatting.GREEN, Descriptions.Villageois_Info),
	PetiteFille("petite_fille", "Petite Fille", Formatting.BLUE, Descriptions.InvisibleVillage),
	Pretresse("pretresse", "Prêtresse", Formatting.GREEN, Descriptions.Villageois_Info),
	Prophetesse("prophetesse", "Prophétesse", Formatting.GREEN, Descriptions.Villageois_Info),
	Rebouteux("rebouteux", "Rebouteux", Formatting.DARK_GREEN, Descriptions.Villageois),
	Renard("renard", "Renard", Formatting.GREEN, Descriptions.Villageois_Info),
	Salvateur("salvateur", "Salvateur", Formatting.DARK_GREEN, Descriptions.Villageois),
	Serviteur("serviteur", "Serviteur", Formatting.DARK_GREEN, Descriptions.Villageois),
	SimpleVillageois("simple_villageois", "Simple Villageois", Formatting.DARK_GREEN, Descriptions.Villageois),
	Soeur("soeur", "Soeur", Formatting.DARK_GREEN, Descriptions.Villageois),
	Sorciere("sorciere", "Sorcière", Formatting.DARK_GREEN, Descriptions.Villageois),
	Vaudouiste("vaudouiste", "Vaudouiste", Formatting.DARK_GREEN, Descriptions.Villageois),
	VieuxSage("vieux_sage", "Vieux Sage", Formatting.GREEN, Descriptions.Villageois_Info),
	Voyante("voyante", "Voyante", Formatting.GREEN, Descriptions.Villageois_Info),
	VoyanteBavarde("voyante_bavarde", "Voyante Bavarde", Formatting.GREEN, Descriptions.Villageois_Info),
	//</editor-fold>
	//<editor-fold desc="Loup-Garou">
	LGSimple("Loup-Garou", "Loup-Garou", Formatting.RED, Descriptions.LoupGarou),
	GrandMechantLoup("grand_mechant_loup", "Grand Méchant Loup", Formatting.RED, Descriptions.LoupGarou),
	InfectPereDesLoups("infect_pere_des_loups", "Infect Père des Loups", Formatting.RED, Descriptions.LoupGarou),
	LGAlerteur("loup_garou_alerteur", "Loup-Garou Alerteur", Formatting.RED, Descriptions.LoupGarou),
	LGAmnesique("loup_garou_amnesique", "Loup-Garou Amnésique", Formatting.RED, Descriptions.LoupGarou),
	LGCraintif("loup_garou_craintif", "Loup-Garou Craintif", Formatting.RED, Descriptions.LoupGarou),
	LGDeloyal("loup_garou_deloyal", "Loup-Garou Déloyal", Formatting.RED, Descriptions.LoupGarou),
	LGFaussaire("loup_garou_faussaire", "Loup-Garou Faussaire", Formatting.RED, Descriptions.LoupGarou),
	LGFeutre("loup_garou_feutre", "Loup-Garou Feutré", Formatting.RED, Descriptions.LoupGarou),
	LGGrimeur("loup_garou_grimeur", "Loup-Garou Grimeur", Formatting.RED, Descriptions.LoupGarou),
	LGHurleur("loup_garou_hurleur", "Loup-Garou Hurleur", Formatting.RED, Descriptions.LoupGarou),
	LGMesquin("loup_garou_mesquin", "Loup-Garou Mesquin", Formatting.RED, Descriptions.LoupGarou),
	LGMuseleur("loup_garou_museleur", "Loup-Garou Museleur", Formatting.RED, Descriptions.LoupGarou),
	LGMystique("loup_garou_mystique", "Loup-Garou Mystique", Formatting.RED, Descriptions.LoupGarou),
	LGPerfide("loup_garou_perfide", "Loup-Garou Perfide", Formatting.BLUE, Descriptions.InvisibleLoup),
	LGSanguinaire("loup_garou_sanguinaire", "Loup-Garou Sanguinaire", Formatting.RED, Descriptions.LoupGarou),
	LGTenebreux("loup_garou_tenebreux", "Loup-Garou Ténébreux", Formatting.RED, Descriptions.LoupGarou),
	LGVengeur("loup_garou_vengeur", "Loup-Garou Vengeur", Formatting.RED, Descriptions.LoupGarou),
	VilainPetitLoup("vilain_petit_loup", "Vilain Petit Loup", Formatting.RED, Descriptions.LoupGarou),
	//</editor-fold>
	//<editor-fold desc="Hybride">
	ChienLoup("chien_loup", "Chien-Loup", Formatting.DARK_PURPLE, Descriptions.SelectionVertRouge),
	Cupidon("cupidon", "Cupidon", Formatting.DARK_PURPLE, Descriptions.Couple),
	EnfantSauvage("enfant_sauvage", "Enfant Sauvage", Formatting.DARK_PURPLE, Descriptions.SelectionEnfantSauvage),
	Renegat("renegat", "Renégat", Formatting.DARK_PURPLE, Descriptions.SelectionVertRouge),
	TrublionVillage("trublion", "Trublion", Formatting.DARK_GREEN, Descriptions.Villageois),
	Voleur("voleur", "Voleur", Formatting.DARK_PURPLE, Descriptions.SelectionVertRougeJaune),
	//</editor-fold>
	//<editor-fold desc="Solitaire">
	LGBlanc("loup_garou_blanc", "Loup-Garou Blanc", Formatting.GOLD, Descriptions.Solitaire),
	TrublionSolitaire("trublion_solitaire", "Trublion", Formatting.GOLD, Descriptions.Solitaire),
	Ange("ange", "Ange", Formatting.GOLD, Descriptions.SelectionAnge),
	Assassin("assassin", "Assassin", Formatting.GOLD, Descriptions.Solitaire),
	FeuFollet("feu_follet", "Feu Follet", Formatting.BLUE, Descriptions.InvisibleSolo),
	Imitateur("imitateur", "Imitateur", Formatting.GOLD, Descriptions.Solitaire),
	JoueurDeFlute("joueur_de_flute", "Joueur de Flûte", Formatting.GOLD, Descriptions.Solitaire),
	Necromancien("necromancien", "Nécromancien", Formatting.GOLD, Descriptions.Solitaire),
	Pyromane("pyromane", "Pyromane", Formatting.GOLD, Descriptions.Solitaire),
	Rival("rival", "Rival", Formatting.GOLD, Descriptions.Solitaire),
	Voyou("voyou", "Voyou", Formatting.GOLD, Descriptions.Solitaire),
	Ronin("ronin", "Ronin", Formatting.GOLD, Descriptions.Solitaire),
	//</editor-fold>
	;

	private enum Descriptions {
		Villageois_Info(Formatting.GREEN + "Villageois"),
		Villageois(Formatting.DARK_GREEN + "Villageois"),
		LoupGarou(Formatting.RED + "Loups-Garous"),
		Solitaire(Formatting.GOLD + "Solitaire"),

		SelectionAnge(Formatting.AQUA + "D" + Formatting.DARK_AQUA + "es" + Formatting.DARK_RED + "ti" + Formatting.RED + "n"),
		SelectionEnfantSauvage(Formatting.DARK_PURPLE + "Villageois"),
		SelectionVertRouge(Formatting.GREEN + "D" + Formatting.DARK_GREEN + "es" + Formatting.DARK_RED + "ti" + Formatting.RED + "n"),
		SelectionVertRougeJaune(Formatting.GREEN + "De" + Formatting.RED + "st" + Formatting.GOLD + "in"),

		Couple(Formatting.LIGHT_PURPLE + "Couple"),

		InvisibleVillage(Formatting.BLUE + "Villageois"),
		InvisibleLoup(Formatting.BLUE + "Loups-Garous"),
		InvisibleSolo(Formatting.BLUE + "Solitaire")
		;

		private final String description;
		public String getDescription() {return description;}
		Descriptions(String description) {
			this.description = description;
		}
	}

	// vars
	private final String roleName;
	private final String formattedName;
	private final Formatting color;
	private final String description;

	// var methods
	public String getRoleName() {return roleName;}
	public String getFormattedName() {return formattedName;}
	public Formatting getColor() {return color;}
	public String getDescription() {return description;}

	// constructor
	Roles(String roleName, String formattedName, Formatting color, Descriptions description) {
		this.roleName = roleName;
		this.formattedName = formattedName;
		this.color = color;
		this.description = description.getDescription();
	}

	// enum method
	public static Optional<Roles> getRole(String wantedRole) {
		for (Roles role: values()) {
			if (role.getRoleName().equalsIgnoreCase(wantedRole) || role.getFormattedName().equalsIgnoreCase(wantedRole)) {
				return Optional.of(role);
			}
		}

		return Optional.empty();
	}
}
