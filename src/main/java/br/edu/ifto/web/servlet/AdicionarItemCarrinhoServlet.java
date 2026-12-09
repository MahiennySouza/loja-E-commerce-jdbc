package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.ProdutoDAO;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Produto;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/carrinho/itens")
public class AdicionarItemCarrinhoServlet extends HttpServlet {

    private final ProdutoDAO produtoDAO = new ProdutoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Produto produto = produtoDAO.buscarProdutoPorId(id);

            if (produto == null) {
              throw new ServletException("Produto não encontrado");
            }

            HttpSession sessao = request.getSession();
            List<ItemCarrinho> carrinho = (List<ItemCarrinho>) sessao.getAttribute("carrinho");

            if (carrinho == null) {
                carrinho = new ArrayList<>();
                sessao.setAttribute("carrinho", carrinho);
            }

            boolean encontrado = false;

            for (ItemCarrinho item : carrinho) {
                if (item.getProduto().getId() == produto.getId()) {
                    item.aumentarQ();
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                ItemCarrinho item = new ItemCarrinho(produto, 1);
                carrinho.add(item);
            }
            response.sendRedirect(request.getContextPath() + "/produtos");
        } catch (SQLException e) {
            throw new ServletException("Erro ao buscar produto", e);
        }
    }



    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String identificador = request.getParameter("id");

            int id = Integer.parseInt(identificador);
            HttpSession sessao = request.getSession(false);

            if (sessao != null) {
                List<ItemCarrinho> carrinho = (List<ItemCarrinho>) sessao.getAttribute("carrinho");

                if (carrinho != null) {
                    carrinho.removeIf(item -> item.getProduto().getId() == id);
                }
            }
    }
}
