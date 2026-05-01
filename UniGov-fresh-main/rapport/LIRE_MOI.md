# Rapport EniGov — Guide de compilation

## Structure du rapport

```
rapport/
├── main.tex                    # Fichier principal (compiler celui-ci)
├── chapitres/
│   ├── ch1_introduction.tex    # Chapitre 1 — Introduction
│   ├── ch2_analyse_besoins.tex # Chapitre 2 — Analyse des besoins
│   ├── ch3_conception.tex      # Chapitre 3 — Conception
│   ├── ch4_realisation.tex     # Chapitre 4 — Réalisation
│   ├── ch5_tests.tex           # Chapitre 5 — Tests et Validation
│   ├── ch6_conclusion.tex      # Chapitre 6 — Conclusion
│   └── annexe_api.tex          # Annexe — Référence API
├── images/                     # Dossier des images
│   ├── uc_global.png           ✅ Généré
│   ├── uc_authentification.png ✅ Généré
│   ├── uc_reclamations.png     ✅ Généré
│   ├── uc_sondages.png         ✅ Généré
│   ├── uc_messagerie.png       ✅ Généré
│   ├── diagramme_classes.png   ✅ Généré
│   └── ... (voir liste ci-dessous)
└── LIRE_MOI.md                 # Ce fichier
```

## Comment compiler

```bash
cd rapport
pdflatex main.tex
pdflatex main.tex   # 2ème fois pour les références croisées
```

Ou avec Overleaf : uploader tout le dossier `rapport/`.

## Images à ajouter par toi (captures d'écran)

Place ces fichiers .png dans le dossier `rapport/images/` :

### Captures d'écran de la plateforme :
- `capture_login.png` — Page de connexion
- `capture_register.png` — Page d'inscription
- `capture_dashboard_delegue.png` — Dashboard du délégué
- `capture_dashboard_etudiant.png` — Page d'accueil étudiant
- `capture_reclamations.png` — Page des réclamations (vue étudiant)
- `capture_reclamations_delegue.png` — Réclamations (vue délégué)
- `capture_annonces.png` — Page des annonces
- `capture_sondages.png` — Page des sondages
- `capture_decisions.png` — Page des décisions
- `capture_messagerie.png` — Interface de messagerie
- `capture_evenements.png` — Page des événements
- `capture_reglements.png` — Page des règlements et documents
- `capture_notifications.png` — Dropdown notifications
- `capture_parametres.png` — Page des paramètres
- `capture_swagger.png` — Documentation Swagger

### Diagrammes à créer (via draw.io, PlantUML, ou StarUML) :
- `erd_database.png` — Diagramme ERD (les données sont dans ch3)
- `architecture_globale.png` — Architecture globale (un TikZ est déjà dans ch3)
- `seq_inscription.png` — Séquence inscription
- `seq_login.png` — Séquence login
- `seq_reclamation.png` — Séquence réclamation
- `seq_vote_sondage.png` — Séquence vote sondage
- `seq_messagerie.png` — Séquence messagerie

### Logo :
- `logo_enicar.png` — Logo de l'ENICarthage

## Notes
- Le diagramme de déploiement (ch3) est déjà en TikZ, il se compile automatiquement
- L'architecture backend (ch3) est aussi en TikZ
- Si une image manque, LaTeX affichera une erreur. Commentez la ligne \includegraphics correspondante
