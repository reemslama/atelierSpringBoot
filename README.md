# AutoLoc — TP Véhicule : DTO, MapStruct, Keywords, jointures et validation

## Question 1

**VehiculeResponseDTO contient l'id et le statut, alors que VehiculeRequestDTO ne les contient pas. Pourquoi ?**

`VehiculeRequestDTO` contient uniquement les informations que le client peut saisir lors de la création d'un véhicule.

- L'identifiant (`id`) est généré automatiquement par la base de données.
- Le statut (`statut`) est initialisé automatiquement à `DISPONIBLE` par le mapper.

`VehiculeResponseDTO` contient ces deux informations pour permettre au client de connaître l'identifiant et le statut du véhicule enregistré. Cela évite également que le client impose ces valeurs lors de la création.

## Question 2

**Pourquoi la conversion toDto doit-elle s'exécuter dans la méthode @Transactional du service et pas dans le contrôleur ?**

La méthode `toDto()` accède aux associations du véhicule, notamment à son agence et à ses équipements.

Dans une méthode `@Transactional`, le contexte de persistance reste disponible pendant la conversion. Hibernate peut donc charger les associations nécessaires, notamment celles configurées en chargement différé (LAZY).

En dehors de ce contexte, l'accès à une association non chargée peut provoquer une `LazyInitializationException`.

La conversion dans le service respecte aussi l'architecture en couches : le service prépare le DTO et le contrôleur renvoie simplement la réponse HTTP.

## Question 3

**Pourquoi place-t-on les contraintes de validation sur le DTO de requête plutôt que sur l'entité Vehicule ?**

Le DTO de requête représente les données envoyées par le client. On y place les contraintes de validation pour vérifier ces données avant leur traitement par le service.

Grâce à `@Valid` dans le contrôleur, Spring vérifie les contraintes telles que `@NotBlank`, `@NotNull`, `@Pattern`, `@Size` et `@DecimalMin`. Si les données sont invalides, une réponse HTTP `400 Bad Request` est renvoyée.

Cela permet de séparer les règles de validation de l'API du modèle de persistance et d'adapter les contraintes à chaque opération. L'entité peut également conserver ses propres contraintes pour garantir l'intégrité des données.
