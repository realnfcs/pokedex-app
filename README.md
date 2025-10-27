# Pokédex App

## 📖 Descrição

Este é um aplicativo Android nativo, desenvolvido em **Java**, que funciona como uma Pokédex. O app consome dados da **PokéAPI**, uma API pública e gratuita, para exibir informações detalhadas sobre Pokémons.

O objetivo principal do projeto é demonstrar a aplicação de conceitos essenciais do desenvolvimento Android, como a comunicação com APIs REST, a persistência de dados locais e a construção de interfaces de usuário ricas e responsivas.

---

## ✨ Features

O aplicativo oferece as seguintes funcionalidades:

*   **Busca de Pokémons:** Pesquise Pokémons pelo nome ou número da Pokédex.
*   **Detalhes do Pokémon:** Visualize informações completas sobre um Pokémon, incluindo:
    *   Nome e número
    *   Imagem (artwork oficial)
    *   Tipos (ex: Fogo, Água, Elétrico)
    *   Altura e peso
*   **Favoritos:** Salve seus Pokémons preferidos para acessá-los rapidamente. Os favoritos são armazenados localmente no dispositivo usando `SharedPreferences`.
*   **Listagem de Favoritos:** Veja todos os Pokémons que você marcou como favoritos em uma tela dedicada.

---

## 🛠️ Tecnologias e Arquitetura

O projeto foi construído utilizando as seguintes tecnologias e bibliotecas:

| Tecnologia | Propósito |
| --- | --- |
| **Java** | Linguagem de programação principal. |
| **Android SDK** | Plataforma de desenvolvimento nativo para Android. |
| **Retrofit** | Cliente HTTP para realizar chamadas à PokéAPI de forma declarativa e segura. |
| **Gson** | Biblioteca para converter objetos Java em sua representação JSON e vice-versa. |
| **SharedPreferences** | API de persistência de dados para armazenar os Pokémons favoritos de forma simples (chave-valor). |
| **RecyclerView** | Componente para exibir a lista de Pokémons favoritos de forma otimizada. |
| **Arquitetura** | O código é organizado com uma separação clara de responsabilidades, incluindo: |
| | - **`services`**: Contém a interface do Retrofit para a comunicação com a API. |
| | - **`models`**: Define as classes de dados (POJOs) que representam os Pokémons. |
| | - **`utils`**: Inclui classes utilitárias, como o gerenciador de favoritos (`FavoritesPokemons`). |
| | - **`activities`**: Controlam a lógica da interface do usuário e a interação com o usuário. |

---

## 🌐 API Utilizada

O aplicativo se conecta à **PokéAPI** para obter todas as informações sobre os Pokémons.

*   **URL Base:** `https://pokeapi.co/api/v2/`
*   **Endpoint utilizado:** `pokemon/{idOrName}` para buscar um Pokémon específico.

---

## 🚀 Como Executar

1.  Clone este repositório.
2.  Abra o projeto no Android Studio.
3.  Execute o aplicativo em um emulador ou dispositivo Android físico.

Ao iniciar, você poderá buscar por um Pokémon e ver seus detalhes. Na tela de detalhes, um botão permitirá que você adicione ou remova o Pokémon da sua lista de favoritos.
