# Kora-Subs-Mgt

> Service backend développé avec **Java** et **Spring Boot** suivant les principes de l'architecture hexagonale. Il centralise la gestion des utilisateurs, de l'authentification et des autorisations de l'écosystème Kora.

---

# Présentation

**Kora-Subs-Mgt** est le service responsable de la gestion des utilisateurs de la plateforme **KoraRH**.

Il expose un ensemble d'API REST permettant aux différentes applications de l'écosystème de gérer l'authentification.

Ce service est partagé par :

* **KoraRH**, l'application mobile destinée au personnel.

Grâce à une architecture hexagonale, le projet garantit une forte séparation entre le domaine métier et les aspects techniques, facilitant ainsi les évolutions, les tests et la maintenance.

---

# Responsabilités

Le service prend en charge les fonctionnalités suivantes :

* Authentification des utilisateurs
* Gestion des comptes utilisateurs
* Gestion des rôles
* Gestion des profils
* Activation et désactivation des comptes
* Réinitialisation des mots de passe
* Validation des accès aux différentes applications
* Exposition d'API REST sécurisées

---

# Stack technique

| Élément                 | Technologie                   |
| ----------------------- | ----------------------------- |
| Langage                 | Java 17                       |
| Framework               | Spring Boot 3.x               |
| Architecture            | Hexagonale (Ports & Adapters) |
| Build                   | Maven                         |
| Sécurité                | Spring Security               |
| Authentification        | JWT                           |
| Base de données         | MariaDB 
| ORM                     | Spring Data JPA / Hibernate   |
| Documentation API       | OpenAPI / Swagger             |
| Gestion des dépendances | Maven                         |


# Objectif

L'objectif de **Kora-Subs-Mgt** est de fournir un service d'identité unique pour l'ensemble de l'écosystème Kora en centralisant la gestion des utilisateurs, des rôles et des autorisations, tout en garantissant une architecture robuste, sécurisée et facilement évolutive.

---

# Auteur

Projet développé par Samuel Kébé.
