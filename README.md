# Conversor de Arquivo TXT para XML
 
Programa em Java que lê um arquivo de texto com dados de pessoas e converte o conteúdo para o formato XML, exibindo o resultado no console.
 
## Como funciona
 
1. O programa abre o arquivo `pessoa.txt` com `BufferedReader` e `FileReader`.
2. Cada linha é dividida pela vírgula em três campos: **id**, **nome** e **idade**.
3. Linhas que não tenham exatamente três campos são ignoradas.
4. Para cada linha válida, é criado um objeto `Pessoa`, adicionado a uma lista.
5. Ao final, o programa imprime o cabeçalho XML, o elemento raiz `<pessoas>` e o XML de cada pessoa, gerado pelo método `toXML()`.
 
O arquivo é aberto dentro de um `try-with-resources`, que fecha o leitor automaticamente, e erros de leitura são tratados com `IOException`.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `Main.java` | Classe principal: lê o arquivo, cria as pessoas e imprime o XML |
| `Pessoa.java` | Entidade `Pessoa` com id, nome, idade e o método `toXML()` |
| `pessoa.txt` | Arquivo de entrada, com uma pessoa por linha |
 
## Formato do arquivo de entrada
 
Um registro por linha, com os campos separados por vírgula:
 
```
1, Ana, 25
2, Bruno, 30
3, Carla, 28
```

## Exemplo de saída
 
```xml
<?xml version="1.0" encoding="UTF-8"?>
<pessoas>
    <pessoa>
        <id>1</id>
        <nome>Ana</nome>
        <idade>25</idade>
    </pessoa>
    <pessoa>
        <id>2</id>
        <nome>Bruno</nome>
        <idade>30</idade>
    </pessoa>
    <pessoa>
        <id>3</id>
        <nome>Carla</nome>
        <idade>28</idade>
    </pessoa>
</pessoas>
```
 
## Conceitos praticados
 
- Leitura de arquivos com `BufferedReader` e `FileReader`
- `try-with-resources`
- Tratamento de exceções (`IOException`)
- Manipulação de texto com `split` e `trim`
- Conversão de texto para número com `Integer.parseInt`
- Geração de XML a partir de objetos
- Lista de objetos com `ArrayList`
