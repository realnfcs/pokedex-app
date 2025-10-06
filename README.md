# practice-two

Aplicativo Android desenvolvido em **Java** que consome dados da [PokéAPI](https://pokeapi.co/) — uma API pública com informações completas sobre Pokémons.
O projeto tem como objetivo demonstrar o uso do **Retrofit2** e **GsonConverterFactory** para realizar chamadas HTTP e processar respostas no formato **JSON**, exibindo as informações dos Pokémons em uma **RecyclerView** com navegação entre telas via **Intent**.

---

## 📱 Demonstração

O app permite:

* Listar Pokémons consumindo os dados diretamente da API.
* Visualizar informações detalhadas de cada Pokémon em uma nova tela.
* Exibir imagens, nomes e características principais dos Pokémons.
* Utilizar widgets variados para compor uma interface amigável e funcional.

---

## 🧰 Tecnologias Utilizadas

| Componente               | Função                                                                  |
| ------------------------ | ----------------------------------------------------------------------- |
| **Java**                 | Linguagem principal do aplicativo                                       |
| **Android SDK**          | Desenvolvimento nativo para Android                                     |
| **Retrofit2**            | Consumo de API REST                                                     |
| **GsonConverterFactory** | Conversão automática de JSON para objetos Java                          |
| **RecyclerView**         | Exibição de lista de Pokémons                                           |
| **Intent**               | Navegação entre telas                                                   |
| **Widgets Android**      | Uso de TextView, Button, EditText, ImageView, ProgressBar, entre outros |

---

## 🧩 Principais Funcionalidades

* 🔹 **Listagem de Pokémons:**
  Exibe os Pokémons com imagem e nome utilizando uma `RecyclerView`.

* 🔹 **Detalhes do Pokémon:**
  Ao clicar em um item, o app abre uma nova `Activity` com detalhes (altura, peso, tipos, etc.) obtidos via **Intent**.

* 🔹 **Consumo da PokéAPI:**
  Usa o **Retrofit2** para acessar endpoints REST e o **GsonConverterFactory** para deserializar o JSON automaticamente.

* 🔹 **Interface rica:**
  O app utiliza pelo menos **5 widgets diferentes**: `TextView`, `ImageView`, `Button`, `EditText`, `ProgressBar`, etc.

---

## 🔗 API Utilizada

* **Nome:** PokéAPI
* **URL:** [https://pokeapi.co/](https://pokeapi.co/)
* **Formato de resposta:** JSON
* **Exemplo de endpoint:**

  ```
  https://pokeapi.co/api/v2/pokemon?limit=20
  ```

---

## 📝 Licença

Este projeto é de uso livre para fins de aprendizado e demonstração.
Sinta-se à vontade para clonar, modificar e aprimorar.
