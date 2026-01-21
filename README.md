# Todo App - Projet Kubernetes

Application distribuée de gestion de tâches déployée sur Kubernetes avec Minikube.

## 🏗️ Architecture

- **Backend API** (Java 21 / Spring Boot) : API REST pour la gestion des todos
- **User Service** (PHP 8.2 / Apache) : Service de gestion des utilisateurs
- **PostgreSQL 15** : Base de données persistante
- **Kubernetes** : Orchestration avec haute disponibilité (2 replicas par service)

## 🐳 Images Docker

- [`tomguittet/todo-backend:1.1`](https://hub.docker.com/r/tomguittet/todo-backend)
- [`tomguittet/user-service:1.0`](https://hub.docker.com/r/tomguittet/user-service)

## 🚀 Déploiement

### Prérequis
- Docker Desktop
- Minikube
- kubectl

### Installation
```powershell
# Démarrer Minikube
minikube start

# Aller dans le dossier kubernetes
cd kubernetes

# Déployer tous les composants
kubectl apply -f configmap.yaml
kubectl apply -f secret.yaml
kubectl apply -f postgres-deployment.yaml
kubectl apply -f backend-deployment.yaml
kubectl apply -f user-deployment.yaml

# Vérifier le déploiement
kubectl get all

# Accéder à l'application
minikube service todo-backend-service
```

## ✅ Tests Effectués

### Backend API - Endpoints testés

**Health Check** - Vérification du statut du service  
`GET /api/health`

![Health Check](capture_d'écran/test-health.png)

**Liste des Todos** - Récupération des tâches  
`GET /api/todos`

![Todos](capture_d'écran/test-todos.png)

**User Service** - Service PHP indépendant  
`GET /?name=TomGuittet`

![User Service](capture_d'écran/test-user-service.png)

### Infrastructure Kubernetes

**Pods déployés avec replicas**

![Pods](capture_d'écran/kubectl-pods.png)

**Services Kubernetes**

![Services](capture_d'écran/kubectl-services.png)

**Deployments configurés**

![Deployments](capture_d'écran/kubectl-deployments.png)

**Détails du deployment backend**

![Describe](capture_d'écran/kubectl-describe.png)

**ConfigMaps**

![ConfigMaps](capture_d'écran/kubectl-configmaps.png)

**Secrets**

![Secrets](capture_d'écran/kubectl-secrets.png)

**PersistentVolumeClaims**

![PVC](capture_d'écran/kubectl-pvc.png)

## 🛠️ Technologies Maîtrisées

### Docker
- ✅ **Multi-stage builds** : Optimisation des images (compilation dans une image, exécution dans une autre)
- ✅ **Images légères** : Utilisation de JRE 21 et Apache optimisés
- ✅ **Publication Docker Hub** : Images versionnées et accessibles publiquement

### Kubernetes
- ✅ **Deployments** : 2 replicas par service applicatif pour haute disponibilité
- ✅ **Services** : 
  - NodePort (exposition externe du backend)
  - ClusterIP (communication interne entre services)
- ✅ **ConfigMaps** : Externalisation de la configuration (URLs des services)
- ✅ **Secrets** : Gestion sécurisée des credentials PostgreSQL (base64)
- ✅ **PersistentVolumes** : Stockage persistant pour la base de données
- ✅ **Architecture microservices** : Services découplés communiquant via HTTP
- ✅ **Health checks** : Endpoints de monitoring applicatif

## 📊 Infrastructure Déployée
```yaml
Namespaces: 1 (default)

Deployments: 3
  - todo-backend (2 replicas)   → API Java/Spring Boot
  - user-service (2 replicas)    → Service PHP
  - postgres (1 replica)         → Base de données

Services: 3
  - todo-backend-service (NodePort:31367)  → Exposition externe
  - user-service (ClusterIP:8081)          → Interne
  - postgres-service (ClusterIP:5432)      → Interne

ConfigMaps: 1 
  - app-config (configuration URLs)

Secrets: 1
  - postgres-secret (mot de passe BDD)

PersistentVolumeClaims: 1
  - postgres-pvc (1Gi)

Total Pods: 5 (haute disponibilité assurée)
```

## 🔄 Commandes Utiles
```powershell
# Voir les logs d'un pod
kubectl logs <pod-name>

# Logs en temps réel
kubectl logs -f <pod-name>

# Redémarrer un deployment
kubectl rollout restart deployment todo-backend

# Scaler les replicas
kubectl scale deployment todo-backend --replicas=3

# Vérifier l'état d'un pod
kubectl describe pod <pod-name>

# Supprimer tous les composants
kubectl delete -f kubernetes/

# Dashboard Kubernetes
minikube dashboard
```

## 🎯 Points Techniques Avancés

- **Isolation des services** : Chaque microservice dans son propre conteneur
- **Configuration externalisée** : Modification sans rebuild des images
- **Résilience** : Redémarrage automatique des pods en cas de crash
- **Scalabilité** : Ajout facile de replicas selon la charge
- **Sécurité** : Secrets Kubernetes pour données sensibles
- **Persistance** : Données PostgreSQL conservées même après redémarrage

## 👤 Auteur

**Tom Guittet**  
Projet Kubernetes - Janvier 2025

## 📚 Ressources

- [Code source sur GitHub](https://github.com/tomguittet/kubernetes-todo-app)
- [Images Docker Hub - Backend](https://hub.docker.com/r/tomguittet/todo-backend)
- [Images Docker Hub - User Service](https://hub.docker.com/r/tomguittet/user-service)
- [Documentation Kubernetes](https://kubernetes.io/docs/)
- [Spring Boot](https://spring.boot.io/)