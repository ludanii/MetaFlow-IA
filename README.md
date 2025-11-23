# 📊 MetaFlow IA — Relatórios Inteligentes e Recomendações Personalizadas

Este módulo implementa a camada de **Inteligência Artificial** do MetaFlow, responsável por gerar:

- Relatórios personalizados de bem-estar
- Recomendações de carreira com base em metas e habilidades
- Análises agregadas de engajamento dos usuários

A IA utiliza **Google Gemini 2.5 Flash** através de um client próprio (`IaGenerativaClient`) integrado ao backend em **Spring Boot**.

## Integrantes 👩‍💻

Luisa Danielle - RM 555292 - @ludanii

Ana Carolina de Castro Gonçalves - RM 554669 - @anacarolcg0

Michelle Pontenza - RM 557702 - @michellepotenza01

## 🚀 Funcionalidades

### ✅ **1. Relatório Personalizado de Bem-Estar**
Endpoint:  
`GET /ia/relatorio-personalizado/{usuarioId}`

Gera um resumo emocional e produtivo do usuário com base em:
- Humor médio  
- Estresse médio  
- Qualidade do sono  
- Progresso em metas  
- Habilidades em aprendizado  

A IA devolve um texto analisando padrões e sugerindo melhorias práticas.

---

### ✅ **2. Recomendações de Carreira**
Endpoint:  
`GET /ia/recomendacoes-carreira/{usuarioId}`

A IA lê:
- Objetivo profissional
- Níveis atuais e desejados de habilidades
- Metas em andamento

E retorna:
- Sugestões de cursos  
- Competências do futuro  
- Justificativas personalizadas  

---

### ✅ **3. Análise de Engajamento Global**
Endpoint:  
`GET /ia/analise-engajamento`

Utiliza dados agregados:
- Quantidade de usuários  
- Total de check-ins  
- Conclusão de metas  
- Categorias mais usadas  

Retorna insights sobre retenção, constância e oportunidades de melhoria.


## 🧩 Arquitetura do Módulo

### **1. Controller**
Arquivo: `IAController.java`  
Responsável por expor os endpoints REST.

### **2. Service**
Arquivo: `IAService.java`  
Processa dados, organiza o prompt, calcula estatísticas e integra com o cliente Gemini.

### **3. Client**
Arquivo: `IaGenerativaClient.java`  
Faz chamadas diretas ao modelo Gemini.

### **4. Integração com Banco**
Usa os repositórios:
- `UsuarioRepository`
- `CheckinRepository`
- `MetaRepository`


## 🔧 Configuração

### **Variáveis no application.properties**
gemini.api.key=YOUR_API_KEY_HERE

## ▶️ Exemplos de Uso

### **Gerar relatório personalizado**
GET http://localhost:8080/ia/relatorio-personalizado/1

### **Gerar recomendações**
GET http://localhost:8080/ia/recomendacoes-carreira/1

### **Gerar análise global**
GET http://localhost:8080/ia/analise-engajamento

## 📁 Estrutura de Pastas

controller/

└── IAController.java

service/

└── IAService.java

client/

└── IaGenerativaClient.java

## 🎬 Video

https://youtu.be/DG4uf5AdXPU