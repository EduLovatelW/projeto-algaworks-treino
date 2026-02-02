👔 Fashion ERP - Backoffice Inventory System
Sistema de gestão de inventário focado em Business Intelligence para o setor de moda. O projeto demonstra a integração de uma arquitetura robusta em camadas com uma interface reativa e analítica.

Funcionalidades Principais:
Dashboard em Tempo Real: Gráficos de barra dinâmicos que monitoram o nível de estoque (Integração PrimeFaces Charts).

Gestão de Patrimônio: Cálculo automático do valor total de estoque utilizando Java Streams API.

Alertas Visuais: Sistema de cores preditivo (Barras vermelhas indicam necessidade crítica de reposição).

CRUD Completo: Cadastro, edição, listagem e exclusão de produtos com persistência em banco de dados.

Stack Tecnológica:
Frontend: JSF (Jakarta Server Faces) & PrimeFaces.

Business Layer: EJB 3.2 (Stateless Session Beans) & CDI.

Data Layer: JPA (Jakarta Persistence) & Hibernate.

Servidor: WildFly 39.

Banco de Dados: Oracle Database / H2.

Arquitetura do Projeto:
O projeto segue o padrão de camadas para garantir escalabilidade e manutenção:

View (XHTML): Interface rica com PrimeFaces.

Controller (Named Beans): Gerencia o estado da tela e a comunicação com o backend.

Facade (Business): Camada de serviço que encapsula as regras de negócio.

DAO (Persistence): Abstração do acesso aos dado


<img width="1312" height="561" alt="image" src="https://github.com/user-attachments/assets/8bd64bec-4540-4924-8163-a34bbb133650" />
