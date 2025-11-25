package org.ldv.ecommerce.model.service

import org.ldv.ecommerce.model.dao.*
import org.ldv.ecommerce.model.entity.*
import org.springframework.boot.CommandLineRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component

@Component
class DataInitializer(
    private val produitDAO: ProduitDAO,
    private val avisDAO: AvisDAO,
    private val utilisateurDAO: UtilisateurDAO,
    private val panierDAO: PanierDAO,
    private val commandeDAO: CommandeDAO,
    private val roleDAO: RoleDAO,                // 🔥 Ajout du DAO des rôles
    private val passwordEncoder: PasswordEncoder  // 🔥 Ajout de l’encoder
) : CommandLineRunner {

    override fun run(vararg args: String?) {

        // Si la base contient déjà des produits, on ne réinsère rien
        if (produitDAO.count() > 0) {
            println(" Données déjà présentes, initialisation ignorée.")
            return
        }

        println(" Injection des données de test...")

        // === ROLES ===
        val roleAdmin = Role(nom = "ADMIN")
        val roleClient = Role(nom = "CLIENT")
        roleDAO.saveAll(listOf(roleAdmin, roleClient))

        // === UTILISATEURS ===
        val user1 = Utilisateur(
            idUtilisateur = null,
            nom = "Dims",
            email = "dims@example.com",
            mdp = passwordEncoder.encode("dims123"), //  mot de passe hashé
            role = roleClient
        )

        val admin = Utilisateur(
            idUtilisateur = null,
            nom = "Admin",
            email = "admin@gmail.com",
            mdp = passwordEncoder.encode("admin123"), // mot de passe hashé
            role = roleAdmin
        )

        utilisateurDAO.saveAll(listOf(user1, admin))


        // === PRODUITS ===
        val p1 = Produit(
            idProduit = null,
            nom = "ASICS GEL-NYC ",
            marque = "Asics x Sneakmart",
            description = "Collaboration",
            prix = 430f,
            stock = 3,
            imageUrl = "/img/imageDeFond/asicsxSneakmart.webp"
        )

        val p2 = Produit(
            idProduit = null,
            nom = "Air Jordan 1 Retro High OG",
            marque = "Jordan 1",
            description = "Retro High OG",
            prix = 199.99f,
            stock = 20,
            imageUrl = "/img/imageDeFond/jordanVert.jpg"

        )

        val p3 = Produit(
            idProduit = null,
            nom = "Luis Vuitton Skate",
            marque = "Luis Vuitton",
            description = "Runnin de luxe",
            prix = 1999.99f,
            stock = 40,
            imageUrl = "/img/imageDeFond/LvSkate.webp"


        )
        val p4 = Produit(
            idProduit = null,
            nom = "timberland ice",
            marque = "timberland x ice studio",
            description = "Collaboration timberland x ice studio",
            prix = 1999.99f,
            stock = 0,
            imageUrl ="/img/imageDeFond/tim.jpg"


        )


        produitDAO.saveAll(listOf(p1, p2, p3, p4))



        // === AVIS ===
        val avis1 = Avis(
            idAvis = null,
            note = 5,
            commentaire = "Excellent produit !",
            dateAvis = "2024-11-01"
        )

        val avis2 = Avis(
            idAvis = null,
            note = 4,
            commentaire = "Bon rapport qualité/prix.",
            dateAvis = "2024-11-10"
        )

        avisDAO.saveAll(listOf(avis1, avis2))


        // === PANIER ===
        val panier = Panier(
            idPanier = null,
            dateCreation = "2024-11-20"
        )

        panierDAO.save(panier)


        // === COMMANDE ===
        val commande = Commande(
            idCommande = null,
            dateCommande = "2024-11-21",
            statut = "EN_COURS",
            total = 109.98f
        )

        commandeDAO.save(commande)

        println(" Données initiales insérées !")
    }
}
