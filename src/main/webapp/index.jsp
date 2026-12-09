<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Loja Web</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<header class="topo">
    <div class="container topo-conteudo">
        <div>
            <h1>Loja Web</h1>
            <span>Programação para Web I</span>
        </div>

        <nav class="menu">
            <a class="ativo" href="${pageContext.request.contextPath}/index.jsp">
                Início
            </a>

            <c:choose>
                <c:when test="${not empty sessionScope.usuarioLogado}">
                    <a href="${pageContext.request.contextPath}/produtos">Produtos</a>
                    <a href="${pageContext.request.contextPath}/carrinho">Carrinho</a>

                  <form class="form-sair" action="${pageContext.request.contextPath}/logout" method="post">
                     <button type="submit" class="btn-sair">Sair</button>
                  </form>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/login">Entrar</a>
                </c:otherwise>
            </c:choose>
        </nav>
    </div>
</header>

<main>

    <section class="hero">
        <div class="container">

            <span class="badge">Projeto Java Web</span>

            <h2>Sua loja de equipamentos de informática</h2>

            <c:if test="${not empty sessionScope.usuarioLogado}">
                <h3>
                    Olá, <c:out value="${sessionScope.usuarioLogado.nome}"/>
                </h3>
            </c:if>

            <div class="hero-acoes">
                <c:choose>
                    <c:when test="${not empty sessionScope.usuarioLogado}">
                        <a class="btn btn-primario"
                           href="${pageContext.request.contextPath}/produtos">
                            Ver produtos
                        </a>

                        <a class="btn btn-secundario"
                           href="${pageContext.request.contextPath}/carrinho">
                            Meu carrinho
                        </a>
                    </c:when>

                    <c:otherwise>
                        <a class="btn btn-primario"
                           href="${pageContext.request.contextPath}/login">
                            Fazer login
                        </a>
                    </c:otherwise>
                </c:choose>

            </div>
        </div>
    </section>

    <section class="container secao">

        <h2>Conheça a aplicação</h2>

        <div class="cards">

            <article class="card">
                <h3>Produtos</h3>
                <p>Consulte os equipamentos disponíveis na loja.</p>
                <a href="${pageContext.request.contextPath}/produtos">
                    Ver produtos
                </a>
            </article>

            <article class="card">
                <h3>Carrinho</h3>
                <p>Adicione produtos e mantenha suas escolhas durante a sessão.</p>
                <a href="${pageContext.request.contextPath}/carrinho">
                    Ver carrinho
                </a>
            </article>

            <article class="card">
                <h3>Java Web</h3>
                <p>Aplicação desenvolvida com Servlets, JSP, PostgreSQL e sessões.</p>
            </article>

        </div>

    </section>

</main>

<footer>
    <div class="container">

        <p>Programação para Web I</p>

        <p>
            Aplicação iniciada em:
            <c:choose>
                <c:when test="${not empty applicationScope.inicioAplicacao}">
                    <fmt:formatDate
                            value="${applicationScope.inicioAplicacao}"
                            pattern="dd/MM/yyyy HH:mm:ss"/>
                </c:when>
                <c:otherwise>
                    Data não disponível
                </c:otherwise>
            </c:choose>
        </p>

        <p>
            Sessões ativas: ${applicationScope.sessoesAtivas}
        </p>

    </div>
</footer>

</body>
</html>
