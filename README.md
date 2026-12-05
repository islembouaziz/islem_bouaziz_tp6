# islem_bouaziz_tp6

Application Android permettant de gerer une petite liste de produits avec SQLite.

## Fonctionnalites

- Ajouter un produit avec son nom et son prix
- Afficher tous les produits dans une liste
- Modifier un produit existant
- Supprimer un produit
- Stockage local persistant avec SQLite
- Validation des champs obligatoires et du prix

## Captures d'ecran

### Ajout d'un produit

![Ajout d'un produit](app/captures/i1.png)

### Liste des produits

![Liste des produits](app/captures/i2.png)


```

## Structure principale

```text
app/src/main/
├── java/com/example/islem_bouaziz_tp6/
│   ├── MainActivity.java       # Ajout d'un produit
│   ├── listeProduit.java       # Affichage de la liste
│   ├── DetailProduit.java      # Modification et suppression
│   ├── Helper.java             # Operations SQLite
│   └── Produit.java            # Modele Produit
└── res/layout/
    ├── activity_main.xml
    ├── activity_liste_produit.xml
    ├── activity_detail_produit.xml
    └── item.xml
```

## Base de donnees

La base locale est nommee `productManager`. Elle contient une table `produit` avec les colonnes suivantes :

| Colonne | Type | Description |
| --- | --- | --- |
| `_id` | INTEGER | Identifiant principal |
| `nom` | TEXT | Nom du produit |
| `prix` | REAL | Prix du produit |
