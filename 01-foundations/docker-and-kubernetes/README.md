# 01 Docker & Kubernetes

## Learning Objectives

Build practical Docker and Kubernetes knowledge for full-stack
application development and Senior Software Engineer interviews.

- Understand containerization, Docker architecture, images, containers
  and runtime internals.
- Build and operate container images using Dockerfiles and Docker
  Compose.
- Configure container networking, persistent storage, application
  configuration and health checks.
- Understand Kubernetes architecture and deploy, scale and troubleshoot
  applications.
- Containerize and deploy full-stack and microservices applications.
- Apply security, reliability, observability and production-readiness
  practices.

## Prerequisites

- Basic command-line knowledge.
- Basic understanding of client/server applications and networking.
- Java/Spring Boot application development experience.
- Basic Git and GitHub knowledge.
- Docker Desktop installed and running (Windows with WSL2 Linux engine).
- Node.js/npm when the React application is introduced in the practical
  project.

## Topics

### 1. Docker Fundamentals

|  \# | Topic                          | Subtopics                                                                                                                                                                                                                                       | Status      |
|----:|--------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
|   1 | Docker Fundamentals            | Purpose, use cases, virtual machines vs containers                                                                                                                                                                                              | Completed   |
|   2 | Docker Architecture            | Docker CLI, Engine/daemon, images, containers, runtime flow                                                                                                                                                                                     | Completed   |
|   3 | Container Lifecycle & Commands | Run, start, stop, restart, exec, logs, inspect, remove                                                                                                                                                                                          | Completed   |
|   4 | Dockerfile                     | Instructions, build context, `.dockerignore`, image creation                                                                                                                                                                                    | Completed   |
|   5 | Image Layers & Caching         | Layer model, cache behaviour, rebuilds                                                                                                                                                                                                          | Completed   |
|   6 | Multi-stage Builds             | Build/runtime stages, smaller production images                                                                                                                                                                                                 | Completed   |
|   7 | Docker Storage                 | Writable layer, named/anonymous volumes, bind mounts, persistence                                                                                                                                                                               | Completed   |
|   8 | Docker Networking              | Bridge networks, ports, DNS, custom networks, isolation                                                                                                                                                                                         | Completed   |
|   9 | Docker Compose                 | Fundamentals, YAML structure, projects and services, networking, ports, named volumes and bind mounts, environment variables, service dependencies, health checks, CLI operations, profiles, overrides and practical multi-service integrations | In Progress |

### 2. Docker Advanced

|  \# | Topic                            | Subtopics                                                                | Status            |
|----:|----------------------------------|--------------------------------------------------------------------------|-------------------|
|   1 | Linux Namespaces                 | PID, NET, MNT, UTS, IPC, USER, CGROUP                                    | Completed         |
|   2 | cgroups v2                       | Resource control model and namespace distinction                         | Completed         |
|   3 | CPU Resource Management          | CPU quota/period, limits, throttling, `cpu.stat`                         | Completed         |
|   4 | Memory Resource Management       | Memory limits, reclamation, memory events, OOM killer                    | Completed         |
|   5 | Container Runtime Internals      | `dockerd`, `containerd`, `containerd-shim`, `runc` and runtime flow      | Completed         |
|   6 | Image Optimization & BuildKit    | Advanced caching, BuildKit features, optimization practices              | Partially Covered |
|   7 | Environment & Configuration      | Environment variables, `ARG` vs `ENV`, runtime configuration and secrets | Pending           |
|   8 | Health Checks & Restart Policies | `HEALTHCHECK`, health status, restart policy behaviour                   | Pending           |
|   9 | Docker Security                  | Least privilege, non-root users, capabilities, secrets, image security   | Pending           |
|  10 | Docker Registry                  | Registry concepts, tagging, push/pull, authentication                    | Pending           |
|  11 | Container Troubleshooting        | Logs, inspect, resource diagnosis, networking and failure scenarios      | Partially Covered |

### 3. Kubernetes Fundamentals

