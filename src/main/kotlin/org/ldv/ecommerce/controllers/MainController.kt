package org.ldv.ecommerce.controllers

import org.springframework.security.core.Authentication
import org.springframework.ui.Model
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
internal class MainController {

    @GetMapping("/SnkHouse")
    fun home(): String = "index"

    @GetMapping("/a-propos")
    fun aPropos(): String = "PagesVisiteur/a-propos"

    @GetMapping("/contact")
    fun contact(): String = "PagesVisiteur/contact"

    @GetMapping("/inscription")
    fun inscription(): String = "PagesVisiteur/inscription"

    // ❌ SUPPRIMÉ : ce mapping faisait conflit avec /produits visiteur
    // @GetMapping("/produits")
    // fun produits(): String = "pageAdmin/Produit/index"

    @GetMapping("/rgpd")
    fun rgpd(): String = "PagesVisiteur/rgpd"

    @GetMapping("/login")
    fun login(@RequestParam error: Boolean?, model: Model): String {
        model.addAttribute("error", error == true)
        return "PagesVisiteur/login"
    }

    @GetMapping("/profil")
    fun profil(authentication: Authentication): String {
        val roles = authentication.authorities.map { it.authority }
        return when {
            "ROLE_ADMIN" in roles -> "redirect:/admin/dashboard"
            "ROLE_CLIENT" in roles -> "pageClient/dashboard"
            else -> "redirect:/"
        }
    }
}
