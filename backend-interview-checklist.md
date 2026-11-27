# Java / Spring Backend Interview Preparation Checklist

A comprehensive interview-preparation map for experienced Java/Spring backend roles.

Should take 6-9 months to complete, So by June 27 start applying.

## Suggested High-Level Order

### Phase 1 — Interview Core

1. [ ] Java
2. [ ] DSA
3. [ ] SQL - P1
4. [ ] Spring Boot
5. [ ] REST / HTTP
6. [ ] JPA / Hibernate

### Phase 2 — Backend Depth

7. [ ] Java Concurrency - P3
8. [ ] DBMS - P2
9. [ ] Testing
10. [ ] Security
11. [ ] Redis / Caching
12. [ ] Kafka / Messaging
13. [ ] Docker

### Phase 3 — Architecture

14. [ ] System Design
15. [ ] Microservices
16. [ ] Networking
17. [ ] Observability
18. [ ] Cloud
19. [ ] Kubernetes

### Phase 4 — Interview Execution

20. [ ] Resume deep dive
21. [ ] Behavioral questions
22. [ ] DSA mock interviews
23. [ ] Backend mock interviews
24. [ ] System design mock interviews
25. [ ] Company-specific preparation

## Java ⭐⭐⭐⭐⭐

### Core Java

- [x] Variables and data types
- [x] Primitive vs reference types
- [x] Classes and objects
- [x] Constructors
- [ ] `this`
- [ ] `static`
- [ ] `final`
- [ ] Access modifiers
- [ ] Encapsulation
- [ ] Inheritance
- [ ] Polymorphism
- [ ] Abstraction
- [ ] Interfaces
- [ ] Abstract classes
- [ ] Composition vs inheritance
- [ ] Method overloading
- [ ] Method overriding
- [ ] `Object` class

### Strings

- [ ] String immutability
- [ ] String pool
- [ ] StringBuilder
- [ ] StringBuffer
- [ ] `==` vs `.equals()`

### Collections

- [ ] List
- [ ] ArrayList
- [ ] LinkedList
- [ ] Set
- [ ] HashSet
- [ ] LinkedHashSet
- [ ] TreeSet
- [ ] Map
- [ ] HashMap
- [ ] LinkedHashMap
- [ ] TreeMap
- [ ] Queue
- [ ] Deque
- [ ] PriorityQueue
- [ ] Internal structure
- [ ] Complexity
- [ ] Ordering
- [ ] Null behavior
- [ ] Thread safety
- [ ] Appropriate use cases

### `equals()` / `hashCode()`

- [ ] Contract
- [ ] HashMap behavior
- [ ] Mutable keys
- [ ] Custom objects as keys

### Generics

- [ ] Generic classes
- [ ] Generic methods
- [ ] Bounded types
- [ ] Wildcards
- [ ] `? extends`
- [ ] `? super`
- [ ] Type erasure

### Exceptions

- [ ] Checked exceptions
- [ ] Unchecked exceptions
- [ ] Error vs Exception
- [ ] `try/catch/finally`
- [ ] Try-with-resources
- [ ] Custom exceptions

### Functional Java

- [x] Lambda expressions
- [ ] Functional interfaces
- [ ] Predicate
- [ ] Function
- [ ] Consumer
- [ ] Supplier
- [ ] Method references
- [ ] Streams
- [ ] Intermediate operations
- [ ] Terminal operations
- [ ] Collectors
- [ ] Parallel streams
- [ ] Optional

## Java Concurrency ⭐⭐⭐⭐⭐

- [ ] Process vs thread
- [ ] Thread lifecycle
- [ ] Thread creation
- [ ] Race conditions
- [ ] Critical sections
- [ ] Thread safety
- [ ] `synchronized`
- [ ] Intrinsic locks
- [ ] `volatile`
- [ ] Atomic classes
- [ ] CAS
- [ ] `Lock`
- [ ] `ReentrantLock`
- [ ] ReadWriteLock
- [ ] StampedLock
- [ ] Deadlocks
- [ ] Starvation
- [ ] Livelock
- [ ] Thread pools
- [ ] ExecutorService
- [ ] Callable / Future
- [ ] CompletableFuture
- [ ] ConcurrentHashMap
- [ ] BlockingQueue
- [ ] Producer/consumer
- [ ] ForkJoinPool
- [ ] Java Memory Model
- [ ] Happens-before
- [ ] Visibility
- [ ] Atomicity
- [ ] Immutability

## JVM ⭐⭐⭐⭐

