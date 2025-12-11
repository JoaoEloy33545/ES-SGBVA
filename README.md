# SGBVA – Sistema de Gestão de Bilhetes de Viagens Aéreas

Sistema completo para gestão de bilhetes de voo com backend Spring Boot (Java) e aplicação Android (Kotlin).

## Estrutura do Projeto

```
SGBVA/
├── src/                        # Backend Spring Boot (Java + Maven)
│   └── main/
│       ├── java/pt/isel/sgbva/
│       │   ├── SgbvaApplication.java
│       │   ├── api/            # REST Controllers
│       │   ├── domain/         # Entidades de domínio
│       │   ├── dto/            # Data Transfer Objects
│       │   ├── repository/     # Repositórios (in-memory)
│       │   └── service/        # Serviços de negócio
│       └── resources/
│           └── application.properties
│
└── sgbva-passenger-app/        # App Android (Kotlin)
    └── src/main/
        ├── java/pt/iade/sgbva/passenger/
        │   ├── data/
        │   │   ├── api/        # Retrofit API
        │   │   ├── model/      # DTOs
        │   │   └── repository/ # Repositories
        │   └── ui/
        │       ├── home/       # Ecrã inicial
        │       ├── flights/    # UC1 - Pesquisa de voos
        │       ├── checkin/    # UC4 - Check-in
        │       ├── boarding/   # Cartão de embarque
        │       └── theme/      # Tema Jetpack Compose
        └── res/values/
            └── strings.xml     # Strings em Português
```

## Requisitos

### Backend (Spring Boot)
- **Java**: 21 ou superior
- **Maven**: 3.6+ ou superior
- **Spring Boot**: 3.3.0

### Android App
- **Android Studio**: Hedgehog (2023.1.1) ou superior
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Kotlin**: 1.9.20

## Como Executar

### 1. Backend Spring Boot

#### Usando Maven (linha de comando)

```bash
# Na pasta raiz do projeto
mvn spring-boot:run
```


#### Endpoints Disponíveis

**UC1 - Pesquisar Voos**
```
GET /api/voos?origem={origem}&destino={destino}&dataIda={yyyy-MM-dd}&numPassageiros={num}
```

**UC4 - Iniciar Check-in**
```
POST /api/checkin/iniciar
Content-Type: application/json

{
  "numReserva": "string",
  "identificacao": "string"
}
```

**UC4 - Confirmar Lugar**
```
POST /api/checkin/confirmar-lugar
Content-Type: application/json

{
  "numReserva": "string",
  "identificacao": "string",
  "idLugar": "string"
}
```

#### Exemplos de pesquisa de voos

Existem voos de teste pré-carregados para facilitar a validação manual:

- **LIS → OPO** em **2025-12-12** (ex.: voo SGB001 às 08:30 e SGB002 às 18:15).
- **LIS → MAD** em **2025-12-13** (ex.: voo SGB003 às 07:45).

Com o servidor a correr, podes testar com `curl`:

```bash
curl "http://localhost:8081/api/voos?origem=LIS&destino=OPO&dataIda=2025-12-12&numPassageiros=1"

curl "http://localhost:8081/api/voos?origem=LIS&destino=MAD&dataIda=2025-12-13&numPassageiros=1"
```

Cada chamada devolve a lista de voos disponíveis com horários e preço calculado.

### 2. Android Passenger App

#### Configuração Inicial

1. **Abra o Android Studio**

2. **Abra o projeto**: File → Open → Selecione a pasta `SGBVA`

3. **Sincronize o Gradle**:
   - Android Studio deve sincronizar automaticamente
   - Se não, clique em "Sync Project with Gradle Files" na barra de ferramentas

4. **Configure a BASE_URL** (se necessário):

   Abra `sgbva-passenger-app/src/main/java/pt/iade/sgbva/passenger/data/api/ApiConfig.kt`

   ```kotlin
   object ApiConfig {
       // Para emulador Android
       const val BASE_URL = "http://10.0.2.2:8081/"

       // Para dispositivo físico, use o IP do seu computador
       // const val BASE_URL = "http://192.168.1.100:8081/"
   }
   ```

#### Executar no Emulador

