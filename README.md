Mon Premier Test :
----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

<img width="1345" height="768" alt="test" src="https://github.com/user-attachments/assets/e499aecb-e372-41c0-b741-10766e575a77" />

---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

POST http://localhost:8099/api/posts/generate
Content-Type: application/json

{
  "productName":"Montre connectée sportive",
  "description":"Montre avec GPS et suivi santé",
  "targetAudience":"Sportifs",
  "platform":"Instagram",
  "tone":"Professionnel"
}

--------------------------------------------------------------------------------------------------------------------------------------------------------------

{
  "content": "Voici une proposition de post publicitaire professionnel pour Instagram, conçu pour cibler les sportifs :\n\n---\n\n**Titre accrocheur :** Dépassez vos Limites. Mesurez Chaque Performance.\n\n**Description :**\nConçue pour les athlètes exigeants, notre nouvelle montre connectée sportive est le partenaire idéal pour toutes vos aventures. Grâce à son GPS intégré ultra-précis, suivez votre parcours, votre vitesse et votre distance avec une exactitude inégalée, que vous soyez en pleine course, à vélo ou en randonnée. Gardez un œil sur votre bien-être et optimisez votre entraînement grâce à un suivi santé avancé : fréquence cardiaque, analyse du sommeil, niveaux d'oxygène dans le sang, et bien plus encore. Robuste, élégante et intuitive, elle est prête à vous accompagner dans l'atteinte de vos objectifs les plus ambitieux.\n\n**Appel à l'action :**\nVisitez notre site dès maintenant pour découvrir toutes les fonctionnalités et propulser votre entraînement au niveau supérieur ! Lien en bio.\n\n**Hashtags :**\n#MontreConnectée #SportConnecté #SmartwatchSport #GPSsport #SuiviSanté #PerformanceSportive #Athlète #Entraînement #FitnessTech #DépasseTesLimites #InnovationSport #GearUp"
}


--------------------------------------------------------------------------------------------------------------------------------------------------------------------
La prochaine étape sera :

 Améliorer l'agent avec un vrai système de Prompt Management + Chat Memory + PostgreSQL pour sauvegarder les posts générés.