- [ ] JVM architecture
- [ ] Class loading
- [ ] ClassLoader
- [ ] Bytecode
- [ ] Stack
- [ ] Heap
- [ ] Metaspace
- [ ] Garbage collection
- [ ] GC roots
- [ ] Minor/major/full GC
- [ ] Generational GC
- [ ] G1 basics
- [ ] JIT
- [ ] Interpreter
- [ ] JIT compilation
- [ ] Escape analysis
- [ ] Memory leaks
- [ ] OutOfMemoryError
- [ ] StackOverflowError
- [ ] Execution Pipeline


## Spring Framework ⭐⭐⭐⭐⭐

### Spring Core

- [x] IoC
- [x] Dependency Injection
- [x] ApplicationContext
- [x] BeanFactory
- [x] Beans
- [x] Bean lifecycle
- [ ] Component scanning
- [ ] `@Component`
- [ ] `@Service`
- [ ] `@Repository`
- [ ] `@Controller`
- [ ] `@Configuration`
- [ ] `@Bean`

### Dependency Injection

- [ ] Constructor injection
- [ ] Setter injection
- [ ] Field injection
- [ ] `@Autowired`
- [ ] `@Qualifier`
- [ ] `@Primary`
- [ ] Why constructor injection is preferred

### Spring Lifecycle

- [ ] Bean creation
- [ ] Dependency injection
- [ ] Initialization
- [ ] `@PostConstruct`
- [ ] Destruction
- [ ] Singleton scope
- [ ] Prototype scope
- [ ] Request scope

### AOP

- [ ] Aspect
- [ ] Join point
- [ ] Pointcut
- [ ] Advice
- [ ] Proxy
- [ ] JDK dynamic proxy
- [ ] CGLIB
- [ ] Cross-cutting concerns


## Spring Boot Fundamentals ⭐⭐⭐⭐⭐

- [ ] Auto-configuration
- [ ] Starters
- [ ] Spring Boot configuration
- [ ] `application.properties`
- [ ] `application.yml`
- [ ] Profiles
- [ ] Configuration properties
- [ ] Actuator
- [ ] Logging
- [ ] Embedded Tomcat
- [ ] DevTools
- [ ] Environment variables

### REST / HTTP

- [ ] REST principles
- [ ] HTTP methods
- [ ] GET
- [ ] POST
- [ ] PUT
- [ ] PATCH
- [ ] DELETE
- [ ] HTTP status codes
- [ ] Headers
- [ ] Cookies
- [ ] JSON
- [ ] Content negotiation
- [ ] Idempotency
- [ ] Pagination
- [ ] Sorting
- [ ] Filtering

### Spring MVC

- [ ] DispatcherServlet
- [ ] Controllers
- [ ] Request mapping
- [ ] Request parameters
- [ ] Path variables
- [ ] Request body
- [ ] Response body
- [ ] Validation
- [ ] Exception handling
- [ ] `@ControllerAdvice`
- [ ] `@ExceptionHandler`

## Spring Data / Hibernate / JPA ⭐⭐⭐⭐⭐

### JPA

- [x] Entity
- [ ] Entity lifecycle
- [ ] Persistence context
- [ ] EntityManager
- [ ] Repository
- [ ] JPQL
- [ ] Native queries
- [ ] Lazy loading
- [ ] Eager loading
- [ ] Dirty checking
- [ ] Cascading
- [ ] Entity relationships

### Relationships

- [ ] One-to-one
- [ ] One-to-many
- [ ] Many-to-one
- [ ] Many-to-many

### Hibernate

- [ ] First-level cache
- [ ] Second-level cache
- [ ] N+1 problem
- [ ] Fetch joins
- [ ] Proxy
- [ ] LazyInitializationException
- [ ] Persistence context
- [ ] Flush
- [ ] Batch operations

### Transactions

- [ ] `@Transactional`
- [ ] Transaction boundaries
- [ ] Propagation
- [ ] Isolation
- [ ] Rollback
- [ ] Read-only transactions
- [ ] Proxy limitations

## SQL ⭐⭐⭐⭐⭐

### SQL Fundamentals

- [x] SELECT
- [x] INSERT
- [x] UPDATE
- [x] DELETE
- [x] WHERE
- [x] GROUP BY
- [x] HAVING
- [x] ORDER BY
- [x] DISTINCT
- [x] LIMIT / OFFSET

### Joins

- [x] INNER JOIN
- [x] LEFT JOIN
- [x] RIGHT JOIN
- [x] FULL JOIN
- [x] Self join
- [x] Cross join

### Advanced SQL

