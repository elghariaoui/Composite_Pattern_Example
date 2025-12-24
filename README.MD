# Composite Pattern Example

Ce projet illustre l'utilisation du **pattern Composite** en Java pour modéliser un système de fichiers composé de dossiers et de fichiers.

## Description

Le pattern Composite permet de traiter de manière uniforme des objets individuels (fichiers) et des compositions d'objets (dossiers). Ici, chaque élément du système de fichiers hérite d'une classe abstraite `Component` et peut être soit un `File`, soit un `Folder` contenant d'autres composants.

### Structure du code

- `Component` : classe abstraite définissant l'interface commune (`print()`) et la gestion du niveau d'indentation.
- `File` : représente un fichier, implémente la méthode `print()` pour afficher son nom.
- `Folder` : représente un dossier, peut contenir des fichiers ou d'autres dossiers. Sa méthode `print()` affiche son nom puis appelle récursivement `print()` sur ses enfants.
- `Main` : construit une arborescence de fichiers/dossiers et affiche la structure.

### Exemple d'affichage

```
Folder : root
	File : pom.xml
	File : README.md
	Folder : src
		File : test.txt
		Folder : java
			File : Main.java
		Folder : Test
			File : Test.java
```
## Pattern Composite

Le pattern Composite est utilisé pour :

- Uniformiser le traitement des objets simples et composés.
- Faciliter l'ajout de nouveaux types de composants.
- Simplifier la gestion récursive des structures arborescentes.

## Lancer le projet
```
mvn exec:java -Dexec.mainClass="net.soufiane.Main"
```
## Diagramme de classes

<img src="captures/Capture_diagramme_composite.png" alt="Diagramme de classes du pattern Composite">