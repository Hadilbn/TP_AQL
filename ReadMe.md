# Rapport de Test - TP1 : Couverture du Code

## Exercice 1 : Palindrome

### 1. Analyse du Code Source
En analysant la classe `Palindrome.java` fournie, deux anomalies majeures ont été identifiées :
* **Bug de Logique (Lignes 180-181) :** Les compteurs d'index sont inversés. Le code utilise `j++` et `i--` au lieu de `j--` et `i++`.
* **Impact :** Cela provoque une boucle infinie ou une exception `StringIndexOutOfBoundsException: Index -1` dès le premier tour de boucle, car l'index `i` devient négatif.
* **Gestion du Null :** Le bloc `if (s == null)` est présent mais ne contient pas d'instruction avant le jet de l'exception (selon le document).

## Exercice 2 : Anagramme

### 1. Analyse du Code Source
* **Bug de Parcours (Boucle for) :** La condition de la boucle `for` est incorrecte (utilisation probable de `i <= s1.length()`).
* **Impact technique :** Une exception `StringIndexOutOfBoundsException` est levée dès que le programme tente de traiter le caractère situé à la position égale à la longueur de la chaîne.
* **Conséquence sur la couverture :** Les lignes situées après la boucle (comparaison des HashMaps et `return`) ne sont jamais atteintes, ce qui empêche d'obtenir une couverture de 100%.

## Exercice 3 : Binary Search

### 1. Analyse du Code Source
* **Bug Identifié :** La condition de la boucle est `while (low < high)`.
* **Impact :** L'algorithme ignore le cas où il ne reste qu'un seul élément à vérifier (quand `low == high`). Cela explique pourquoi les tests sur les éléments aux extrémités ou sur les tableaux de taille 1 retournent `-1` au lieu de l'index correct.
* **Seconde anomalie :** La condition `else if (array[mid] <= element)` est également suspecte. Normalement, on utilise `<` car le cas `==` est déjà géré par le premier `if`.
## Exercice 5 : Roman Numeral

### 1. Analyse du Code Source
* **Bug d'index (Ligne 14) :** Utilisation de `i <= symbols.length`. Cela provoque une `ArrayIndexOutOfBoundsException` car l'index 13 n'existe pas.
* **Bug de comparaison (Ligne 15) :** Utilisation de `n > values[i]`. L'algorithme ne traite pas les nombres exactement égaux aux symboles romains (ex: 10, 100, 1000).
* **Impact :** Le programme plante sur la plupart des entrées et produit des résultats incorrects pour les puissances de 10.