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
}