- [x] Subqueries
- [x] Correlated subqueries
- [x] CTE
- [x] Recursive CTE
- [ ] Window functions
- [ ] `ROW_NUMBER`
- [ ] `RANK`
- [ ] `DENSE_RANK`
- [ ] `LEAD`
- [ ] `LAG`

### Database Concepts

- [ ] Primary key
- [ ] Foreign key
- [ ] Constraints
- [ ] Normalization
- [ ] Denormalization
- [ ] Indexes
- [ ] Composite indexes
- [ ] B-tree
- [ ] Query plans
- [ ] `EXPLAIN`

## DBMS ⭐⭐⭐⭐

### Transactions

- [ ] ACID
- [ ] Atomicity
- [ ] Consistency
- [ ] Isolation
- [ ] Durability

### Isolation Levels

- [ ] Read uncommitted
- [ ] Read committed
- [ ] Repeatable read
- [ ] Serializable
- [ ] Dirty reads
- [ ] Non-repeatable reads
- [ ] Phantom reads

### Concurrency

- [ ] Locks
- [ ] Shared locks
- [ ] Exclusive locks
- [ ] Row locks
- [ ] Table locks
- [ ] Deadlocks
- [ ] MVCC

### Storage

- [ ] Pages
- [ ] Records
- [ ] Buffer pool
- [ ] Indexes
- [ ] B-trees
- [ ] Clustered / non-clustered indexes

### Database Scaling

- [ ] Replication
- [ ] Read replicas
- [ ] Sharding
- [ ] Partitioning


## System Design ⭐⭐⭐⭐⭐

### Fundamentals

- [ ] Scalability
- [ ] Availability
- [ ] Reliability
- [ ] Performance
- [ ] Latency
- [ ] Throughput
- [ ] Fault tolerance
- [ ] Consistency
- [ ] CAP theorem
- [ ] ACID vs BASE

### Architecture

- [ ] Monolith
- [ ] Modular monolith
- [ ] Microservices
- [ ] Service boundaries
- [ ] API gateway
- [ ] Load balancer
- [ ] Reverse proxy
- [ ] Service discovery

### Distributed Systems

- [ ] Synchronization
- [ ] Distributed locks
- [ ] Leader election
- [ ] Replication
- [ ] Partitioning
- [ ] Consensus basics
- [ ] Eventual consistency
- [ ] Idempotency
- [ ] Retries
- [ ] Timeouts
- [ ] Circuit breakers
- [ ] Backpressure

### Caching

- [ ] Redis
- [ ] Cache-aside
- [ ] Write-through
- [ ] Write-behind
- [ ] TTL
- [ ] Eviction
- [ ] Cache invalidation
- [ ] Cache stampede

### Messaging

- [ ] Kafka
- [ ] RabbitMQ
- [ ] Queues
- [ ] Pub/sub
- [ ] Consumer groups
- [ ] Partitions
- [ ] Ordering
- [ ] At-least-once delivery
- [ ] At-most-once delivery
- [ ] Exactly-once concepts
- [ ] Dead-letter queues

### Common Designs to Practice

- [ ] URL shortener
- [ ] Rate limiter
- [ ] Notification system
- [ ] File storage
- [ ] Chat system
- [ ] Payment system
- [ ] Order system
- [ ] Ticket booking
- [ ] News feed
- [ ] Ride sharing
- [ ] Logging system

## Microservices ⭐⭐⭐⭐⭐

- [ ] Microservice principles
- [ ] Service boundaries
- [ ] Database per service
- [ ] API gateway
- [ ] Service discovery
- [ ] Configuration management
- [ ] Inter-service communication
- [ ] REST
- [ ] gRPC basics
- [ ] Synchronous communication
- [ ] Asynchronous communication
- [ ] Distributed transactions
- [ ] Saga pattern
- [ ] Outbox pattern
- [ ] CQRS basics
- [ ] Event-driven architecture
- [ ] Retry
- [ ] Timeout
- [ ] Circuit breaker
- [ ] Bulkhead
- [ ] Idempotency
- [ ] Distributed tracing

## Security ⭐⭐⭐⭐⭐

### Web Security

- [x] Authentication
- [x] Authorization
- [ ] Sessions
- [ ] Cookies
- [ ] JWT
- [ ] OAuth 2.0
- [ ] OpenID Connect
- [ ] Access tokens
- [ ] Refresh tokens
- [ ] Password hashing
- [ ] BCrypt / Argon2
- [ ] HTTPS / TLS
- [ ] CORS
- [ ] CSRF
- [ ] XSS
- [ ] SQL injection
- [ ] SSRF
- [ ] Rate limiting

