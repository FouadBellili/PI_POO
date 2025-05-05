INSERT INTO Monde (nom) VALUES ('Monde1');

INSERT INTO Piece (nom, nomMonde) VALUES
('Salon', 'Monde1'),
('Cuisine', 'Monde1'),
('Garage', 'Monde1');

INSERT INTO Porte (nom, etat, nomMonde, nomPiece1, nomPiece2) VALUES
('PorteSalonCuisine', 'FERME', 'Monde1', 'Salon', 'Cuisine'),
('PorteCuisineGarage', 'OUVERT', 'Monde1', 'Cuisine', 'Garage');

INSERT INTO PiedDeBiche (nom, estDeplacable, nomMonde) VALUES
('PDB1', TRUE, 'Monde1'),
('PDB2', FALSE, 'Monde1');

INSERT INTO JoueurHumain (nom, ptVie, ptForce, nomMonde, nomPiece) VALUES
('Alice', 100, 50, 'Monde1', 'Salon'),
('Bob', 80, 60, 'Monde1', 'Garage');

INSERT INTO JoueurPossede (nomJoueur, nomPdb) VALUES
('Alice', 'PDB1');

INSERT INTO PieceContient (nomPiece, nomPdb) VALUES
('Garage', 'PDB2');
