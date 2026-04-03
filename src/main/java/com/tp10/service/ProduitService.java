package com.tp10.service;

import com.tp10.dao.ProduitDAO;
import com.tp10.model.Produit;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class ProduitService {

    private ProduitDAO produitDAO = new ProduitDAO();

    public List<Produit> getProduits() {
        return produitDAO.findAll();
    }

    public void createProduit(Produit produit) {
        produitDAO.save(produit);
    }

    public void deleteProduit(Long id) {
        if (id == null) {
            throw new RuntimeException("ID invalide");
        }

        boolean deleted = produitDAO.delete(id);

        if (!deleted) {
            throw new RuntimeException("Produit introuvable");
        }
    }
}