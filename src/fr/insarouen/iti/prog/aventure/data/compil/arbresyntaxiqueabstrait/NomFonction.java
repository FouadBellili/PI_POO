package fr.insarouen.iti.prog.aventure.data.compil.arbresyntaxiqueabstrait;

/**
 * Enumération représentant les différents noms de fonctions
 * utilisés dans l'arbre syntaxique abstrait du langage de description
 * de l'aventure.
 *
 * Chaque valeur correspond à un type particulier de fonction ou
 * d'entité dans la description (ex : MONDE, PIECE, PORTE, etc.).
 */
public enum NomFonction {
    /** Représente la fonction 'monde'. */
    MONDE,

    /** Représente la fonction 'piece'. */
    PIECE,

    /** Représente la fonction 'porte'. */
    PORTE,

    /** Représente la fonction 'humain'. */
    HUMAIN,

    /** Représente la fonction 'monstre'. */
    MONSTRE,

    /** Représente la fonction 'cle' (clé). */
    CLE,

    /** Représente la fonction 'serrure'. */
    SERRURE,

    /** Représente la fonction 'pieddebiche'. */
    PIEDDEBICHE,

    /** Représente la fonction 'cdf_vivant_dans_piece'. */
    CDF_VIVANT_DANS_PIECE,

    /** Représente la fonction 'cdf_vivant_dans_piece_et_possede_objets'. */
    CDF_VIVANT_DANS_PIECE_ET_POSSEDE_OBJETS,

    /** Représente la fonction 'cdf_vivant_mort'. */
    CDF_VIVANT_MORT,

    /** Représente la fonction 'cdf_vivant_possede_objets'. */
    CDF_VIVANT_POSSEDE_OBJETS,

    /** Représente la fonction 'conjonction_cdf'. */
    CONJONCTION_CDF;
}
