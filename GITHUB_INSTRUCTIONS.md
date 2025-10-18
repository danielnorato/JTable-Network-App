# PASSO A PASSO PARA PUBLICAR NO GITHUB

## 1. Crie um repositório no GitHub:

1. Acesse https://github.com
2. Clique em "New repository" (botão verde à direita)
3. Nome do repositório: JTable-Network-App
4. Descrição: "Projeto Cliente e Servidor com JTable em Java"
5. Deixe como público
6. NÃO inicialize com README, .gitignore ou licença
7. Clique em "Create repository"

## 2. Conecte seu repositório local ao remoto:

Depois de criar o repositório, execute os comandos abaixo:

```bash
git remote add origin git@github.com:danielnorato/JTable-Network-App.git
git branch -M main
git push -u origin main
```

Substitua "danielnorato" pelo seu nome de usuário do GitHub.

## 3. Verifique a conexão SSH:

Antes de fazer o push, verifique se sua chave SSH está funcionando:

```bash
ssh -T git@github.com
```

Se tudo estiver configurado corretamente, você verá uma mensagem como:
"Hi danielnorato! You've successfully authenticated, but GitHub does not provide shell access."

## 4. Envie o código:

```bash
git push -u origin main
```

Isso enviará todos os seus arquivos para o repositório no GitHub.

Pronto! Seu projeto estará disponível no GitHub.