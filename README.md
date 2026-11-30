
# Task

<p align="center">
  <strong>Aplicação web desenvolvida com Java, Jakarta EE e Hibernate ORM.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk" />
  <img src="https://img.shields.io/badge/Jakarta%20EE-11-blue" />
  <img src="https://img.shields.io/badge/Hibernate-7.4.17.Final-bcae79?logo=hibernate" />
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven" />
  <img src="https://img.shields.io/badge/License-Not%20Specified-lightgrey" />
</p>

---

## 📖 Sobre o projeto

O **Task** é um projeto de aplicação web desenvolvido utilizando o ecossistema Java Enterprise.

A aplicação utiliza Jakarta EE como plataforma de desenvolvimento, Hibernate ORM para mapeamento objeto-relacional e Apache Maven para gerenciamento de dependências e automação do processo de compilação.

O projeto é estruturado para ser empacotado no formato WAR (*Web Application Archive*) e implantado em um servidor de aplicação compatível com Jakarta EE 11.

### Objetivos técnicos

- Desenvolver uma aplicação web utilizando Java.
- Utilizar as especificações da plataforma Jakarta EE.
- Integrar o Hibernate ORM para persistência de dados.
- Organizar o gerenciamento de dependências com Maven.
- Permitir a implantação em servidores de aplicação compatíveis.

## 🚀 Tecnologias utilizadas

| Tecnologia | Versão | Finalidade |
|---|---|---|
| Java | 21 | Linguagem de programação |
| Jakarta EE | 11.0.0 | Plataforma empresarial |
| Hibernate ORM | 7.4.17.Final | Mapeamento objeto-relacional |
| Apache Maven | 3.x | Gerenciamento e build |
| Maven Compiler Plugin | 3.15.0 | Compilação Java |
| Maven WAR Plugin | 3.4.0 | Empacotamento WAR |
| GlassFish | 8 | Servidor de aplicação indicado |

### Principais componentes

**Java 21**

Utilizado como linguagem e plataforma de desenvolvimento, aproveitando os recursos da versão 21 do JDK.

**Jakarta EE 11**

Fornece as APIs e especificações necessárias para o desenvolvimento de aplicações corporativas Java.

A dependência `jakarta.jakartaee-api` é declarada com escopo `provided`, pois suas implementações são fornecidas pelo servidor de aplicação.

**Hibernate ORM**

Responsável pelo mapeamento objeto-relacional (ORM), permitindo trabalhar com objetos Java e persistência em bancos de dados relacionais.

**Apache Maven**

Responsável pelo gerenciamento das dependências, configuração do projeto e execução do processo de build.

## 📋 Pré-requisitos

Para executar e desenvolver o projeto, são necessários:

- JDK 21 ou superior.
- Apache Maven 3.x.
- GlassFish 8 ou servidor compatível com Jakarta EE 11.
- IDE de desenvolvimento Java (opcional).

### Verificando as instalações

Verifique a versão do Java:

```bash
java -version
```

Verifique o compilador:

```bash
javac -version
```

Verifique o Maven:

```bash
mvn -version
```

## 📥 Instalação

### 1. Clonar o repositório

```bash
git clone https://github.com/rjsilva90/task.git
```

### 2. Acessar o diretório

```bash
cd task
```

### 3. Resolver as dependências

```bash
mvn dependency:resolve
```

### 4. Compilar o projeto

```bash
mvn clean compile
```

## 🔨 Build e empacotamento

Para executar a compilação completa e gerar o pacote de implantação:

```bash
mvn clean package
```

O Maven realizará as seguintes etapas:

1. Limpeza dos arquivos gerados anteriormente.
2. Compilação dos arquivos Java.
3. Processamento dos recursos da aplicação.
4. Empacotamento da aplicação no formato WAR.

O artefato gerado estará disponível em:

```text
target/task-1.0-SNAPSHOT.war
```

### Executando a verificação completa

Para executar as fases de verificação do Maven:

```bash
mvn clean verify
```

## ▶️ Implantação

O projeto gera um arquivo WAR que pode ser implantado em um servidor de aplicação compatível com Jakarta EE 11.

### GlassFish 8

Após iniciar o servidor GlassFish, execute:

