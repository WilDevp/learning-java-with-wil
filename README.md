# ☕ Learning Java with Wil

> Repositorio de ejemplos prácticos de Java organizados por niveles de dificultad.
>
> **Blog:** [wilmargarcia.dev](https://www.wilmargarcia.dev)

---

## 📚 Sobre este proyecto

Este repositorio contiene el código fuente de los ejemplos presentados en mi blog, organizados de manera escalable para facilitar el aprendizaje progresivo de Java.

### ✨ Características

- 🎯 **Organizado por niveles**: Básico, Intermedio y Avanzado
- 📦 **Ejemplos autocontenidos**: Cada ejemplo puede ejecutarse independientemente
- 💡 **Código comentado**: Explicaciones claras en español
- 🚀 **Escalable**: Arquitectura preparada para agregar más ejemplos

---

## 🗂️ Estructura del Proyecto

```
learning-java-with-wil/
├── src/
│   └── dev/
│       └── wilmargarcia/
│           ├── Main.java                     # Punto de entrada general
│           │
│           ├── basic/                        # Nivel Básico
│           │   └── banking/                  # Sistema Bancario (POO)
│           │       ├── model/                # Clases del dominio
│           │       ├── interfaces/           # Contratos
│           │       ├── enums/                # Valores fijos
│           │       └── demo/                 # App de demostración
│           │
│           ├── intermediate/                 # Nivel Intermedio (próximamente)
│           │
│           └── advanced/                     # Nivel Avanzado (próximamente)
│
└── README.md
```

---

## 🚀 Cómo ejecutar

### Requisitos previos

- **Java JDK 17 o superior** (recomendado JDK 21)
- Terminal o línea de comandos

Para verificar tu versión de Java:
```bash
java -version
```

Si no tienes Java instalado, descárgalo desde:
- [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
- [OpenJDK](https://adoptium.net/)

### Compilar el proyecto

```bash
# Desde la raíz del proyecto
javac -d out $(find src -name "*.java")
```

### Ejecutar el menú principal

```bash
java -cp out dev.wilmargarcia.Main
```

### Ejecutar directamente un ejemplo específico

```bash
# Ejemplo: Sistema Bancario
java -cp out dev.wilmargarcia.basic.banking.demo.BancoDemoApp
```

---

## 📘 Ejemplos Disponibles

### 🟢 Nivel Básico

#### 1. Sistema Bancario - POO Completo

**Blog Post:** [Pensando como Java: POO con un ejemplo bancario](https://www.wilmargarcia.dev/blog/thinking-like-java-oop-with-a-banking-example)

**Conceptos cubiertos:**
- ✅ Clases y Objetos
- ✅ Constructores
- ✅ Encapsulación (private, getters/setters)
- ✅ Herencia (extends)
- ✅ Polimorfismo (@Override)
- ✅ Interfaces (implements)
- ✅ Clases Abstractas
- ✅ Enums (valores fijos)
- ✅ Generics (List<T>)

**Clases principales:**
- `Customer` - Represents a bank customer
- `BankAccount` - Base class (encapsulation)
- `SavingsAccount` - Inherits from BankAccount (with interest)
- `CheckingAccount` - Inherits from BankAccount (with overdraft)
- `Transaction` - Abstract base class
- `Deposit` / `Withdrawal` - Polymorphism in action
- `Transferable` - Interface for transfers
- `TransactionType` - Enum with transaction types

**Ejecutar:**
```bash
java -cp out dev.wilmargarcia.basic.banking.demo.BankingSystemDemo
```

---


## 🤝 Contribuir

Este es un proyecto educativo. Si encuentras errores o tienes sugerencias:

1. Abre un **Issue** describiendo el problema o mejora
2. Si quieres contribuir con código, haz un **Pull Request**

---

## 📝 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

---

## 👨‍💻 Autor

**Wilmar García**

- 🌐 Website: [wilmargarcia.dev](https://www.wilmargarcia.dev)


---

## ⭐ ¿Te gustó?

Si este repositorio te ayudó a entender mejor Java:

- Dale una ⭐ al proyecto
- Comparte con otros que estén aprendiendo
- Visita mi blog para más contenido: [wilmargarcia.dev](https://www.wilmargarcia.dev)

---

**¡Happy coding!** ☕✨
