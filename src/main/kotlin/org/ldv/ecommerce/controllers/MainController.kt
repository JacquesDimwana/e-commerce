package org.ldv.ecommerce.controllers

import org.springframework.security.core.Authentication
import org.springframework.ui.Model
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
internal class MainController {

    @GetMapping("/SnkHouse")
    fun home(): String {
        return "index"
    }

    @GetMapping("/a-propos")
    fun aPropos(): String {
        return "PagesVisiteur/a-propos"
    }

    @GetMapping("/contact")
    fun contact(): String {
        return "PagesVisiteur/contact"
    }

    @GetMapping("/inscription")
    fun inscription(): String {
        return "PagesVisiteur/inscription"
    }

    @GetMapping("/produits")
    fun produits(): String {
        return "PagesVisiteur/produits"
    }

    @GetMapping("/rgpd")
    fun rgpd(): String {
        return "PagesVisiteur/rgpd"
    }

    @GetMapping("/login")
    fun login(@RequestParam error: Boolean?, model: Model): String {
        model.addAttribute("error", error == true)
        return "PagesVisiteur/login"
    }

    @GetMapping("/profil")
    fun profil(authentication: Authentication): String {

        val roles = authentication.authorities.map { it.authority }

        return when {
            "ROLE_ADMIN" in roles -> "redirect:/admin/dashboard"   // ✔️ corrigé
            "ROLE_CLIENT" in roles -> "pageClient/dashboard"
            else -> "redirect:/"
        }
    }
}
