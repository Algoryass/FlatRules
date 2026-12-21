<p align="center">
  <img src="logo_circulos_completo.png" alt="FlatRules" width="220">
</p>

# FlatRules

FlatRules ayuda a las personas que viven en un piso compartido a organizarse: normas, tareas por turnos, gastos, votaciones, incidencias y un asistente de IA.

**Proyecto final · Grupo 2 · IES El Lago**
Ilyass Boukedir · Yahia Moukhtatif · Ángels Ainhoa Salinas Tinizaray

---

## Estado actual: estructura inicial con conexión a la BBDD (versión 1)

Esta primera versión monta el backend en **Spring Boot**, lo conecta con **MySQL 8** (en Docker) y mapea las 7 tablas de la base de datos con **Spring Data JPA**, siguiendo lo visto en la **UT5 (Modelo, repositorio y acceso a datos)**:

| Lo visto en la UT5 | Dónde está en FlatRules |
| --- | --- |
| Dependencias `spring-boot-starter-data-jpa` y `mysql-connector-j` | [`backend/pom.xml`](backend/pom.xml) |
| Conexión en `application.properties` (`ddl-auto=update`, `show-sql=true`) | [`application.properties`](backend/src/main/resources/application.properties) |
| Entidades con `@Entity`, `@Table`, `@Id`, `@GeneratedValue(IDENTITY)`, `@Column` | [`model/`](backend/src/main/java/com/flatrules/model) |
| Relaciones `@ManyToOne` + `@JoinColumn` y `@OneToMany(mappedBy)` | `Usuario`, `Norma`, `Tarea`, `Gasto`, `Votacion`, `Voto` |
| Repositorios `JpaRepository` con consultas derivadas (`findByPiso`, `existsBy…`, `countBy…`) | [`repository/`](backend/src/main/java/com/flatrules/repository) |
| Consulta JPQL con `@Query` y `@Param` | `GastoRepository.totalDelPiso` |
| Arquitectura en capas Controller → Service → Repository → BBDD | [`controller/`](backend/src/main/java/com/flatrules/controller), [`service/`](backend/src/main/java/com/flatrules/service) |
| Validación con `@NotBlank`, `@Size`, `@Email` + `@Valid` y `BindingResult` | `Piso`, `Norma`, `Usuario` y sus controladores |
| Formularios Thymeleaf con `th:object`, `th:field`, `th:errors`, `#fields.hasErrors('*')` | [`templates/`](backend/src/main/resources/templates) |
| Campos `text`, `textarea`, `radio`, `hidden` | formularios de piso y norma |

---

## Mapa de la base de datos

7 tablas y 9 relaciones uno a muchos (1:N). El **piso** es el centro: casi todo se conecta con él.

![Mapa de la base de datos de FlatRules](docs/mapa-base-de-datos.png)

| Tabla | Qué guarda | Claves foráneas |
| --- | --- | --- |
| `piso` | El piso compartido | — |
| `usuario` | Cada persona con cuenta | `id_piso` → piso |
| `norma` | Reglas de convivencia | `id_piso` → piso |
| `tarea` | Tareas de la casa | `id_piso` → piso, `id_usuario` → usuario |
| `gasto` | Pagos hechos para el piso | `id_piso` → piso, `id_usuario` → usuario |
| `votacion` | Preguntas para decidir en grupo | `id_piso` → piso |
| `voto` | El sí/no de cada persona | `id_votacion` → votacion, `id_usuario` → usuario |

**Reglas de negocio** que ya se cumplen:

- **RN1** Un usuario vive en un solo piso → `usuario.id_piso` (`@ManyToOne`).
- **RN2** Email y código de invitación únicos → `UNIQUE` en la BBDD + comprobación en `PisoService`.
- **RN3** Norma, tarea, gasto y votación siempre son de un piso → FK `NOT NULL`.
- **RN4** Cada tarea se asigna a un usuario → `tarea.id_usuario`.
- **RN5** Los gastos se reparten a partes iguales → el reparto **se calcula** en `PisoDetalleService`, no se guarda.
- **RN6** Un voto por persona y votación → `UNIQUE (id_votacion, id_usuario)` + `VotoRepository.existsByVotacionAndUsuario`.
- **RN7** Contraseña cifrada → columna `password_hash` (el cifrado se añadirá con el login).

El análisis completo está en el documento *Primera versión de análisis y diseño de la base de datos* del Grupo 2.

---

## Estructura del proyecto

```
FlatRules/
├── docker-compose.yml            # MySQL 8 + phpMyAdmin
├── database/
│   ├── schema.sql                # CREATE TABLE de las 7 tablas
│   └── datos-ejemplo.sql         # Piso Gran Vía con Ilyass, Yahia y Ángels
├── docs/
│   ├── mapa-base-de-datos.png    # Diagrama E-R (también en .svg)
│   └── capturas/
└── backend/                      # Spring Boot 4 · Java 21 · Maven
    ├── pom.xml
    └── src/main/
        ├── java/com/flatrules/
        │   ├── FlatRulesApplication.java
        │   ├── model/            # @Entity: Piso, Usuario, Norma, Tarea, Gasto, Votacion, Voto
        │   ├── repository/       # JpaRepository de cada entidad
        │   ├── service/          # Reglas de negocio (@Service, @Transactional)
        │   └── controller/       # @Controller: Inicio, Piso, Norma
        └── resources/
            ├── application.properties
            ├── templates/        # Vistas Thymeleaf
            └── static/           # CSS y logo
```

---

## Cómo arrancarlo

**Requisitos:** Docker Desktop, Java 21 y Maven (o abrir `backend/` en IntelliJ).

1. **Levantar la base de datos** (desde la raíz del repositorio):

   ```bash
   docker compose up -d
   ```

   La primera vez Docker crea la BBDD `flatrules` y ejecuta `schema.sql` y `datos-ejemplo.sql`.
   phpMyAdmin queda en <http://localhost:8081> (usuario `root`, contraseña `1234`).

2. **Arrancar el backend**:

   ```bash
   cd backend
   mvn spring-boot:run
   ```

3. Abrir <http://localhost:8080>. La página de inicio cuenta las filas de cada tabla: si salen números, **la conexión con la BBDD funciona**.

> Para empezar de cero con la BBDD: `docker compose down -v` y otra vez `docker compose up -d`.

### Qué se puede hacer en esta versión

- Ver cuántas filas hay en cada tabla (comprobación de la conexión).
- Listar, crear y editar **pisos** (el código de invitación se genera solo si se deja vacío).
- Ver el detalle de un piso: compañeros, normas, tareas, gastos con el reparto calculado y votaciones con sus votos.
- Proponer, aceptar y eliminar **normas** con validación del formulario.

| Inicio | Detalle de un piso | Validación |
| --- | --- | --- |
| ![Inicio](docs/capturas/inicio.png) | ![Detalle](docs/capturas/detalle-piso.png) | ![Validación](docs/capturas/validacion.png) |

---

## Próximos pasos

- Registro e inicio de sesión con la contraseña cifrada (RN7).
- Formularios para tareas, gastos y votaciones.
- Unirse a un piso con el código de invitación.
- Frontend en React consumiendo el backend.
