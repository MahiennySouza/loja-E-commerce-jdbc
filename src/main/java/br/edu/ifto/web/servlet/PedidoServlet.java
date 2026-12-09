
package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.PedidoDAO;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/pedidos")
public class PedidoServlet extends HttpServlet {

    private final PedidoDAO pedidoDAO = new PedidoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession sessao = request.getSession(false);

        if (sessao == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Usuario usuario = (Usuario) sessao.getAttribute("usuarioLogado");

        List<ItemCarrinho> carrinho = (List<ItemCarrinho>) sessao.getAttribute("carrinho");

        if (usuario == null || carrinho == null || carrinho.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/carrinho");
            return;
        }

        try {
            int pedidoId = pedidoDAO.salvarPedido(usuario, carrinho);
            sessao.removeAttribute("carrinho");
            response.sendRedirect(request.getContextPath() + "/pedidos?pedidoId=" + pedidoId
            );

        } catch (RuntimeException e) {
            getServletContext().log("Falha no pedido", e);

            request.setAttribute("erro", "Não foi possível confirmar o pedido");

            request.setAttribute("usuario", usuario);
            request.setAttribute("itens", carrinho);

            request.setAttribute("total", carrinho.stream()
                    .map(item -> item.subTotalProduto())
                    .mapToDouble(Double::doubleValue)
                    .sum());

            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String id = request.getParameter("pedidoId");

        if (id == null) {
            response.sendRedirect(request.getContextPath() + "/produtos");
            return;
        }

        request.setAttribute("pedidoId", id);
        request.getRequestDispatcher("/WEB-INF/views/pedido_confirmado.jsp").forward(request, response);
    }
}
