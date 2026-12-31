# GreenEX
<img src="https://github.com/user-attachments/assets/1646b116-0100-4d86-a87c-f60dcafe33d4" width="23%" />

**GreenEXCHANGE**
A modern and simple currency converter application featuring a clean green interface and real-time exchange rates.

##  Interface Preview

GreenEX provides a clean and intuitive interface designed to make currency conversion simple and straightforward.

### Screenshots

<p align="center">
  <img src="https://github.com/user-attachments/assets/9113597b-c6aa-41fb-94c6-a10c411590fb" width="23%" />
  <img src="https://github.com/user-attachments/assets/59e247e5-54b5-495f-b419-253918a41e68" width="23%" />
  <img src="https://github.com/user-attachments/assets/c50d1bbe-c088-401d-996d-3469dd5baa50" width="23%" />
</p>
**Interface Features**

- **Minimal Design:** Clean layout with a modern green color palette.
- **Currency Selection:** Easily select source and target currencies.
- **Quick Exchange:** Swap currencies with a single tap.
- **Amount Input:** Enter the amount you want to convert.
- **Conversion Results:** Clearly display the converted amount and exchange rate.
- **Real-Time Rates:** Access up-to-date exchange rates.

##  Design

GreenEX uses a green visual identity to create a fresh, clear, and consistent user experience.

---

**GreenX — Currency Conversion Made Simple.**


# Currency Converter (Code Overview)

An Android currency converter written in **Java** that fetches live exchange rates using **Retrofit** and **Gson**.

## Tech Stack
* **Language:** Java
* **Networking:** Retrofit 2.11.0 + Gson Converter (`open.er-api.com`)
* **Supported Currencies:** USD, EUR, DZD, GBP

## Core Components (`MainActivity.java`)
* **`ExchangeResponse`:** Data model mapping the API JSON response (`result`, `base_code`, and `rates` map).
* **`CurrencyApiService`:** Retrofit interface defining the GET endpoint `v6/latest/{base}`.
* **`getApiService()`:** Lazy-initialized Retrofit singleton pointing to `https://open.er-api.com/`.
* **Currency & Flag Mapping:** Uses two `HashMap`s (`currencyCodes` and `currencyFlags`) to link display names to ISO codes and flag emojis, updating automatically on selection or swap.
* **`convertWithRetrofit()`:** Validates user input, skips network calls when source and target currencies match, and executes asynchronous API requests via `enqueue()`. Formats the converted amount and unit rate on success, with error handling for invalid inputs and connection failures.


## Setup Requirements
1. Add dependencies to `build.gradle.kts (Module :app)`:
   ```kotlin
   implementation("com.squareup.retrofit2:retrofit:2.11.0")
   implementation("com.squareup.retrofit2:converter-gson:2.11.0")
