package org.ldv.ecommerce.controllers.admincontrollers

import org.ldv.ecommerce.model.dao.ProduitDAO
import org.ldv.ecommerce.model.entity.Produit
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*

@Controller
@RequestMapping("/admin/produits")  // Toutes les pages produits admin commencent par /admin/produits
class AdminProduitsController(
    private val produitDAO: ProduitDAO
) {

    /**
     * PAGE PRINCIPALE LISTE PRODUITS ADMIN
     * URL : /admin/produits
     */
    @GetMapping("")
    fun index(model: Model): String {
        val produits = produitDAO.findAll()
        model.addAttribute("produits", produits)

        // Affiche : templates/pageAdmin/Produit/index.html
        return "pageAdmin/Produit/index"
    }


    /**
     * FORMULAIRE AJOUT
     * URL : /admin/produits/create
     */
    @GetMapping("/create")
    fun createForm(model: Model): String {

        model.addAttribute("produit",
            Produit(
                idProduit = null,
                nom = "",
                marque = "",
                description = "",
                prix = 0f,
                stock = 0
            )
        )

        return "pageAdmin/Produit/create"
    }


    /**
     * TRAITEMENT AJOUT
     * POST /admin/produits/create
     */
    @PostMapping("/create")
    fun create(@ModelAttribute produit: Produit): String {

        produitDAO.save(produit)

        // Redirection vers liste
        return "redirect:/admin/produits"
    }


    /**
     * FORMULAIRE ÉDITION
     * URL /admin/produits/edit/{id}
     */
    @GetMapping("/edit/{id}")
    fun editForm(@PathVariable id: Int, model: Model): String {

        val produit = produitDAO.findById(id).orElseThrow()
        model.addAttribute("produit", produit)

        return "pageAdmin/Produit/edit"
    }


    /**
     * TRAITEMENT MODIFICATION
     */
    @PostMapping("/edit/{id}")
    fun edit(@ModelAttribute produit: Produit): String {

        produitDAO.save(produit)

        return "redirect:/admin/produits"
    }


    /**
     * SUPPRESSION
     * URL : /admin/produits/delete/{id}
     */
    @GetMapping("/delete/{id}")
    fun delete(@PathVariable id: Int): String {

        produitDAO.deleteById(id)

        return "redirect:/admin/produits"
    }


    /**
     * PAGE DETAILS PRODUIT
     * URL : /admin/produits/show/{id}
     */
    @GetMapping("/show/{id}")
    fun show(@PathVariable id: Int, model: Model): String {

        val produit = produitDAO.findById(id).orElseThrow()
        model.addAttribute("produit", produit)

        return "pageAdmin/Produit/show"
    }
}
