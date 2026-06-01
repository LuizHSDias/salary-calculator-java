# 💰 Cálculo de Salário Líquido em Java

Este projeto foi desenvolvido com o objetivo de demonstrar duas abordagens para resolver o mesmo problema: o cálculo do salário líquido de um funcionário a partir do salário bruto.

O projeto apresenta uma evolução da solução, saindo de uma implementação procedural para uma implementação utilizando conceitos de Orientação a Objetos (OO) e separação de responsabilidades.

---

## 📋 Problema

O programa recebe:

- Nome do funcionário
- Salário bruto

E calcula:

- Imposto (20%)
- Previdência (10%)
- Salário líquido

### Fórmula

```text
Salário Líquido = Salário Bruto - Imposto - Previdência
```

Onde:

```text
Imposto = 20% do salário bruto
Previdência = 10% do salário bruto
```

---

## 📁 Estrutura do Projeto

```text
JAVA-SPRING
│
├── oop
│   ├── app
│   │   └── Programa.java
│   │
│   ├── entities
│   │   └── Employee.java
│   │
│   └── services
│       ├── PensionService.java
│       ├── SalaryService.java
│       └── TaxaService.java
│
└── procedural
    └── Exemplo.java
```

---

# 🔹 Implementação Procedural

Arquivo:

```text
procedural/Exemplo.java
```

Nesta versão toda a lógica é implementada diretamente no método `main`.

### Características

- Simples
- Fácil de entender para iniciantes
- Poucas classes

### Exemplo do cálculo

```java
Double imposto = salarioAtual * 0.20;
Double previdencia = salarioAtual * 0.10;
Double salarioReal = salarioAtual - (imposto + previdencia);
```

### Limitações

- Baixa reutilização de código
- Difícil manutenção em sistemas maiores
- Forte acoplamento

---

# 🔹 Implementação Orientada a Objetos

Pasta:

```text
oop/
```

Nesta versão o sistema foi dividido em entidades e serviços, seguindo boas práticas de desenvolvimento orientado a objetos.

## Classe Employee

Representa um funcionário.

```java
private String name;
private double grossSalary;
```

Responsável por armazenar os dados do funcionário.

---

## Classe TaxaService

Responsável pelo cálculo do imposto.

```java
public double taxa(double amount){
    return amount * 0.2;
}
```

---

## Classe PensionService

Responsável pelo cálculo da previdência.

```java
public double discount(double amount){
    return amount * 0.1;
}
```

---

## Classe SalaryService

Responsável por calcular o salário líquido utilizando os demais serviços.

```java
public double netSalary(Employee employee) {
    return employee.getGrossSalary()
           - taxaService.taxa(employee.getGrossSalary())
           - pensionService.discount(employee.getGrossSalary());
}
```

---

## Classe Programa

Classe principal responsável pela interação com o usuário.

```java
Employee employee = new Employee(name, grossSalary);

SalaryService salaryService = new SalaryService();

double netSalary = salaryService.netSalary(employee);
```

---

# 📊 Comparação das Abordagens

| Critério | Procedural | Orientação a Objetos |
|-----------|------------|----------------------|
| Organização | ⭐⭐ | ⭐⭐⭐⭐⭐ |
| Reutilização | ⭐⭐ | ⭐⭐⭐⭐⭐ |
| Manutenção | ⭐⭐ | ⭐⭐⭐⭐⭐ |
| Escalabilidade | ⭐⭐ | ⭐⭐⭐⭐⭐ |
| Separação de Responsabilidades | ❌ | ✅ |

---

# 🎯 Conceitos Aplicados

- Programação Procedural
- Programação Orientada a Objetos
- Encapsulamento
- Classes e Objetos
- Camada de Serviços (Service Layer)
- Separação de Responsabilidades
- Reutilização de Código

---

# 🚀 Como Executar

### Compilar

```bash
javac *.java
```

### Executar

Versão procedural:

```bash
java Exemplo
```

Versão orientada a objetos:

```bash
java app.Programa
```

---

# 👨‍💻 Autor

**Luiz Henrique**

Estudante de Engenharia de Computação no CEFET-MG.

---