1. **Crie um dispositivo virtual** (se ainda não tiver):
   - Tools → Device Manager
   - Create Device
   - Selecione um dispositivo (ex: Pixel 5)
   - Selecione uma system image (API 34 recomendado)

2. **Execute o app**:
   - Selecione `sgbva-passenger-app` na configuração de run
   - Clique em "Run" (▶️) ou pressione Shift+F10

3. **IMPORTANTE**: Certifique-se de que o backend está em execução antes de usar o app!

## Funcionalidades Implementadas

### UC1 - Pesquisar Voos

1. Na tela inicial, toque em **"Pesquisar Voos"**
2. Preencha os campos:
   - **Origem**: `Lisboa` ou `LIS` (aceita nomes de cidades ou códigos IATA)
   - **Destino**: `Porto` ou `OPO`
   - **Data de Ida**: 12/12/2025 (selecione usando o date picker)
   - **Número de Passageiros**: `1`
3. Toque em **"Pesquisar"**
4. Visualize a lista de voos disponíveis com:
   - Código do voo
   - Origem e destino
   - Horários de partida e chegada
   - Preço total

**Nota**: O app aceita tanto nomes de cidades em Português (Lisboa, Porto, Madrid, Paris) quanto códigos IATA (LIS, OPO, MAD, PAR).

### UC4 - Check-in Online

#### Credenciais de Teste

Use uma das seguintes combinações de reserva/identificação:

| Nº Reserva | Identificação | Voo    | Rota      | Data       | Lugares Disponíveis |
|------------|---------------|--------|-----------|------------|---------------------|
| `RES001`   | `123456789`   | SGB001 | LIS → OPO | 12/12/2025 | 1A, 1B, 1C, 2A, 2B, 2C |
| `RES002`   | `987654321`   | SGB002 | LIS → OPO | 12/12/2025 | 1A, 1B, 1C, 2A, 2B, 2C |
| `RES003`   | `111222333`   | SGB003 | LIS → MAD | 13/12/2025 | 1A, 1B, 1C, 2A, 2B, 2C |

#### Passo 1: Iniciar Check-in

1. Na tela inicial, toque em **"Check-in"**
2. Insira (exemplo):
   - **Número da Reserva**: `RES001`
   - **Identificação**: `123456789`
3. Toque em **"Iniciar Check-in"**

#### Passo 2: Selecionar Lugar

1. Visualize as informações do voo
2. Veja a lista de lugares disponíveis
3. Toque no lugar desejado para selecioná-lo
4. Toque em **"Confirmar Lugar"**

#### Passo 3: Cartão de Embarque

Visualize o cartão de embarque digital com:
- Código do voo
- Origem e destino
- Horário de partida
- Lugar confirmado
- Grupo de embarque
- Horário de fecho do portão
- **QR Code** (gerado automaticamente)

## Arquitetura

### Backend (Spring Boot + Java)

- **Arquitetura em camadas**:
  - `api/`: REST Controllers
  - `domain/`: Entidades de domínio (Voo, Bilhete, Lugar, etc.)
  - `dto/`: Data Transfer Objects
  - `service/`: Lógica de negócio
  - `repository/`: Repositórios in-memory

### Android (MVVM + Kotlin)

- **Arquitetura**: MVVM (Model-View-ViewModel)
- **Camadas**:
  - `data/`: Camada de dados
    - `api/`: Retrofit service e configuração
    - `model/`: DTOs matching backend
    - `repository/`: Repositories para acesso a dados
  - `ui/`: Camada de apresentação
    - Screens (Jetpack Compose)
    - ViewModels (StateFlow)
    - Navigation

### Bibliotecas Android

- **Jetpack Compose**: UI moderna e declarativa
- **Material Design 3**: Design system
- **Retrofit + Gson**: Chamadas HTTP e serialização JSON
- **Coroutines**: Programação assíncrona
- **Navigation Compose**: Navegação entre telas
- **ViewModel + StateFlow**: Gestão de estado
- **ZXing**: Geração de QR codes

## Testes

### Backend

```bash
mvn test
```

### Android

```bash
# Testes unitários
./gradlew :sgbva-passenger-app:test

# Testes instrumentados (requer emulador/dispositivo)
./gradlew :sgbva-passenger-app:connectedAndroidTest
```