### Spring Security

- [ ] SecurityFilterChain
- [ ] Authentication
- [ ] Authorization
- [ ] UserDetails
- [ ] PasswordEncoder
- [ ] JWT authentication
- [ ] Method security
- [ ] Roles
- [ ] Authorities

## Networking ⭐⭐⭐⭐

Understand what happens when:

```text
Browser
   ↓
DNS
   ↓
TCP
   ↓
TLS
   ↓
HTTP
   ↓
Load Balancer
   ↓
Spring Boot
```

### Topics

- [ ] OSI model
- [ ] TCP/IP
- [ ] DNS
- [ ] TCP
- [ ] UDP
- [ ] TCP handshake
- [ ] TCP connection termination
- [ ] HTTP/1.1
- [ ] HTTP/2
- [ ] HTTP/3 basics
- [ ] HTTPS
- [ ] TLS
- [ ] IP
- [ ] Ports
- [ ] NAT
- [ ] Proxy
- [ ] Reverse proxy
- [ ] Load balancer
- [ ] WebSocket

---

## Operating Systems ⭐⭐⭐

- [ ] Process
- [ ] Thread
- [ ] Context switching
- [ ] Scheduling
- [ ] Virtual memory
- [ ] Paging
- [ ] Page fault
- [ ] Stack
- [ ] Heap
- [ ] Memory protection
- [ ] System calls
- [ ] File systems
- [ ] Locks
- [ ] Deadlocks
- [ ] IPC
- [ ] Kernel mode
- [ ] User mode

## Testing ⭐⭐⭐⭐

### Unit Testing

- [x] JUnit 5
- [x] Assertions
- [x] Parameterized tests
- [x] Mockito
- [x] Mock
- [x] Spy
- [x] Stub
- [x] Test isolation

### Integration Testing

- [x] Spring Boot Test
- [x] Testcontainers
- [ ] Database integration tests
- [ ] REST integration tests

### API Testing

- [ ] Postman
- [ ] REST Assured

### Testing Concepts

- [ ] Unit vs integration vs E2E
- [ ] Test pyramid
- [ ] Mocking
- [ ] Test fixtures
- [ ] Test data
- [ ] Contract testing

## Docker / Containers ⭐⭐⭐⭐

- [ ] Images
- [ ] Containers
- [ ] Dockerfile
- [ ] Layers
- [ ] Volumes
- [ ] Networks
- [ ] Ports
- [ ] Environment variables
- [ ] Multi-stage builds
- [ ] Docker Compose
- [ ] Container lifecycle
- [ ] Image registries


## Kubernetes ⭐⭐⭐

- [ ] Pod
- [ ] Deployment
- [ ] Service
- [ ] ConfigMap
- [ ] Secret
- [ ] Namespace
- [ ] Ingress
- [ ] ReplicaSet
- [ ] StatefulSet
- [ ] Health checks
- [ ] Liveness probes
- [ ] Readiness probes
- [ ] Scaling
- [ ] Rolling deployment

## 18. Cloud ⭐⭐⭐

Pick one cloud platform and understand the fundamentals.

- [ ] Compute
- [ ] Storage
- [ ] Database
- [ ] Networking
- [ ] IAM
- [ ] Load balancing
- [ ] Autoscaling
- [ ] Containers
- [ ] Serverless
- [ ] Monitoring
- [ ] Secrets / configuration

## Git ⭐⭐⭐⭐

- [ ] clone
- [ ] add
- [ ] commit
- [ ] push
- [ ] pull
- [ ] fetch
- [ ] branch
- [ ] merge
- [ ] rebase
- [ ] cherry-pick
- [ ] revert
- [ ] reset
- [ ] stash
- [ ] reflog
- [ ] `git switch`
- [ ] `git restore`
- [ ] Conflict resolution
- [ ] Recovering from mistakes


## Build Tools ⭐⭐⭐

### Maven

- [ ] `pom.xml`
- [ ] Dependencies
- [ ] Dependency scopes
- [ ] Lifecycle
- [ ] Plugins
- [ ] Profiles
- [ ] Dependency management
- [ ] Transitive dependencies

### Gradle

- [ ] `build.gradle`
- [ ] Dependencies
- [ ] Tasks
- [ ] Repositories


## Linux ⭐⭐⭐

