package controller;
import java.util.ArrayList;
import java.util.List;

import models.Produit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import dao.ProduitDAO;
import metier.ProduitMetier;

@Controller
public class ProduitController {
    // Injection automatique du service métier par Spring IoC
    @Autowired
    ProduitMetier services;

    @RequestMapping("/")
    public String home(Model model){
        model.addAttribute("listeProduit", services.getAllProduits());
        return "produits";
    }

    @RequestMapping(value="/index")
    public String pageIndex(Model model){
        model.addAttribute("listeProduit", services.getAllProduits());
        return "produits";
    }

    @RequestMapping(value="/searchProduct")
    public String searchProduct(Model model,@RequestParam(value ="idProduit") Long id){
        List<Produit> liste = new ArrayList<Produit>();
        liste.add(services.getProduitById(id));
        model.addAttribute("listeProduit", liste);
        model.addAttribute("idProduit", id);
        return "produits";
    }

    @RequestMapping(value="/addProduct")
    public String addProduct(Model model,Produit p){
        services.addProduit(p);
        model.addAttribute("listeProduit", services.getAllProduits());
        return "produits";
    }

    @RequestMapping(value="/deleteProduit")
    public String supprimerProduit(Model model,@RequestParam Long id){
        services.deleteProduit(id);
        model.addAttribute("listeProduit", services.getAllProduits());
        return "produits";
    }

    @RequestMapping(value="/editProduit", method=RequestMethod.GET)
    public String editProduit(Model model, @RequestParam Long id) {
        Produit p = services.getProduitById(id);
        model.addAttribute("produitEdit", p);
        model.addAttribute("listeProduit", services.getAllProduits());
        return "produits";
    }

    @RequestMapping(value="/updateProduit", method=RequestMethod.POST)
    public String updateProduitPost(Model model,
                                    @RequestParam Long idProduit,
                                    @RequestParam String nom,
                                    @RequestParam String description,
                                    @RequestParam Double prix) {
        Produit p = new Produit();
        p.setId(idProduit);
        p.setNom(nom);
        p.setDescription(description);
        p.setPrix(prix);
        services.updateProduit(p);
        model.addAttribute("listeProduit", services.getAllProduits());
        return "produits";
    }
}