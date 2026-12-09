package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession sessao = request.getSession(false);

        if (sessao == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Usuario usuario = (Usuario) sessao.getAttribute("usuarioLogado");

        List<ItemCarrinho> carrinho = (List<ItemCarrinho>) sessao.getAttribute("carrinho");

        if (carrinho == null || carrinho.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/carrinho");
            return;
        }

        BigDecimal total = BigDecimal.ZERO;

        for (ItemCarrinho item : carrinho) {

            BigDecimal preco = BigDecimal.valueOf(item.getProduto().getPreco());
            BigDecimal subtotal = preco.multiply(BigDecimal.valueOf(item.getQuantidade()));
            total = total.add(subtotal);
        }

        request.setAttribute("usuario", usuario);
        request.setAttribute("itens", carrinho);
        request.setAttribute("total", total);

        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
    }
}
