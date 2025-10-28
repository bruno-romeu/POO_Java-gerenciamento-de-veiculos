# Sistema de Gerenciamento de Veículos

Sistema simples de gerenciamento de veículos desenvolvido em Java, utilizando conceitos de Programação Orientada a Objetos (POO) como herança, classes abstratas, encapsulamento e métodos de acesso.

## 📋 Descrição do Projeto

Este projeto foi desenvolvido como atividade avaliativa para praticar conceitos fundamentais de POO em Java. O sistema permite cadastrar e exibir informações de diferentes tipos de veículos (Carros e Motos).

## Conceitos Aplicados

* **Classes Abstratas:** Classe base `Veiculo` que não pode ser instanciada diretamente.
* **Herança:** Classes `Carro` e `Moto` herdam de `Veiculo`.
* **Encapsulamento:** Atributo privado `ano` com métodos getter e setter.
* **Polimorfismo:** Implementação do método abstrato `informacoesVeiculo()` nas subclasses.
* **Métodos Abstratos:** Obrigam as subclasses a implementar comportamentos específicos.

## Estrutura do Projeto
```
src/
├── Veiculo.java      # Classe abstrata base
├── Carro.java        # Subclasse para carros
├── Moto.java         # Subclasse para motos
└── Main.java         # Classe principal com exemplos
```

## 🔧 Classes

### Veiculo (Abstrata)

Classe base que define a estrutura comum de todos os veículos.

**Atributos:**
* `marca` (público): Marca do veículo
* `modelo` (público): Modelo do veículo
* `ano` (privado): Ano de fabricação

**Métodos:**
* `informacoesVeiculo()`: Método abstrato para retornar informações do veículo.
* `getAno()`: Retorna o ano do veículo.
* `setAno(int ano)`: Define o ano do veículo.

### Carro

Representa um carro com suas características específicas.

**Atributos adicionais:**
* `numeroPortas` (público): Número de portas do carro

**Métodos:**
* `informacoesVeiculo()`: Retorna informações completas do carro.

### Moto

Representa uma moto com suas características específicas.

**Atributos adicionais:**
* `cilindrada` (privado): Cilindrada do motor em cc

**Métodos:**
* `informacoesVeiculo()`: Retorna informações completas da moto.

## 🎓 Objetivos de Aprendizagem
* ✅ Compreender o conceito de classes abstratas

* ✅ Aplicar herança entre classes

* ✅ Utilizar encapsulamento com atributos privados

* ✅ Implementar métodos de acesso (getters e setters)

* ✅ Praticar polimorfismo através de métodos abstratos

* ✅ Entender a diferença entre atributos públicos e privados

## 📝 Requisitos da Atividade
Este projeto atende aos seguintes requisitos:

* ✅ Classe abstrata Veiculo com atributos públicos e privados

* ✅ Método abstrato informacoesVeiculo()

* ✅ Métodos getAno() e setAno()

* ✅ Classes Carro e Moto herdando de Veiculo

* ✅ Atributos específicos em cada subclasse

* ✅ Implementação do método abstrato nas subclasses

* ✅ Classe Main com exemplos funcionais


### Autor
Desenvolvido como atividade avaliativa de Programação Orientada a Objetos.

### Licença
Este projeto é de uso educacional.