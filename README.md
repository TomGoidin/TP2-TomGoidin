# Bataille navale console (Java)

Version simple d'un jeu **Battleship** en mode console.

## Regles

- Grille `5x5`
- `3` bateaux (taille 1) places aleatoirement
- `10` tirs maximum
- Vous gagnez si tous les bateaux sont touches avant la fin des tirs

## Saisie

- Format `A1` (colonne + ligne)
- ou format `3 4` (ligne colonne)
- `Q` pour quitter

## Compilation et execution (PowerShell)

```powershell
javac -d out src\jeuBattleship1Joueur\*.java
java -cp out jeuBattleship1Joueur.Main
```

