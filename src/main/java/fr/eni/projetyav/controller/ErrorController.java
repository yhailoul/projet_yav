//package fr.eni.projetyav.controller;
//
//import jakarta.servlet.RequestDispatcher;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//
//@Controller
//public class ErrorController {
//
//    @RequestMapping("/error")
//    public String handleError(HttpServletRequest request, Model model) {
//        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
//
//        if (status != null) {
//            int statusCode = Integer.parseInt(status.toString());
//
//            model.addAttribute("status", statusCode);
//
//            return switch (statusCode) {
//                case 400 -> "error/400";
//                case 403 -> "error/403";
//                case 404 -> "error/404";
//                case 500 -> "error/500";
//                default -> "error/generic";
//            };
//        }
//
//        return "error/generic";
//    }
//
//    // Routes directes pour tester les pages d'erreur
//
//    @GetMapping("/test/400") // bad request
//    public String test400() {
//        return "Error400";
//    }// bad request
//
//    @GetMapping("/test/403") // accès interdit
//    public String test403() {
//
//        return "Error403";
//    }
//
//    @GetMapping("/test/404") // non trouvé
//    public String test404() {
//
//        return "Error404";
//    }
//
//    @GetMapping("/test/500")
//    public String test500() {
//        return "Error500";
//    }
//
//}