
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Loja Web</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>

        <nav class="menu">
            <a href="${pageContext.request.contextPath}/index.jsp">Início</a>
            <a class="ativo" href="${pageContext.request.contextPath}/login">Login</a>
        </nav>
    </div>
</header>

<main class="container secao">

    <div class="titulo-pagina">
        <h2>Entrar na conta</h2>
        <p>Informe seus dados para acessar a loja.</p>
    </div>

    <section class="card">

        <c:if test="${not empty erro}">
            <p class="mensagem-erro">${erro}</p>
        </c:if>

        <form action="${pageContext.request.contextPath}/login"
              method="post">

            <div class="campo">
                <label for="email">E-mail</label>
                <input type="email"
                       id="email"
                       name="email"
                       required>
            </div>

            <div class="campo">
                <label for="senha">Senha</label>
                <input type="password"
                       id="senha"
                       name="senha"
                       required>
            </div>

            <button class="btn btn-primario btn-bloco" type="submit">
                Entrar
            </button>

        </form>

    </section>

</main>

<footer>
    <div class="container">Programação para Web I</div>
</footer>

</body>
</html>
