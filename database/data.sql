-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1:3306
-- Généré le : ven. 11 déc. 2026 à 19:19
-- Version du serveur : 8.4.7
-- Version de PHP : 8.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `student_planner`
--

--
-- Déchargement des données de la table `activite`
--

INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(2, 'StudentPlanner', 'mini projet', 'DEVOIR', '2026-12-20', 'MOYENNE', 'A_FAIRE', 3, 1);
INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(3, 'StudentPlanner', 'mini projet', 'DEVOIR', '2026-12-12', 'MOYENNE', 'A_FAIRE', 4, 4);
INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(4, 'Exercice Java', 'Exercices sur les classes Java', 'DEVOIR', '2026-12-15', 'HAUTE', 'A_FAIRE', 5, 1);
INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(5, 'TP SQL', 'Requetes SQL et jointures', 'DEVOIR', '2026-12-17', 'MOYENNE', 'EN_COURS', 6, 1);
INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(6, 'Revision Reseaux', 'Revision des concepts reseaux', 'TACHE', '2026-12-19', 'FAIBLE', 'A_FAIRE', 7, 1);
INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(7, 'Examen UML', 'Preparation examen UML', 'EXAMEN', '2026-12-22', 'HAUTE', 'A_FAIRE', 8, 1);
INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(8, 'TP Python', 'Programmation avec Python', 'DEVOIR', '2026-12-16', 'MOYENNE', 'EN_COURS', 9, 4);
INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(9, 'Projet Web', 'Realisation interface web', 'TACHE', '2026-12-18', 'HAUTE', 'A_FAIRE', 10, 4);
INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(10, 'TP Systeme', 'Travaux pratiques systeme', 'DEVOIR', '2026-12-20', 'FAIBLE', 'TERMINEE', 11, 4);
INSERT INTO `activite` (`id_activite`, `titre`, `description`, `type`, `date_limite`, `priorite`, `statut`, `id_matiere`, `id_etudiant`) VALUES(11, 'Examen Securite', 'Revision securite informatique', 'EXAMEN', '2026-12-23', 'HAUTE', 'A_FAIRE', 12, 4);

--
-- Déchargement des données de la table `matiere`
--

INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(3, 'Architecture mvc et jee', 'module supérieur', 1);
INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(4, 'Architecture mvc et jee', 'Module supérieur', 4);
INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(5, 'Java JEE', 'Programmation web avec Java', 1);
INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(6, 'Base de données', 'SQL et MySQL', 1);
INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(7, 'Réseaux', 'Notions fondamentales des réseaux', 1);
INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(8, 'UML', 'Conception et modélisation', 1);
INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(9, 'Python', 'Programmation Python', 4);
INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(10, 'Développement Web', 'HTML CSS JavaScript', 4);
INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(11, 'Systèmes', 'Administration des systèmes', 4);
INSERT INTO `matiere` (`id_matiere`, `nom`, `description`, `id_etudiant`) VALUES(12, 'Sécurité informatique', 'Notions de cybersécurité', 4);

--
-- Déchargement des données de la table `relation_parent_etudiant`
--

INSERT INTO `relation_parent_etudiant` (`id_relation`, `id_parent`, `id_etudiant`) VALUES(1, 3, 2);
INSERT INTO `relation_parent_etudiant` (`id_relation`, `id_parent`, `id_etudiant`) VALUES(2, 5, 4);
INSERT INTO `relation_parent_etudiant` (`id_relation`, `id_parent`, `id_etudiant`) VALUES(3, 7, 6);
INSERT INTO `relation_parent_etudiant` (`id_relation`, `id_parent`, `id_etudiant`) VALUES(4, 9, 8);

--
-- Déchargement des données de la table `utilisateur`
--

INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(1, 'Aya', 'Bouslam', 'bouslamaya07@gmail.com', 'fzWn3LHLXUvPbCOPVsvT7Q==:FiV8aZSqJ3b+R+ZKdK0tUFSLjl3tPHGhsHX66PkeOuI=', 'ETUDIANT', '6AEAFE9D');
INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(2, 'BOUSLAM', 'imane', 'bouslamimane07@gmail.com', 'LbSP75TplD4UkV8NtaXAnw==:QuZS2iheiryX/SXhCD1fSScxUGSbS534CsYsD/TuheQ=', 'ETUDIANT', '2A61BDFD');
INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(3, 'Bouslam ', 'anas', 'bouslamanas03@gmail.com', 'oEeYvC/Ov8AUaoKtkwmOhw==:fT1rATJyUokFDnYUmVbA+5O9ycC7wfw8FryfXgauByc=', 'PARENT', NULL);
INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(4, 'Ouhadi', 'imane', 'ouhadiimane08@gmail.com', 'DJaS5z6SBFy5cNb/UOOixA==:E4A+oUFBmBa3Em/4GWbYs0SQVQ9rXEBJj9osDapc3y4=', 'ETUDIANT', '8451849C');
INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(5, 'Ouhadi', 'Ali', 'ouhadiali03@gmail.com', 'QKxhMBDkydl9QW22ahbk4A==:a6j+OwHnEse+91svrsfpXzcnZrg2vl6HENTc4UdELb8=', 'PARENT', NULL);
INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(6, 'Alaou', 'Sara', 'sara.alaoui@test.com', 'LiHNEXqrd+0Y7PGiPT66Xg==:X+xK+21jv/aBVJUA+LhjaVS/oqbt6tlHgrEE8YVz5S8=', 'ETUDIANT', '06EC498D');
INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(7, 'Idrissi', 'Fatima', 'fatima.idrissi@test.com', 'wuVMgDvrAAJEh0FGl1paWQ==:DgsUHzq3wxPSlf+yCS8GZXtqPchQrsNq0u9rGZuw0O8=', 'PARENT', NULL);
INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(8, 'Benali', 'Youssef', 'youssef.benali@test.com', 'NKbSDcZ8xKcgKJnLnEhG8Q==:YT1ocBqpyDRJF+WReGlnabF4aEpzZjvyjMf1GZrv6NE=', 'ETUDIANT', 'E8697127');
INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(9, 'Mansour', 'Ahmed', 'ahmed.mansouri@test.com', 'J3rkWghjWuk1oyXhrauvxg==:czyIEh7sD6Y8th4X/Il3Oz4k+nBurQdMI7hT80kuZ/c=', 'PARENT', NULL);
INSERT INTO `utilisateur` (`id_utilisateur`, `nom`, `prenom`, `email`, `mot_de_passe`, `role`, `code_liaison`) VALUES(10, 'Amrani', 'Salma', 'salma.amrani@test.com', 'SlcHDH/GElcxscYfHezPKw==:WTiTUwAP4Xji+vawJMXnVmQHJ5ILCKBHiFUyMo36GO0=', 'ETUDIANT', '4AB01A20');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
