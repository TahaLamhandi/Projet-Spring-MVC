package metier;

import dao.ProduitDAO;
import dao.ProduitImpl;
import models.Produit;

import java.util.List;

public class ProduitMetierImpl implements ProduitMetier {
    public ProduitDAO dao;

    public void setDao(ProduitDAO dao) {
        this.dao = new ProduitImpl();
    }

    @Override
    public void addProduit(Produit p){
        dao.addProduit(p);
    }

    @Override
    public void deleteProduit(Long id){
        dao.deleteProduit(id);
    }

    @Override
    public List<Produit> getAllProduits(){
        return dao.getAllProduits();
    }

    @Override
    public Produit getProduitById(Long id){
        return dao.getProduitById(id);
    }

    @Override
    public void updateProduit(Produit p){
        dao.updateProduit(p);
    }
}
