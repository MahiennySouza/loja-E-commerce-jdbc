
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Pedido Confirmado - Loja Web</title>

  <link rel="stylesheet"
        href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<header class="topo">
  <div class="container topo-conteudo">
    <h1>Loja Web</h1>

    <nav class="menu">
      <a href="${pageContext.request.contextPath}/index.jsp">Início</a>
      <a href="${pageContext.request.contextPath}/produtos">Produtos</a>
    </nav>
  </div>
</header>

<main class="container secao">

  <section class="card">

    <h2>Pedido confirmado!</h2>

    <p>Sua compra foi registrada com sucesso.</p>

    <p>
      <strong>Número do pedido:</strong>
      ${pedidoId}
    </p>

    <a class="btn btn-secundario"
       href="${pageContext.request.contextPath}/produtos">
      Continuar comprando
    </a>

  </section>

</main>

<footer>
  <div class="container">Programação para Web I</div>
</footer>

</body>
</html>
