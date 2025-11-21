package org.ldv.ecommerce.controllers.admincontrollers

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/admin")
class AdminController {

    @GetMapping("/dashboard")
    fun dashboard(): String {
        return "pageAdmin/dashboard"
    }
}
