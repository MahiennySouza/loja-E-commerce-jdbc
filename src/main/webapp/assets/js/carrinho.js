document.querySelectorAll(".btn-remover").forEach(botao => {
    botao.onclick = function () {
        fetch("carrinho/itens?id=" + this.dataset.id, { method: "DELETE" })
            .then(() => location.reload());
    };
});

const limpar = document.getElementById("limparCarrinho");
if (limpar) {
    limpar.onclick = function () {
        fetch("carrinho", { method: "DELETE" }).then(() => location.reload());
    };
}
