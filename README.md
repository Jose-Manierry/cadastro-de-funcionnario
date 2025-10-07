Sistema de Cadastro de Funcionários (JavaFX + CSV)

Este projeto é um sistema simples de cadastro e gerenciamento de funcionários desenvolvido em Java, utilizando JavaFX para a interface gráfica e arquivos CSV para persistência de dados.

Tecnologias Utilizadas

Java 17+

JavaFX 17+

Scene Builder (para editar os arquivos .fxml)

CSV para armazenamento local dos dados

Como Executar o Projeto

Pré-requisitos

Antes de executar, verifique se você possui instalado:

JDK 17+
Apache Maven
Scene Builder (opcional, mas recomendado)
IDE compatível com JavaFX (IntelliJ IDEA, Eclipse ou VS Code com extensões JavaFX)

Clonar ou baixar o projeto

Baixe o projeto ou clone o repositório:

git clone https://github.com/usuario/funcionarios.git

Instalar dependências

No diretório raiz do projeto, execute:

mvn clean install


Isso garantirá que todas as bibliotecas JavaFX sejam baixadas e configuradas.

Executar o programa

Você pode rodar o projeto de duas maneiras:

Opção 1 – Via IDE (recomendada)

Abra o projeto na IntelliJ IDEA ou Eclipse, localize o arquivo:

src/main/java/org/funcionarios/Main.java


E clique em Run .

Opção 2 – Via terminal
mvn javafx:run

Funcionalidades

Cadastrar Funcionário

Nome, CPF, Cargo, Salário, Nascimento, Contrato e Endereço completo (Rua, Bairro, Cidade).

Listar Funcionários

Exibe todos os funcionários cadastrados no arquivo CSV.

Buscar Funcionário

Permite procurar um funcionário pelo CPF.

Excluir Funcionário

Remove o funcionário selecionado da lista e do arquivo CSV.

Editar Funcionário

(Opcional) Atualiza dados existentes, como salário.

Cancelar Cadastro

Fecha a tela de cadastro sem salvar alterações.
Arquivo CSV

Os dados são salvos automaticamente em:

funcionarios.csv


Formato de cada linha:

nome;cpf;cargo;salario;nascimento;contrato;rua;bairro;cidade

 Observações Importantes
Sempre use ponto como separador decimal no salário (ex: 2500.50).
O arquivo CSV é criado automaticamente se não existir.
Caso edite manualmente o arquivo CSV, mantenha o mesmo formato delimitado por ;.Autor

José Manierry
Projeto desenvolvido para a disciplina de Programação Orientada a Objetos (POO III) – UNIFAN