|  \# | Topic                        | Subtopics                                        | Status      |
|----:|------------------------------|--------------------------------------------------|-------------|
|   1 | Kubernetes Introduction      | What Kubernetes is, why it is needed, use cases  | Not Started |
|   2 | Docker vs Kubernetes         | Container runtime versus orchestration           | Not Started |
|   3 | Kubernetes Architecture      | Cluster architecture and component interactions  | Not Started |
|   4 | Control Plane & Worker Nodes | Responsibilities and node architecture           | Not Started |
|   5 | Control Plane Components     | API Server, etcd, Scheduler, Controller Manager  | Not Started |
|   6 | Worker Node Components       | Kubelet, Kube-proxy, container runtime           | Not Started |
|   7 | Pods                         | Pod concepts, lifecycle, multi-container pods    | Not Started |
|   8 | ReplicaSets                  | Desired state and replica management             | Not Started |
|   9 | Deployments                  | Declarative deployment and rollout basics        | Not Started |
|  10 | Services                     | ClusterIP, NodePort, LoadBalancer                | Not Started |
|  11 | Namespaces                   | Resource organization and isolation              | Not Started |
|  12 | Labels & Selectors           | Resource grouping and selection                  | Not Started |
|  13 | Kubernetes YAML              | Manifest structure and declarative configuration | Not Started |
|  14 | kubectl                      | Essential commands and resource inspection       | Not Started |

### 4. Kubernetes Advanced

|  \# | Topic                       | Subtopics                                                    | Status      |
|----:|-----------------------------|--------------------------------------------------------------|-------------|
|   1 | ConfigMaps & Secrets        | Application configuration and sensitive values               | Not Started |
|   2 | Kubernetes Networking & DNS | Pod networking, service discovery, cluster DNS               | Not Started |
|   3 | Ingress                     | Ingress resources and controllers                            | Not Started |
|   4 | Persistent Storage          | PersistentVolumes, PersistentVolumeClaims and StorageClasses | Not Started |
|   5 | StatefulSets & DaemonSets   | Stateful and node-level workloads                            | Not Started |
|   6 | Jobs & CronJobs             | Batch and scheduled workloads                                | Not Started |
|   7 | Health Probes               | Liveness, readiness and startup probes                       | Not Started |
|   8 | Resource Management         | Requests, limits and scheduling implications                 | Not Started |
|   9 | Autoscaling                 | Horizontal Pod Autoscaler                                    | Not Started |
|  10 | Scheduling                  | Affinity, taints and tolerations                             | Not Started |
|  11 | Access Control              | RBAC and Service Accounts                                    | Not Started |
|  12 | Network Policies            | Pod traffic controls                                         | Not Started |
|  13 | Deployment Strategies       | Rolling updates and rollbacks                                | Not Started |
|  14 | Helm                        | Charts, values and releases                                  | Not Started |
|  15 | Observability               | Monitoring and logging                                       | Not Started |
|  16 | Troubleshooting             | Workload, networking, storage and cluster diagnosis          | Not Started |

### 5. Practical Implementation

#### Project 1 – Dockerized Full Stack Application

|  \# | Topic          | Subtopics                                        | Status      |
|----:|----------------|--------------------------------------------------|-------------|
|   1 | Frontend       | React application containerization               | Not Started |
|   2 | Backend        | Spring Boot application containerization         | Not Started |
|   3 | Database       | MySQL container and persistent storage           | Not Started |
|   4 | Dockerfiles    | Development and production-oriented builds       | Not Started |
|   5 | Docker Compose | Multi-service orchestration                      | Not Started |
|   6 | Reverse Proxy  | Nginx routing and frontend/backend integration   | Not Started |
|   7 | Integration    | Networking, configuration and persistent storage | Not Started |

#### Project 2 – Microservices with Docker

|  \# | Topic         | Subtopics                                         | Status      |
|----:|---------------|---------------------------------------------------|-------------|
|   1 | Services      | Multiple Spring Boot services                     | Not Started |
|   2 | API Gateway   | Gateway routing                                   | Not Started |
|   3 | Redis         | Cache service integration                         | Not Started |
|   4 | Kafka         | Broker and application integration                | Not Started |
|   5 | Communication | Inter-service communication and service discovery | Not Started |
|   6 | Compose       | Run and operate the complete stack                | Not Started |

#### Project 3 – Kubernetes Deployment

