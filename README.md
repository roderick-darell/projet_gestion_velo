# Rendu – Projet Vélos Libre Service (COO)   projet solo tchinde singhe roderick darell 

## 1) Rappel du sujet (attendus)

Le projet consiste à concevoir une **simulation complète** d’un système de vélos en libre service.  
Le système doit gérer :

- Des **stations** identifiées par un id unique, possédant une **capacité** (entre 10 et 20 emplacements).
- Des **emplacements** pouvant être vides ou occupés par un vélo.
- Des **vélos** de différents types (mécanique, électrique), avec possibilité d’ajouter des accessoires.
- Des **utilisateurs** pouvant louer et déposer des vélos, sous réserve de disposer d’un solde suffisant.
- Un **centre de contrôle** supervisant les stations et déclenchant des redistributions si nécessaire.
- Des événements métier : location, dépôt, panne, réparation, vol.

L’objectif est de fournir une conception orientée objet robuste, extensible, testée et documentée, en s’appuyant sur les **design patterns vus en cours**.


## 2) Le rendu

Dans le but de répondre au maximum aux besoins du sujet, j’ai produit :

- Environ **40 classes**
- Environ **15 exceptions**
- **78 tests unitaires valides**, 
- **8 test faild**

Ce rendu respecte au mieux le cahier des charges, ce qui est démontré par la couverture des cas normaux, des cas limites et des cas d’erreur via les tests.

Le programme permet de **simuler un réseau de stations** : une fois lancé, le système procède à la **création aléatoire** des stations, des vélos et des utilisateurs, puis exécute la simulation sur un nombre donné **d’intervalles de temps**.

Tout au long du projet, on s’est appuyé sur une **multitude de design patterns**, utilisés de manière simple, concise et cohérente afin de garder une architecture claire et évolutive.


## 2.1) Package `decorator`

Ce package met en œuvre le **pattern Decorator**.  
Il est utilisé pour ajouter des **accessoires** aux vélos sans multiplier inutilement les sous-classes.

Accessoires possibles :
- Panier
- Porte-bagages
- Composition de plusieurs accessoires

Effets :
- Revalorisation du vélo (impact sur le coût de location)
- Modification de l’affichage (description enrichie)

Cette approche respecte le principe *open/closed* et permet d’étendre facilement les fonctionnalités.


## 2.2) Package `state`

Ce package représente la gestion des **états des vélos**.  
Il ne s’agit pas du pattern State strict, mais d’une implémentation adaptée au besoin métier.

États disponibles :
- Disponible
- Loué
- HorsService
- EnReparation
- Volé
- CompositeState

### Règles de compatibilité

Une classe dédiée gère les **règles de compatibilité** :

- Un vélo ne peut pas être `Disponible` et `Loué` simultanément.
- Un vélo peut être `HorsService` et `Volé`.

### Particularité du CompositeState

Le `CompositeState` est **aplati** :
- Pas de composite de composite
- Simplification volontaire pour éviter des cas incohérents

### Gestion du temps

Chaque état contient un compteur représentant le **nombre d’intervalles passés** dans cet état.

À la fin de chaque intervalle :
- les changements d’état sont appliqués,
- les compteurs sont incrémentés.


## 2.3) Package `strategy`

Ce package implémente le **pattern Strategy**.

Le **centre de contrôle** possède une stratégie de redistribution qui génère un **plan**.

Le **distributeur** :
- ne prend aucune décision métier,
- exécute uniquement le plan fourni.

Cette séparation permet de changer d’algorithme de redistribution sans modifier le reste du code.


## 2.4) Package `observer`

Le **centre de contrôle observe les stations**.

Chaque station notifie le centre lors des événements suivants :
- dépôt
- retrait (location)
- vol

### Cycle d’un intervalle

Pour chaque intervalle de temps :

1. Des actions aléatoires ont lieu (dépôts, retraits, visites).
2. En fin d’intervalle :
   - analyse de l’état des stations,
   - décision éventuelle de redistribution,
   - application des changements d’état (panne, réparation, vol),
   - incrément des compteurs d’état.


