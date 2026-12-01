```mermaid
classDiagram

class Commande {
    -int numero
    -Date date
    +ajouterLigne(LigneCommande l)
    +calculerTotal() float
}

class LigneCommande {
    -int quantite
    -List~Ingredient~ ingredientsAjoutes
    -List~Ingredient~ ingredientsRetires
    +ajouterIngredient(Ingredient i)
    +retirerIngredient(Ingredient i)
}

class Produit {
    -String nom
    -float prix
}

class Plat {
    -List~Ingredient~ recette
}

class Boisson {
    -TypeBoisson type
    -TailleBoisson taille
}

class Ingredient {
    -String nom
    -float prix
}

class Dessert {
    -TypeDessert type
}

class Menu {
    -TypeMenu type
    -float prix
}

class TailleBoisson {
    <<enumeration>>
    S
    M
    L
}

class TypeBoisson {
    <<enumeration>>
    JUS_FOLERE
    HAMOUD
    JUS_BAOBAB
}

class TypeDessert {
    <<enumeration>>
    CORNE_DE_GAZELLE
    MINTOUMBA
}

class TypeMenu {
    <<enumeration>>
    MENU_DZ
    MENU_GLOIRE
    MENU_CAM
}

class Achetable {
    <<interface>>
    +getPrix() float
}

Achetable <|.. Menu
Achetable <|.. Produit

Produit <|-- Plat
Produit <|-- Boisson
Produit <|-- Dessert

Plat o-- Ingredient

Menu o-- Plat
Menu o-- Boisson
Menu o-- Dessert

Commande "1" *-- "0..*" LigneCommande
LigneCommande "*" --> "1" Achetable
```