|  \# | Topic                  | Subtopics                           | Status      |
|----:|------------------------|-------------------------------------|-------------|
|   1 | Application Deployment | Deploy frontend and backend         | Not Started |
|   2 | Replicas               | Deploy and manage multiple replicas | Not Started |
|   3 | Service Exposure       | Services and Ingress                | Not Started |
|   4 | Configuration          | ConfigMaps and Secrets              | Not Started |
|   5 | Health                 | Health checks and probes            | Not Started |
|   6 | Scaling                | Scale workloads                     | Not Started |
|   7 | Rollouts               | Rolling updates and rollbacks       | Not Started |

#### Project 4 – Production Readiness

|  \# | Topic                 | Subtopics                                | Status      |
|----:|-----------------------|------------------------------------------|-------------|
|   1 | CI/CD                 | Pipeline integration                     | Not Started |
|   2 | Registry              | Container image registry                 | Not Started |
|   3 | Helm                  | Package and deploy with Helm             | Not Started |
|   4 | Observability         | Monitoring and logging                   | Not Started |
|   5 | Troubleshooting       | Production diagnosis                     | Not Started |
|   6 | Deployment Strategies | Safe deployment approaches               | Not Started |
|   7 | Failure Scenarios     | Production failure analysis and recovery | Not Started |

## Practical Exercises

Use practical applications to connect individual Docker and Kubernetes
concepts.

### Docker

1.  Build and run a Spring Boot application using a multi-stage
    Dockerfile.
2.  Inspect image layers, container configuration and runtime behaviour.
3.  Practise CPU and memory limits and diagnose resource pressure.
4.  Configure Compose networks and verify service-name communication.
5.  Configure Compose volumes and verify persistence across container
    recreation.
6.  Build a multi-service stack with Spring Boot, MySQL and Redis.
7.  Run a microservices stack with API Gateway and Kafka.

### Kubernetes

1.  Deploy the frontend and backend as workloads.
2.  Expose applications using Services and Ingress.
3.  Configure application settings and secrets.
4.  Configure persistent storage and health probes.
5.  Scale workloads and observe rolling updates.
6.  Diagnose common pod, service, networking and storage failures.

## Interview Questions

Interview preparation is integrated into every topic:

- Explain the concept in your own words.
- Describe internal behaviour and component responsibilities.
- Compare commonly confused concepts.
- Trace command execution and application/container lifecycle.
- Diagnose practical failures using logs, inspection and metrics.
- Discuss production trade-offs and design scenarios.
- Complete hands-on exercises before a topic is marked complete.

## Revision Notes

Maintain master notes for the learning track:

- `Docker_Complete_Notes.docx`
- `Docker_Interview_Revision_Notes.docx`
- `Kubernetes_Complete_Notes.docx`
- `Kubernetes_Interview_Revision_Notes.docx`

Update the relevant master notes as learning progresses. Do not create a
separate notes file for every session. Track topic completion in this
README.

## Completion Criteria

A topic is marked **Completed** only when:

1.  The concept has been taught.
2.  The learner can explain it without relying on memorized wording.
3.  Internal behaviour is understood where applicable.
4.  The learner can complete the associated exercise where applicable.
5.  Interview-level questions have been evaluated.

Status definitions:

- **Not Started** — not yet taught.
- **In Progress** — currently being learned or practised.
- **Partially Covered** — some subtopics have been covered, but the full
  topic is not complete.
- **Needs Revision** — previously taught but understanding needs
  reinforcement.
- **Completed** — understanding has been demonstrated and completion
  criteria met.

## Progress

- Overall Status: In Progress
- Docker Fundamentals: Core topics completed; Docker Compose is in
  progress.
- Docker Advanced: Namespaces, cgroups, container runtime and CPU/memory
  management completed; other advanced topics pending or partially
  covered.
- Kubernetes Fundamentals: Not Started.
- Kubernetes Advanced: Not Started.
- Practical Projects: Not Started.

### Immediate Next Steps

1.  Continue Docker Compose: learn Compose-specific volume declaration
    and service mount syntax.
2.  Cover the remaining Compose subtopics: configuration,
    dependencies/health checks, operations, profiles and practical
    integrations.
3.  Complete the remaining Docker Advanced topics.
4.  Start Kubernetes Fundamentals.
