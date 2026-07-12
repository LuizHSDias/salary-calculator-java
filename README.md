# 💰 Salary Calculator Java

> Comparação entre Programação Procedural e Programação Orientada a Objetos (OOP) utilizando Java.

![Java](https://img.shields.io/badge/Java-17-orange)
![OOP](https://img.shields.io/badge/OOP-Project-blue)
![Status](https://img.shields.io/badge/status-Concluído-brightgreen)

---

## 📖 Sobre o Projeto

Este projeto implementa um sistema simples para cálculo do salário líquido de um funcionário utilizando **duas abordagens diferentes**:

- Programação Procedural
- Programação Orientada a Objetos (OOP)

O objetivo é demonstrar como a orientação a objetos melhora a organização, reutilização e manutenção do código em comparação com uma solução procedural.

---

## 📋 Problema

O programa recebe:

- Nome do funcionário
- Salário bruto

e calcula automaticamente:

- Imposto (20%)
- Previdência (10%)
- Salário líquido

### Fórmula

```text
Salário Líquido = Salário Bruto − Imposto − Previdência
```

onde

```text
Imposto = 20% do salário bruto

Previdência = 10% do salário bruto
```

---

## 📁 Estrutura do Projeto

```text
salary-calculator-java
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
├── procedural
│   └── Exemplo.java
│
└── README.md
```

---

# 🔹 Versão Procedural

Arquivo:

```text
procedural/Exemplo.java
```

Toda a lógica do sistema fica concentrada no método `main`.

### Exemplo

```java
Double imposto = salarioAtual * 0.20;
Double previdencia = salarioAtual * 0.10;

Double salarioReal =
    salarioAtual - (imposto + previdencia);
```

### Características

✅ Simples

✅ Fácil para iniciantes

❌ Forte acoplamento

❌ Pouca reutilização

❌ Difícil manutenção

---

# 🔹 Versão Orientada a Objetos

A solução foi dividida em entidades e serviços.

## Employee

Representa o funcionário.

```java
private String name;
private double grossSalary;
```

## TaxaService

Calcula o imposto.

```java
public double taxa(double amount){
    return amount * 0.2;
}
```

## PensionService

Calcula a previdência.

```java
public double discount(double amount){
    return amount * 0.1;
}
```

## SalaryService

Responsável pelo cálculo do salário líquido.

```java
public double netSalary(Employee employee){
    return employee.getGrossSalary()
        - taxaService.taxa(employee.getGrossSalary())
        - pensionService.discount(employee.getGrossSalary());
}
```

---

## 📊 Comparação

| Procedural | OOP |
|------------|-----|
| Uma única classe | Diversas classes |
| Lógica centralizada | Responsabilidades separadas |
| Difícil manutenção | Fácil manutenção |
| Baixa reutilização | Alta reutilização |
| Forte acoplamento | Baixo acoplamento |

---

## 🎯 Conceitos Aplicados

- Programação Procedural
- Programação Orientada a Objetos
- Encapsulamento
- Service Layer
- Separação de Responsabilidades
- Reutilização de Código
- Organização em Pacotes

---

## ▶ Como Executar

### Clonar o projeto

```bash
git clone https://github.com/LuizHSDias/salary-calculator-java.git
```

### Executar a versão procedural

```bash
cd procedural

javac Exemplo.java

java Exemplo
```

### Executar a versão OOP

```bash
javac oop/app/*.java oop/entities/*.java oop/services/*.java

java oop.app.Programa
```
---

## 👨‍💻 Autor

**Luiz Henrique**

Estudante de Engenharia de Computação — CEFET-MG

### Tecnologias

- Java
- Programação Orientada a Objetos
- Service Layer
- VS Code
