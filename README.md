# TP : Gestion d'une agence de location de véhicules

## Objectif
Réaliser une application Java pour gérer les véhicules, les clients et les locations en utilisant la programmation orientée objet.

## Les classes utilisées

- **Vehicule** : classe abstraite avec les informations communes des véhicules.
- **Voiture** : hérite de Vehicule et calcule le prix selon le nombre de places.
- **Moto** : hérite de Vehicule et applique une réduction de 10 % à partir de 5 jours.
- **Client** : contient les informations du client.
- **Location** : permet de gérer une location et de calculer son montant.
- **Main** : contient le programme principal et les tests.

## Notions Java utilisées

- Classe abstraite (`abstract`)
- Héritage (`extends`)
- Constructeur (`super`)
- Encapsulation (`private`, `protected`)
- Redéfinition (`@Override`)
- Polymorphisme
- Tableaux (`Vehicule[]` et `Location[]`)
- Associations entre classes

<img width="1920" height="1080" alt="Screenshot 2026-11-30 082243" src="https://github.com/user-attachments/assets/b3563aee-dc65-44a2-9dff-0dae4f55d6fb" />

## Résultat obtenu

- Location voiture 1 : 900 DH
- Location voiture 2 : 900 DH
- Location moto : 810 DH

**Montant total : 2610 DH**

## Conclusion

Ce TP m'a permis de pratiquer l'héritage, le polymorphisme, les classes abstraites et les associations entre les classes en Java.
