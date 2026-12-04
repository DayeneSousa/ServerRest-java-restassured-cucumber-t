# language: pt
@api
Funcionalidade: Consulta de usuários
  Cenário: Validar o payload da lista de usuários
    Dado a API ServeRest disponível
    Quando consulto os usuários
    Então a resposta contém uma lista de usuários válida
