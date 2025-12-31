# Desafio de Modelagem e Diagramação - iPhone (2007)

Este repositório contém a resolução do desafio de Programação Orientada a Objetos (POO), focado na modelagem do componente iPhone baseado no seu lançamento histórico de 2007.

## 📌 Objetivo
Modelar as três funcionalidades principais do iPhone como interfaces independentes e implementá-las em uma classe centralizada, utilizando conceitos de:
- **Interfaces:** Para definir contratos de comportamento.
- **Encapsulamento:** Organização lógica das funções.
- **Composição de Interfaces:** O iPhone atuando como múltiplos dispositivos.

---

## 📊 Diagrama UML

```mermaid
classDiagram
    class ReprodutorMusical {
        <<interface>>
        +tocar()
        +pausar()
        +selecionarMusica(String musica)
    }

    class AparelhoTelefonico {
        <<interface>>
        +ligar(String numero)
        +atender()
        +iniciarCorreioVoz()
    }

    class NavegadorInternet {
        <<interface>>
        +exibirPagina(String url)
        +adicionarNovaAba()
        +atualizarPagina()
    }

    class iPhone {
        // Implementa todos os métodos das interfaces acima
    }

    iPhone ..|> ReprodutorMusical
    iPhone ..|> AparelhoTelefonico
    iPhone ..|> NavegadorInternet