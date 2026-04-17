DROP DATABASE IF EXISTS strikeo_tools;
CREATE DATABASE strikeo_tools;
USE strikeo_tools;
 
 
CREATE TABLE Fournisseur(
   idfournisseur INT  NOT NULL AUTO_INCREMENT,
   nom VARCHAR(50),
   adresse VARCHAR(50),
   email VARCHAR(50),
   mdp VARCHAR(50),
   tel VARCHAR(50),
   PRIMARY KEY(idfournisseur)
);
 
CREATE TABLE Categorie(
   idcategorie INT NOT NULL AUTO_INCREMENT,
   libelle VARCHAR(50),
   PRIMARY KEY(idcategorie)
);
 
CREATE TABLE Admin(
   idadmin INT NOT NULL AUTO_INCREMENT,
   nom VARCHAR(50),
   prenom VARCHAR(50),
   email VARCHAR(50),
   identifiant VARCHAR(50),
   mdp VARCHAR(50),
   tel VARCHAR(50),
   poste VARCHAR(50),
   PRIMARY KEY(idadmin)
);
 
CREATE TABLE Article(
   idarticle INT NOT NULL AUTO_INCREMENT,
   designation VARCHAR(50),
   quantite INT,
   prix REAL,
   etat VARCHAR(50),
   idfournisseur INT NOT NULL,
   idcategorie INT NOT NULL,
   PRIMARY KEY(idarticle),
   FOREIGN KEY(idfournisseur) REFERENCES Fournisseur(idfournisseur),
   FOREIGN KEY(idcategorie) REFERENCES Categorie(idcategorie)
);
 
CREATE TABLE commandeF(
   idcommande INT NOT NULL AUTO_INCREMENT,
   datecommande DATE,
   prixtotal REAL,
   adresselivraison VARCHAR(50),
   idadmin INT NOT NULL,
  idcategorie INT NULL,
  codeproduit VARCHAR(20) NULL,
  designationproduit VARCHAR(120) NULL,
   PRIMARY KEY(idcommande),
   FOREIGN KEY(idadmin) REFERENCES Admin(idadmin)
);

CREATE TABLE stock_produit_categorie(
  idcategorie INT NOT NULL,
  codeproduit VARCHAR(20) NOT NULL,
  stock_disponible INT NOT NULL,
  date_reinitialisation DATE NOT NULL,
  PRIMARY KEY(idcategorie, codeproduit),
  FOREIGN KEY(idcategorie) REFERENCES Categorie(idcategorie)
);

INSERT INTO Categorie (idcategorie, libelle) VALUES
(1, 'PC Gamer'),
(2, 'Consoles'),
(3, 'Manettes'),
(4, 'Accessoires');

INSERT INTO stock_produit_categorie (idcategorie, codeproduit, stock_disponible, date_reinitialisation) VALUES
(1, 'PC001', 13, CURDATE()),
(1, 'PC002', 13, CURDATE()),
(1, 'PC003', 12, CURDATE()),
(1, 'PC004', 12, CURDATE()),
(2, 'CNS001', 17, CURDATE()),
(2, 'CNS002', 17, CURDATE()),
(2, 'CNS003', 16, CURDATE()),
(3, 'MNT001', 13, CURDATE()),
(3, 'MNT002', 13, CURDATE()),
(3, 'MNT003', 12, CURDATE()),
(3, 'MNT004', 12, CURDATE()),
(4, 'ACC001', 13, CURDATE()),
(4, 'ACC002', 13, CURDATE()),
(4, 'ACC003', 12, CURDATE()),
(4, 'ACC004', 12, CURDATE());
 
CREATE TABLE Concerner(
   idarticle INT NOT NULL,
   idcommande INT NOT NULL,
   qtecommandee INT NOT NULL,
   PRIMARY KEY(idarticle, idcommande),
   FOREIGN KEY(idarticle) REFERENCES Article(idarticle),
   FOREIGN KEY(idcommande) REFERENCES commandeF(idcommande)
);