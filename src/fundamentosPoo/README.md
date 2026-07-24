# 🐾 Sistema de Mascotas y Vacunación — Fundamentos de POO en Java

Este repositorio contiene un proyecto práctico diseñado para ejemplificar los pilares fundamentales de la **Programación Orientada a Objetos (POO)** en Java. Simula la gestión de animales de compañía, sus dueños y la aplicación de vacunas mediante un diseño modular y desacoplado.

---

## 💡 Conceptos de POO Demostrados

1. **Abstracción y Herencia (`Animal` -> `Perro` / `Gato`):**
    * Se utiliza la clase abstracta `Animal` como plantilla base, definiendo atributos comunes (`nombre`, `edad`, `peso`, `nivelEnergia`) y un método abstracto `hacerSonido()`.
    * Las clases concretas `Perro` y `Gato` heredan de `Animal` utilizando `super(...)` para inicializar sus miembros base.

2. **Polimorfismo:**
    * **Sobrescritura de métodos (`@Override`):** Cada especie responde de manera distinta a `hacerSonido()`.
    * **Variación de lógica:** La clase `Gato` sobrescribe el método `jugar()` para consumir el doble de energía que la implementación estándar.
    * **Asignación polimórfica:** Uso de referencias de tipo `Animal` y `Vacunable` para instanciar objetos `Perro` y `Gato`.

3. **Interfaces (`Vacunable`):**
    * Define un contrato claro (`vacunar()`) para garantizar que las clases que la adopten implementen su propia lógica de vacunación sin acoplar la arquitectura.

4. **Composición / Asociación (`Dueno`):**
    * Cada instancia de `Animal` contiene una referencia a un objeto de tipo `Dueno`, modelando una relación realista entre entidades del dominio.

5. **Encapsulamiento y Validaciones:**
    * Control de visibilidad mediante atributos privados (`private`) y acceso mediante *getters*.
    * Protección del estado interno, como la restricción de valores negativos en el método de energía (`protected void gastarEnergia`).

---

## 🏗️ Estructura del Proyecto

```text
src/
└── fundamentosPoo/
    ├── Animal.java       # Clase abstracta base
    ├── Perro.java        # Subclase (Hereda de Animal e implementa Vacunable)
    ├── Gato.java         # Subclase (Hereda de Animal e implementa Vacunable)
    ├── Dueno.java        # Clase de asociación/composición
    ├── Vacunable.java    # Interfaz
    └── Main.java         # Punto de entrada y pruebas de ejecución# 🐾 Sistema de Mascotas y Vacunación — Fundamentos de POO en Java

Este repositorio contiene un proyecto práctico diseñado para ejemplificar los pilares fundamentales de la **Programación Orientada a Objetos (POO)** en Java. Simula la gestión de animales de compañía, sus dueños y la aplicación de vacunas mediante un diseño modular y desacoplado.

---

## 💡 Conceptos de POO Demostrados

1. **Abstracción y Herencia (`Animal` -> `Perro` / `Gato`):**
   * Se utiliza la clase abstracta `Animal` como plantilla base, definiendo atributos comunes (`nombre`, `edad`, `peso`, `nivelEnergia`) y un método abstracto `hacerSonido()`.
   * Las clases concretas `Perro` y `Gato` heredan de `Animal` utilizando `super(...)` para inicializar sus miembros base.

2. **Polimorfismo:**
   * **Sobrescritura de métodos (`@Override`):** Cada especie responde de manera distinta a `hacerSonido()`.
   * **Variación de lógica:** La clase `Gato` sobrescribe el método `jugar()` para consumir el doble de energía que la implementación estándar.
   * **Asignación polimórfica:** Uso de referencias de tipo `Animal` y `Vacunable` para instanciar objetos `Perro` y `Gato`.

3. **Interfaces (`Vacunable`):**
   * Define un contrato claro (`vacunar()`) para garantizar que las clases que la adopten implementen su propia lógica de vacunación sin acoplar la arquitectura.

4. **Composición / Asociación (`Dueno`):**
   * Cada instancia de `Animal` contiene una referencia a un objeto de tipo `Dueno`, modelando una relación realista entre entidades del dominio.

5. **Encapsulamiento y Validaciones:**
   * Control de visibilidad mediante atributos privados (`private`) y acceso mediante *getters*.
   * Protección del estado interno, como la restricción de valores negativos en el método de energía (`protected void gastarEnergia`).

---

## 🏗️ Estructura del Proyecto

```text
src/
└── fundamentosPoo/
    ├── Animal.java       # Clase abstracta base
    ├── Perro.java        # Subclase (Hereda de Animal e implementa Vacunable)
    ├── Gato.java         # Subclase (Hereda de Animal e implementa Vacunable)
    ├── Dueno.java        # Clase de asociación/composición
    ├── Vacunable.java    # Interfaz
    └── Main.java         # Punto de entrada y pruebas de ejecución