# 🎮 Loja de Games - Java Swing

## 📋 Descrição do Projeto

Este é um projeto de **Programação Orientada a Objetos** desenvolvido em Java utilizando Swing para criar uma interface gráfica de uma loja de games. O sistema permite que clientes visualizem jogos disponíveis, vejam detalhes dos produtos e realizem compras.

## 🚀 Funcionalidades

### ✨ Principais Recursos
- **Interface Gráfica Intuitiva**: Interface moderna e responsiva usando Java Swing
- **Catálogo de Jogos**: Lista completa de games disponíveis com preços e categorias
- **Sistema de Cliente**: Gerenciamento de saldo e histórico de compras
- **Detalhes dos Jogos**: Informações completas sobre cada game selecionado
- **Carrinho de Compras**: Acompanhamento das compras realizadas
- **Validações**: Verificação de saldo e classificação etária

### 🎯 Funcionalidades Específicas
- Visualização de jogos com preços e categorias
- Seleção e compra de games
- Atualização automática do saldo
- Histórico de compras
- Interface responsiva e amigável

## 🏗️ Arquitetura do Sistema

### 📁 Estrutura de Classes

#### 1. **Game.java** - Classe Principal do Jogo
```java
public class Game {
    private String nome;
    private double preco;
    private String categoria;
    private int classificacaoEtaria;
}
```

**Atributos:**
- `nome`: Nome do jogo
- `preco`: Preço em reais
- `categoria`: Gênero/categoria do jogo
- `classificacaoEtaria`: Idade mínima recomendada

**Métodos Principais:**
- Construtor com validações
- Getters e Setters com validações
- `toString()` para exibição na interface

#### 2. **Cliente.java** - Gerenciamento do Cliente
```java
public class Cliente {
    private String nome;
    private String email;
    private double saldo;
    private List<Game> gamesComprados;
}
```

**Funcionalidades:**
- Gerenciamento de saldo
- Histórico de compras
- Validação de saldo para compras
- Cálculo de total gasto

#### 3. **MinhaJanela.java** - Interface Gráfica
```java
public class MinhaJanela extends JFrame {
    // Interface principal usando Swing
}
```

**Componentes da Interface:**
- Lista de jogos disponíveis
- Painel de detalhes do jogo selecionado
- Botão de compra
- Carrinho de compras
- Informações do cliente

## 🎮 Jogos Disponíveis

O sistema inclui uma variedade de jogos populares:

| Nome do Jogo | Preço | Categoria | Classificação |
|---------------|-------|-----------|---------------|
| Minecraft | R$ 89,90 | Aventura | 10 anos |
| FIFA 24 | R$ 299,90 | Esporte | Livre |
| The Sims 4 | R$ 129,90 | Simulação | 12 anos |
| GTA V | R$ 149,90 | Ação | 18 anos |
| Fortnite | **GRATUITO** | Battle Royale | 12 anos |
| Red Dead Redemption 2 | R$ 199,90 | Ação/Aventura | 18 anos |
| Cyberpunk 2077 | R$ 249,90 | RPG | 18 anos |
| Call of Duty: Warzone | **GRATUITO** | FPS | 16 anos |
| League of Legends | **GRATUITO** | MOBA | 12 anos |
| Valorant | **GRATUITO** | FPS Tático | 12 anos |

## 🛠️ Tecnologias Utilizadas

- **Java 8+**: Linguagem de programação principal
- **Java Swing**: Framework para interface gráfica
- **POO**: Programação Orientada a Objetos
- **Collections Framework**: Listas e estruturas de dados

## 📦 Como Executar

### Pré-requisitos
- Java JDK 8 ou superior
- Compilador Java (javac)
- Terminal/Command Prompt

### Passos para Execução

1. **Compilar o Projeto:**
   ```bash
   javac *.java
   ```

2. **Executar a Aplicação:**
   ```bash
   java MinhaJanela
   ```

### Estrutura de Arquivos
```
Swing/
├── Game.java           # Classe do jogo
├── Cliente.java        # Classe do cliente
├── MinhaJanela.java    # Interface gráfica
└── README.md           # Documentação
```

## 🎯 Conceitos de POO Aplicados

### 🔒 Encapsulamento
- Atributos privados com acesso controlado
- Getters e Setters com validações
- Controle de acesso aos dados

### 🔗 Associação
- Cliente possui uma lista de games comprados (1:N)
- Relacionamento entre classes bem definido

### ✅ Validações
- Verificação de saldo para compras
- Validação de preços e classificações etárias
- Controle de dados nulos ou vazios

### 🎨 Polimorfismo
- Uso de interfaces Swing
- Método `toString()` sobrescrito
- Tratamento genérico de componentes

## 🚧 Melhorias Futuras

### 🔮 Funcionalidades Planejadas
- [ ] Sistema de login e cadastro
- [ ] Banco de dados para persistência
- [ ] Sistema de avaliações e comentários
- [ ] Filtros por categoria e preço
- [ ] Sistema de promoções e descontos
- [ ] Histórico de compras detalhado
- [ ] Exportação de relatórios

### 🎨 Melhorias de Interface
- [ ] Temas personalizáveis
- [ ] Responsividade para diferentes resoluções
- [ ] Animações e transições
- [ ] Ícones e imagens dos jogos

## 👨‍💻 Desenvolvimento

### 📝 Padrões de Código
- Nomenclatura clara e descritiva
- Comentários explicativos
- Estrutura organizada e legível
- Tratamento de erros adequado

### 🧪 Testes
- Validação de funcionalidades
- Teste de interface gráfica
- Verificação de cálculos
- Teste de validações

## 📚 Aprendizados

Este projeto demonstra:
- **Programação Orientada a Objetos** em Java
- **Interface Gráfica** com Swing
- **Gerenciamento de Estado** da aplicação
- **Validações e Tratamento de Dados**
- **Organização de Código** e arquitetura

## 🤝 Contribuição

Para contribuir com o projeto:
1. Faça um fork do repositório
2. Crie uma branch para sua feature
3. Implemente as melhorias
4. Teste adequadamente
5. Envie um pull request

## 📄 Licença

Este projeto é desenvolvido para fins educacionais como parte do curso de **Programação Orientada a Objetos**.

---

**Desenvolvido com ❤️ usando Java e Swing**

*Projeto da Semana 3 - Quarto Período - Faculdade*