## 2.5) Package `visitor`

Ce package met en œuvre le **pattern Visitor** afin d’appliquer des traitements sans alourdir les classes métier.

Visiteurs implémentés :
- **Voleur** : visite les stations et vole des vélos selon les règles.
- **Mécanicien** : visite les vélos pour effectuer ou terminer des réparations.
- **Distributeur** : visite le centre de contrôle pour exécuter un plan de redistribution.


## 2.6) Package `model`

Ce package constitue le **cœur métier** du projet.  
Il contient notamment :

- `Velo` et ses sous-classes (`VeloMecanique`, `VeloElectrique`, etc.)
- `Station`
- `Emplacement`
- `User`
- `CentreControle`
- Les exceptions métier


## 3) Classes mères importantes

### 3.0) Classe `Station`

La classe `Station` représente un point physique du réseau de vélos en libre service.

Une station est caractérisée par :
- un **identifiant unique**,
- une **capacité fixe** (nombre d’emplacements),
- une **liste d’emplacements** pouvant être vides ou occupés par un vélo.

La station est responsable de la logique locale :
- dépôt d’un vélo sur un emplacement libre,
- retrait d’un vélo depuis un emplacement occupé,
- vérification des préconditions (station pleine ou vide).

La station joue également un rôle central dans l’architecture :
- elle est **observable** par le centre de contrôle,
- elle notifie ce dernier à chaque événement important (dépôt, retrait, vol).

Enfin, la station n’implémente aucune décision globale :
- elle applique les règles métier locales,
- toute décision de redistribution est déléguée au **centre de contrôle**.



### 3.1) Classe `Plan`

La classe `Plan` représente un **ensemble structuré d’ordres de redistribution**.

Le centre de contrôle :
- construit un plan selon la stratégie choisie,
- le transmet au distributeur.

Un plan contient :
- une liste de transferts,
- chaque transfert indiquant :
  - une station source,
  - une station destination,
  - un nombre de vélos.

Avantages :
- séparation claire des responsabilités,
- stratégies facilement testables,
- distributeur volontairement simple.


### 3.2) Classe `Simulation`

La classe `Simulation` orchestre l’exécution globale.

Responsabilités :
- génération aléatoire :
  - des stations,
  - des vélos,
  - des utilisateurs,
- exécution de la boucle principale sur `N` intervalles.

Préconditions garanties :
- impossible de louer dans une station vide,
- impossible de déposer dans une station pleine,
- impossible de louer sans solde suffisant,
- respect des contraintes d’état.

La classe contient également le `main` du projet.


## 4) Lancement du projet
### lancement des test
```bash
make test
```


### Lancement standard

```bash
make run
```

Ce mode lance automatiquement une simulation avec  pas tres  bonne merci de faire varier les intervalle de temps:

- **20 intervalles de temps**
- **5 stations**
- **10 utilisateurs**
- **une stratégie par défaut**


### Lancement personnalisé

```bash
make run-custom ARGS="NB_INTERVALLES NB_STATIONS NB_USERS STRATEGIE"
```

Exemple :

```bash
make run-custom ARGS="30 8 15 1"
```

Paramètres :

- **NB_INTERVALLES** : nombre d’intervalles
- **NB_STATIONS** : nombre de stations
- **NB_USERS** : nombre d’utilisateurs
- **STRATEGIE** : identifiant de la stratégie de redistribution


## 5) Stratégies de redistribution

Les stratégies sont sélectionnées par un entier lors du lancement :

- **0 – Ordre / Round-robin**  
  Redistribution simple visant à équilibrer progressivement les stations.

- **1 – Aléatoire**  
  Redistribution basée sur des choix aléatoires tout en respectant les contraintes métier.

- **2 – Ciblée (urgences)**  
  Priorité aux stations restées vides ou pleines trop longtemps.


## 6) Illustration

```markdown
![test](./image)
```

---

## Auteur et dernière modification

- **Auteur** : tchinde singhe roderick darell 
- **Dernière modification** : 21/12/2025