- [ ] Filesystem
- [ ] Permissions
- [ ] Processes
- [ ] Signals
- [ ] Environment variables
- [ ] Pipes
- [ ] Redirection
- [ ] grep
- [ ] sed
- [ ] awk basics
- [ ] curl
- [ ] ssh
- [ ] ps
- [ ] top
- [ ] netstat / ss
- [ ] Logs
- [ ] systemd basics
- [ ] Shell scripting basics

## Observability ⭐⭐⭐⭐

- [ ] Logging
- [ ] Metrics
- [ ] Tracing
- [ ] SLF4J
- [ ] Logback
- [ ] Micrometer
- [ ] Prometheus
- [ ] Grafana
- [ ] OpenTelemetry
- [ ] Distributed tracing
- [ ] Correlation IDs
- [ ] Health checks

Be able to answer:

> "Your API suddenly becomes slow in production. How do you investigate?"


## 23. Behavioral / HR ⭐⭐⭐⭐⭐

Prepare stories for:

- [ ] Tell me about yourself
- [ ] Difficult technical problem
- [ ] Production incident
- [ ] Conflict with teammate
- [ ] Failure
- [ ] Mistake
- [ ] Leadership
- [ ] Ownership
- [ ] Tight deadline
- [ ] Ambiguous requirement
- [ ] Improving a system
- [ ] Debugging something difficult
- [ ] Why are you leaving?
- [ ] Why this company?
- [ ] Why backend?
- [ ] Why should we hire you?

### STAR Method

```text
Situation
    ↓
Task
    ↓
Action
    ↓
Result
```

Use real experiences wherever possible.

---

## Resume / Project Deep Dive ⭐⭐⭐⭐⭐

Anything on your resume can become an interview question.

For every project or technology, be able to answer:

- [ ] What did you build?
- [ ] Why did you build it?
- [ ] Why this technology?
- [ ] What alternatives did you consider?
- [ ] What problems occurred?
- [ ] How did you debug them?
- [ ] How did you test it?
- [ ] How would you scale it?
- [ ] What would you change?
- [ ] What was the hardest bug?
- [ ] What did you personally implement?

> **Rule:** Never put technology on your resume that you cannot discuss.

---

## Interview-Specific Skills ⭐⭐⭐⭐⭐

### DSA Interview

Practice:

- [ ] Clarifying requirements
- [ ] Thinking aloud
- [ ] Brute-force solution
- [ ] Optimization
- [ ] Complexity analysis
- [ ] Coding without IDE assistance
- [ ] Testing edge cases
- [ ] Explaining trade-offs

### System Design Interview

Use this general flow:

```text
Requirements
    ↓
Scale estimation
    ↓
API
    ↓
Data model
    ↓
High-level architecture
    ↓
Deep dive
    ↓
Bottlenecks
    ↓
Failure handling
```

### Backend Interview

Be able to explain:

```text
HTTP request
    ↓
Load balancer
    ↓
Spring
    ↓
Controller
    ↓
Service
    ↓
Transaction
    ↓
Hibernate
    ↓
Database
```

Know what happens at every layer.


# Recommended Preparation Strategy

Do **not** turn this checklist into another giant syllabus.

Use it as a gap-finding system.

```text
                 INTERVIEW
                     │
        ┌────────────┼────────────┐
        ↓            ↓            ↓
       DSA       Backend       System Design
        │            │            │
    Problems       Project      Design
        │            │            │
        ↓            ↓            ↓
    Patterns      Questions    Trade-offs
        │            │            │
        └────────────┼────────────┘
                     ↓
                Mock Interview
                     ↓
               Identify Gaps
                     ↓
             Read That Topic
                     ↓
                  Repeat
```

## The Core Principle

> **Books are references. Problems and projects are the training. Interviews expose gaps; books and documentation fill those gaps.**

If an interviewer asks about MVCC and you don't understand it → study MVCC.

If you fail a backtracking problem → study backtracking and solve more problems.

If you can't explain Spring transactions → study `@Transactional` deeply.

If you can't design a notification system → study queues, Kafka, retries and idempotency.

The goal is not to eliminate every possible knowledge gap before interviewing.

The goal is to become progressively better at:

- Solving problems
- Writing correct code
- Explaining your reasoning
- Building backend systems
- Designing systems
- Debugging production problems
- Communicating technical decisions
- Defending your experience


## Final Rule

Do not wait until this entire checklist is complete before applying.

A much better loop is:

```text
Prepare
   ↓
Apply
   ↓
Interview
   ↓
Find weaknesses
   ↓
Study weaknesses
   ↓
Practice
   ↓
Interview again
   ↓
Improve
```

**The interview itself is part of the preparation.**
