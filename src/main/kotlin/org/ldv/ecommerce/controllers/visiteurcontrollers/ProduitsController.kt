package org.ldv.ecommerce.controllers.visiteurcontrollers

import org.ldv.ecommerce.model.dao.ProduitDAO
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable

@Controller
class ProduitsController(
    private val produitDAO: ProduitDAO
) {

    /**
     * LISTE DES PRODUITS POUR LES VISITEURS
     * URL : /produits
     */
    @GetMapping("/produits")
    fun listeProduits(model: Model): String {

        val produits = produitDAO.findAll()  // récupère tous les produits

        model.addAttribute("produits", produits)

        return "PagesVisiteur/produits"      // --> templates/PagesVisiteur/produits.html
    }


    /**
     * PAGE DÉTAIL D'UN PRODUIT
     * URL : /produits/{id}
     */
    @GetMapping("/produits/{id}")
    fun showProduit(@PathVariable id: Int, model: Model): String {

        val produit = produitDAO.findById(id).orElse(null)

        // Si l'id du produit n'existe pas => redirection propre
        if (produit == null) {
            return "redirect:/produits?error=notfound"
        }

        model.addAttribute("produit", produit)

        return "PagesVisiteur/showProduit"  // --> pages visiteur
    }
    @GetMapping("/")
    fun index(model: Model): String {

        // On récupère tous les produits dans l'ordre d'insertion
        val produits = produitDAO.findAll()

        // On récupère les 4 premiers dans l'ordre
        val top4 = produits.take(4)

        // On les envoie à Thymeleaf
        model.addAttribute("p1", top4.getOrNull(0))
        model.addAttribute("p2", top4.getOrNull(1))
        model.addAttribute("p3", top4.getOrNull(2))
        model.addAttribute("p4", top4.getOrNull(3))

        return "index"
    }


}