**Testes implementados**:
- `FlightSearchViewModelTest`: Validação de inputs para pesquisa de voos
- `CheckInViewModelTest`: Validação de inputs para check-in

## Build do Projeto

```bash
# Build do backend
mvn clean package

# Build do Android app
./gradlew :sgbva-passenger-app:assembleDebug
```

## Cenários de Teste

### Cenário 1: Pesquisa de Voos com Sucesso (Usando Nomes de Cidades)

1. Inicie o backend Spring Boot
2. Abra o app Android
3. Toque em **"Pesquisar Voos"**
4. Preencha:
   - **Origem**: `Lisboa`
   - **Destino**: `Porto`
   - **Data**: `12/12/2025`
   - **Passageiros**: `1`
5. Toque em **"Pesquisar"**
6. **Resultado esperado**: 2 voos exibidos (SGB001 às 08:30 e SGB002 às 18:15)

### Cenário 2: Pesquisa de Voos (Usando Códigos IATA)

1. Toque em **"Pesquisar Voos"**
2. Preencha:
   - **Origem**: `LIS`
   - **Destino**: `MAD`
   - **Data**: `13/12/2025`
   - **Passageiros**: `1`
3. Toque em **"Pesquisar"**
4. **Resultado esperado**: 1 voo exibido (SGB003 às 07:45)

### Cenário 3: Pesquisa de Voos - Validação

1. Deixe campos vazios
2. Toque em **"Pesquisar"**
3. **Resultado esperado**: Mensagem de erro "Origem é obrigatória"

### Cenário 4: Check-in Completo (Fluxo Feliz)

1. Certifique-se de que o backend está em execução
2. No app, toque em **"Check-in"**
3. Insira:
   - **Número da Reserva**: `RES001`
   - **Identificação**: `123456789`
4. Toque em **"Iniciar Check-in"**
5. **Resultado esperado**: Informações do voo SGB001 exibidas com 6 lugares disponíveis
6. Selecione o lugar **`1A`** (ou qualquer outro disponível)
7. Toque em **"Confirmar Lugar"**
8. **Resultado esperado**: Cartão de embarque exibido com:
   - Código do voo: SGB001
   - Rota: LIS → OPO
   - Lugar: 1A
   - QR Code gerado

### Cenário 5: Check-in com Reserva Inválida

1. Toque em **"Check-in"**
2. Insira:
   - **Número da Reserva**: `RES999`
   - **Identificação**: `000000000`
3. Toque em **"Iniciar Check-in"**
4. **Resultado esperado**: Mensagem "Erro ao iniciar check-in" (reserva não encontrada)

### Cenário 6: Check-in - Validação de Campos

1. Toque em **"Check-in"**
2. Deixe os campos vazios
3. Toque em **"Iniciar Check-in"**
4. **Resultado esperado**: Mensagem de erro apropriada

## Troubleshooting

### Backend não inicia

- Verifique se tem Java 21 instalado: `java -version`
- Verifique se a porta 8081 está disponível
- Se necessário, altere a porta em `application.properties`:
  ```properties
  server.port=8082
  ```
  E atualize a `BASE_URL` no Android app

### App não conecta ao backend

- **Emulador**: Use `http://10.0.2.2:8081/`
- **Dispositivo físico**: Use o IP local do computador
- Verifique se o firewall não está bloqueando a porta 8081
- Confirme que o backend está em execução

### Erro de compilação no Android

- Sincronize o Gradle: File → Sync Project with Gradle Files
- Limpe o build: Build → Clean Project
- Rebuild: Build → Rebuild Project

## Tecnologias Utilizadas

### Backend
- Java 21
- Spring Boot 3.3.0
- Maven
- Jackson (JSON)

### Android
- Kotlin 1.9.20
- Jetpack Compose (BOM 2023.10.01)
- Material Design 3
- Retrofit 2.9.0
- Gson 2.10.1
- Navigation Compose 2.7.6
- Lifecycle (ViewModel, StateFlow) 2.7.0
- Coroutines 1.7.3
- ZXing 3.5.2 (QR Code)

## Autores

João Eloy 33545