```bash
asadmin deploy target/task-1.0-SNAPSHOT.war
```

Para verificar as aplicações implantadas:

```bash
asadmin list-applications
```

Para remover a aplicação:

```bash
asadmin undeploy task-1.0-SNAPSHOT
```

> Observação: a configuração de recursos externos, como fontes de dados e conexões com banco de dados, deverá ser realizada conforme as configurações utilizadas pela aplicação.

## 📁 Estrutura do projeto

A estrutura principal identificada no repositório é:

```text
task/
│
├── src/
│   └── main/
│       ├── java/
│       ├── resources/
│       └── webapp/
│
├── .gitignore
├── pom.xml
└── README.md
```

### Descrição dos diretórios

| Diretório/Arquivo | Descrição |
|---|---|
| `src/main/java` | Código-fonte Java |
| `src/main/resources` | Arquivos de configuração e recursos |
| `src/main/webapp` | Recursos da aplicação web |
| `pom.xml` | Configuração do Maven e dependências |
| `.gitignore` | Arquivos e diretórios ignorados pelo Git |
| `README.md` | Documentação do projeto |

## ⚙️ Configuração do Maven

As principais configurações estão centralizadas no arquivo `pom.xml`.

### Identificação do projeto

| Propriedade | Valor |
|---|---|
| Group ID | `com.github.rjsilva90` |
| Artifact ID | `task` |
| Version | `1.0-SNAPSHOT` |
| Packaging | `war` |
| Java Source | `21` |
| Java Target | `21` |

### Dependências principais

**Jakarta EE API**

```xml
<dependency>
    <groupId>jakarta.platform</groupId>
    <artifactId>jakarta.jakartaee-api</artifactId>
    <version>11.0.0</version>
    <scope>provided</scope>
</dependency>
```

**Hibernate ORM**

```xml
<dependency>
    <groupId>org.hibernate.orm</groupId>
    <artifactId>hibernate-core</artifactId>
    <version>7.4.17.Final</version>
</dependency>
```

## 🧪 Testes e validação

Para executar a etapa de testes e validação do ciclo Maven:

```bash
mvn test
```

Para executar o ciclo completo de verificação:

```bash
mvn clean verify
```

## 🛠️ Desenvolvimento

### IDEs recomendadas

O projeto pode ser desenvolvido utilizando:

- IntelliJ IDEA
- Eclipse IDE
- Apache NetBeans
- Visual Studio Code com extensões Java

### Fluxo de desenvolvimento

Uma sugestão de fluxo para trabalhar no projeto:

1. Clonar o repositório.
2. Abrir o projeto na IDE.
3. Importar como projeto Maven.
4. Aguardar a resolução das dependências.
5. Implementar ou modificar os componentes necessários.
6. Executar a compilação.
7. Validar a aplicação.
8. Gerar o pacote WAR.

## 🌿 Git e versionamento

Para criar uma nova branch:

```bash
git checkout -b feature/nova-funcionalidade
```

Para adicionar as alterações:

```bash
git add .
```

Para registrar um commit:

```bash
git commit -m "feat: adiciona nova funcionalidade"
```

Para enviar as alterações:

```bash
git push origin feature/nova-funcionalidade
```

## 🤝 Contribuição

Contribuições são bem-vindas!

Para contribuir:

1. Faça um fork do projeto.
2. Crie uma branch para sua alteração.
3. Desenvolva a funcionalidade ou correção.
4. Verifique se o projeto continua compilando.
5. Envie um Pull Request descrevendo as alterações realizadas.

## 🔐 Segurança

Algumas boas práticas recomendadas:

- Não versionar senhas ou credenciais.
- Evitar armazenar informações sensíveis diretamente no código.
- Utilizar configurações externas para ambientes diferentes.
- Manter as dependências atualizadas.
- Validar os dados recebidos pela aplicação.

## 📄 Licença

Até o momento, o repositório não especifica uma licença de distribuição.

A utilização, modificação e redistribuição do código devem respeitar os direitos do autor até que uma licença seja definida.

## 👨‍💻 Autor

**rjsilva90**

- GitHub: https://github.com/rjsilva90
- Repositório: https://github.com/rjsilva90/task

---

<p align="center">
  Desenvolvido com Java e Jakarta EE.
</p>
