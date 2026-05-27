# AgroSat 🛰️🌱
### Monitoramento Agrícola com Dados Satelitais

**Global Solution 2026 — FIAP | Kotlin Android Developer**

---

## 📋 Sobre o Projeto

O **AgroSat** é um aplicativo Android desenvolvido em Kotlin e Jetpack Compose para monitoramento agrícola utilizando dados de satélites como o **Sentinel-2** (ESA) e **Landsat-9** (NASA/USGS).

A solução conecta a economia espacial com o agronegócio brasileiro, permitindo que produtores rurais acompanhem em tempo real os índices de saúde de suas lavouras com base em imagens orbitais.

---

## 🎯 Problema Resolvido

Produtores rurais enfrentam dificuldades para monitorar grandes extensões de terra com eficiência. Visitas presenciais são caras, lentas e impossíveis em larga escala. Com dados satelitais, é possível:

- Detectar **estresse hídrico** antes que cause perdas
- Identificar **anomalias na vegetação** (pragas, doenças)
- Otimizar o **uso de irrigação e fertilizantes**
- Tomar decisões baseadas em dados científicos reais

---

## 🖥️ Telas do Aplicativo

### Tela 1 — Home
Tela de boas-vindas com identidade visual do AgroSat.
- Nome da solução e descrição
- Indicadores de funcionalidades (Satélite, NDVI, Alertas)
- Botão para acessar a plataforma

### Tela 2 — Dashboard
Visão geral da plataforma.
- Status dos satélites (Sentinel-2 e Landsat-9)
- Cards de métricas: propriedades, alertas ativos, NDVI médio
- Lista resumida de NDVI por propriedade
- Navegação para Propriedades e Alertas

### Tela 3 — Propriedades
Lista de todas as propriedades monitoradas.
- **Filtros**: Todas / Normal / Alerta / Crítico
- Cards com: nome, localização, cultura, área, NDVI, status
- Navegação para detalhe de cada propriedade

### Tela 4 — Detalhe da Propriedade
Dados satelitais completos de uma propriedade.
- NDVI com indicador colorido (verde/laranja/vermelho)
- Umidade do solo, temperatura e cobertura de nuvens
- Data e fonte da última passagem de satélite
- Recomendações baseadas nos dados

### Tela 5 — Alertas
Central de alertas gerados pela análise satelital.
- Lista com severidade (Alta/Média/Baixa)
- Descrição detalhada de cada alerta
- **Interação**: marcar alerta como lido individualmente ou todos de uma vez
- Badge com contador de não lidos

---

## 🗺️ Fluxo de Navegação

```
HomeScreen
    └─→ DashboardScreen
            ├─→ PropertiesScreen
            │       └─→ PropertyDetailScreen
            └─→ AlertsScreen
```

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão | Uso |
|---|---|---|
| Kotlin | 1.9.22 | Linguagem principal |
| Jetpack Compose | BOM 2024.02.00 | Interface declarativa |
| Navigation Compose | 2.7.6 | Navegação entre telas |
| Material3 | via BOM | Componentes visuais |
| Material Icons Extended | 1.6.2 | Ícones |
| Android SDK | 34 | Compilação |

---

## 📊 Dados Satelitais Simulados

O app utiliza dados mockados que simulam retornos reais de APIs satelitais:

- **NDVI** (Normalized Difference Vegetation Index): -1.0 a 1.0
  - > 0.6 → Vegetação saudável 🟢
  - 0.3 – 0.6 → Vegetação moderada 🟡
  - < 0.3 → Vegetação crítica 🔴
- **Umidade do Solo**: 0–100%
- **Temperatura**: ºC
- **Cobertura de Nuvens**: 0–100%

---

## 🏗️ Estrutura do Projeto

```
app/src/main/java/luamrfernandes/com/github/agrosat/
├── MainActivity.kt
├── AppNavigation.kt
├── model/
│   ├── Property.kt
│   ├── SatelliteData.kt
│   └── Alert.kt
├── data/
│   └── MockDataRepository.kt
├── screens/
│   ├── HomeScreen.kt
│   ├── DashboardScreen.kt
│   ├── PropertiesScreen.kt
│   ├── PropertyDetailScreen.kt
│   └── AlertsScreen.kt
└── ui/theme/
    ├── Color.kt
    ├── Theme.kt
    └── Type.kt
```

---

## ✅ Requisitos Atendidos

| Requisito | Pontos | Status |
|---|---|---|
| Tela inicial (nome, descrição, identidade visual) | 1.0 | ✅ |
| Navigation Compose (mín. 3 telas) | 2.0 | ✅ 5 telas |
| Componentes Compose (Column, Row, Card, LazyColumn, Scaffold) | 2.0 | ✅ |
| Exibição de dados relacionados ao tema | 2.0 | ✅ |
| Interação com o usuário (filtros + marcar alertas) | 1.5 | ✅ |
| Organização e boas práticas | 1.5 | ✅ |

---

## 📡 Fontes de Referência

- [NASA Earthdata](https://www.nasa.gov)
- [ESA Sentinel-2](https://www.esa.int)
- [Disaster Charter](https://disasterscharter.org/)
- [INPE Queimadas](http://queimadas.dgi.inpe.br/)
