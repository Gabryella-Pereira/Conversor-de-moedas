💱 Conversor de Moedas em Java (Maven)

Este projeto é um Conversor de Moedas em Java, que consome a API pública da ExchangeRate API para obter as taxas de câmbio em tempo real.

O programa é executado via console e apresenta um menu interativo para o usuário escolher diferentes opções de conversão entre moedas.

🚀 Funcionalidades

Consumo da API com HttpClient, HttpRequest e HttpResponse.

Manipulação de dados JSON com a biblioteca Gson.

Conversão entre as seguintes moedas:

🇺🇸 USD → 🇦🇷 ARS (Peso argentino)

🇦🇷 ARS → 🇺🇸 USD

🇺🇸 USD → 🇧🇷 BRL (Real brasileiro)

🇧🇷 BRL → 🇺🇸 USD

🇺🇸 USD → 🇨🇴 COP (Peso colombiano)

🇨🇴 COP → 🇺🇸 USD

Exibição de valores convertidos no console.

Estrutura modular com classes separadas para API, modelo JSON e lógica de conversão.

📦 Dependências

O projeto usa a biblioteca Gson para manipular JSON.
Ela já está configurada no pom.xml:

<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>

📖 Exemplo de Uso

Ao executar, será exibido o menu:

******************************************
Seja bem vindo/a ao conversor de moeda =]
1) Dólar => Peso argentino.
2) Peso argentino => Dólar
3) Dólar => Real brasileiro.
4) Real brasileiro => Dólar.
5) Dólar => Peso colombiano.
6) Peso colombiano => Dólar.
7) Sair.
   
Escolha uma opção válida:
******************************************


Exemplo:

Digite o valor em USD: 10
Resultado: 3500.00 ARS
