# Guia Completo para Criar, Testar e Publicar o Projeto JTable

Este documento apresenta um guia passo a passo completo para criar, testar e publicar o projeto Cliente-Servidor com JTable no GitHub usando SSH.

## 1. Configuração Inicial do Ambiente

### Verificar versão do Java
```bash
java -version
javac -version
```

### Criar diretório do projeto
```bash
mkdir JTableProject
cd JTableProject
```

## 2. Estrutura de Arquivos do Projeto

### Criar estrutura de diretórios
```bash
mkdir -p src
```

### Criar arquivo ClientInfo.java
```bash
touch src/ClientInfo.java
```

### Criar arquivo ServerGUI.java
```bash
touch src/ServerGUI.java
```

### Criar arquivo ClientGUI.java
```bash
touch src/ClientGUI.java
```

## 3. Implementação do Código

### Conteúdo de src/ClientInfo.java
```java
import java.io.Serializable;

public class ClientInfo implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private String status;
    private String data;
    
    public ClientInfo(String name, String status, String data) {
        this.name = name;
        this.status = status;
        this.data = data;
    }
    
    // Getters and setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getData() {
        return data;
    }
    
    public void setData(String data) {
        this.data = data;
    }
}
```

### Conteúdo de src/ServerGUI.java
Copiar o conteúdo já implementado anteriormente.

### Conteúdo de src/ClientGUI.java
Copiar o conteúdo já implementado anteriormente.

## 4. Criação de Documentação

### Criar README.md
Documentar funcionalidades, como compilar e executar.

### Criar CRUSH.md
Comandos para build, testes e diretrizes de estilo.

## 5. Compilação e Teste Local

### Compilar o projeto
```bash
javac -d . src/*.java
```

### Executar o servidor
```bash
java ServerGUI
```

### Executar clientes
```bash
java ClientGUI
```

### Testar funcionalidades
1. Iniciar servidor
2. Conectar múltiplos clientes
3. Enviar mensagens
4. Verificar atualização da tabela
5. Desconectar clientes
6. Verificar mudança de status

## 6. Controle de Versão com Git

### Inicializar repositório
```bash
git init
```

### Configurar usuário
```bash
git config user.email "seu-email@example.com"
git config user.name "Seu Nome"
```

### Adicionar arquivos
```bash
git add .
```

### Primeiro commit
```bash
git commit -m "Implementar projeto cliente-servidor com JTable"
```

### Criar arquivo .gitignore
```bash
echo "*.class" > .gitignore
git add .gitignore
git commit -m "Adicionar .gitignore"
```

## 7. Configuração do GitHub com SSH

### Gerar chave SSH (se não existir)
```bash
ssh-keygen -t ed25519 -C "seu-email@example.com"
```

### Iniciar agente SSH
```bash
eval "$(ssh-agent -s)"
```

### Adicionar chave ao agente
```bash
ssh-add ~/.ssh/id_ed25519
```

### Copiar chave pública
```bash
cat ~/.ssh/id_ed25519.pub
```

### Adicionar chave no GitHub
1. Acessar GitHub → Settings → SSH and GPG keys
2. New SSH key
3. Colar a chave pública
4. Salvar

## 8. Publicação no GitHub

### Criar repositório no GitHub
1. Acessar GitHub
2. New repository
3. Nome: JTableNetworkApp
4. Criar repositório vazio

### Conectar repositório local ao remoto
```bash
git remote add origin git@github.com:danielnorato/JTableNetworkApp.git
```

### Enviar código para o GitHub
```bash
git push -u origin main
```

## 9. Verificação Final

### Confirmar publicação
Verificar no GitHub se todos os arquivos foram enviados corretamente.

### Testar clone (opcional)
```bash
cd ..
git clone git@github.com:danielnorato/JTableNetworkApp.git
cd JTableNetworkApp
javac -d . src/*.java
java ServerGUI
```

## 10. Manutenção Contínua

### Fluxo de trabalho diário
```bash
# Fazer alterações no código
# Adicionar arquivos modificados
git add .

# Commit das alterações
git commit -m "Descrição das alterações"

# Enviar para o GitHub
git push
```

### Criar releases (opcional)
Para versões estáveis, criar releases no GitHub com tags:
```bash
git tag -a v1.0 -m "Versão inicial"
git push origin v1.0
```

## Problemas Comuns e Soluções

### Erro de compilação
- Verificar versão do Java
- Confirmar sintaxe dos arquivos
- Certificar-se de estar no diretório correto

### Problemas de conexão
- Verificar se porta 50000 está disponível
- Confirmar que servidor está rodando antes do cliente
- Verificar firewall do sistema

### Erros no Git/GitHub
- Confirmar chave SSH adicionada corretamente
- Verificar URL do repositório remoto
- Validar permissões de acesso ao repositório

Este guia cobre todo o processo desde a criação até a publicação do projeto no GitHub usando autenticação SSH.