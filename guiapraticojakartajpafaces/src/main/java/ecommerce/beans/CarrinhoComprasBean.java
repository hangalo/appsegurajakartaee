package ecommerce.beans;

import ecommerce.entidades.Artigo;
import ecommerce.entidades.Cliente;
import ecommerce.entidades.ItemPedido;
import ecommerce.entidades.Pedido;
import ecommerce.service.ItemPedidoService;
import ecommerce.service.PedidoService;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

@Named(value = "carrinhoComprasBean")
@SessionScoped
public class CarrinhoComprasBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    PedidoService pedidoService;

    @Inject
    ItemPedidoService itemPedidoService;

    @Inject
    PedidoBean pedidoBean;

    private List<ItemPedido> carrinho = new ArrayList<>();

    public List<ItemPedido> getCarrinho() {
        return carrinho;
    }

    public void setCarrinho(List<ItemPedido> carrinho) {
        this.carrinho = carrinho;
    }

    private boolean cartChanged = false;
    @Inject
    FacesContext facesContext;

    private float total;

    @PostConstruct
    public void inti() {

    }

    public boolean isCartChanged() {
        return cartChanged;
    }

    public void setCartChanged(boolean cartChanged) {
        this.cartChanged = cartChanged;
    }

    public long totalDaInscricao() {
        long s = 0L;
        Iterator<ItemPedido> iterator = this.carrinho.iterator();
        while (iterator.hasNext()) {
            ItemPedido item = iterator.next();
            s = (long) ((double) s + (double) item.getQuantidadeArtigo() * item.getPrecoArtigo());
        }

        return s;
    }

    public long suma(Artigo artigo) {
        long s = 0;
        for (ItemPedido item : this.carrinho) {
            s += item.getQuantidadeArtigo() * item.getPrecoArtigo();
        }
        return s;
    }

    public long somaArtigosDoPedido(long valor) {
        long s = 0L;
        Iterator<ItemPedido> iterator = this.carrinho.iterator();
        while (iterator.hasNext()) {
            ItemPedido it = iterator.next();
            s = (long) ((double) s + ((double) valor + (double) it.getQuantidadeArtigo() * it.getPrecoArtigo()));
        }
        return s;
    }

    public void delete(ItemPedido item) {

        if (this.carrinho != null && !this.carrinho.isEmpty()) {
            if (item != null) {
                this.carrinho.remove(item);
            }
        }

    }

    public String addicionarArtigoAoCesto(Artigo artigo) {
        int index = verificaExistenciaArtigo(artigo);
        if (index == -1) {
            this.carrinho.add(new ItemPedido(artigo.getIdArtigo(), artigo.getPrecoArtigo(), 1));

        } else {
            int quantidade = this.carrinho.get(index).getQuantidadeArtigo() + 1;
            this.carrinho.get(index).setQuantidadeArtigo(quantidade);

        }
        return null;
    }
    
    
   
   

    public String registarCompra(List<ItemPedido> item) {

        pedidoBean.registarPedido();
        //busca a ultimo pedido
        Long numeroPedido = pedidoService.ultimoPedido();
        

        //percorre o carrinho e regista cada item
        for (ItemPedido itens : item) {
            itens.setNumeroPedido(numeroPedido);
            itens.setIdArtigo(itens.getIdArtigo());
            itemPedidoService.save(itens);
        }
        carrinho.clear();

        FacesMessage info = new FacesMessage(FacesMessage.SEVERITY_INFO, "Pedido N.º" + numeroPedido + " - Dados guardados com sucesso ", "");
        facesContext.addMessage("msg", info);
        facesContext.getExternalContext().getFlash().setKeepMessages(true);

        return "concluir_pedido.xhtml?faces-redirect=true";

    }

    public void eliminarArtigoCarrinho(ItemPedido it) {
        if (this.carrinho == null) {
            return;
        }
        if (this.carrinho.isEmpty()) {
            return;
        }
        if (it == null) {
            return;
        }
        if (it.getQuantidadeArtigo() >= 1) {
            it.decrementaQuantidade();
        } else if (it.getQuantidadeArtigo() == 0) {

            eliminar(it);

        }
    }

    public void eliminar(ItemPedido it) {
        carrinho.remove(verificaExistenciaItem(it));
    }

    public int verificaExistenciaItem(ItemPedido it) {
        int retorno = -1;
        for (int i = 0; i < this.carrinho.size(); i++) {
            if (it.getIdArtigo().equals(this.carrinho.get(i).getIdArtigo())) {
                retorno = i;
                break;
            }

        }
        return retorno;
    }

      
    private int verificaExistenciaArtigo(Artigo artigo) {
        for (int i = 0; i < this.carrinho.size(); i++) {
            if (Objects.equals(this.carrinho.get(i).getIdArtigo(), artigo.getIdArtigo())) {
                return i;
            }
        }
        return -1;

    }

  
    public int getQuantidateArtigos(Artigo artigo) {
        ItemPedido item;
        int quantidadeActual = 0;
        if (artigo == null) {
            return quantidadeActual;
        }
        List<ItemPedido> results = this.getItems();
        Iterator<ItemPedido> iterator = results.iterator();
        do {
            if (!iterator.hasNext()) {
                return quantidadeActual;
            }
        } while (!Objects.equals((item = iterator.next()).getIdArtigo(), artigo.getIdArtigo()));
        quantidadeActual = item.getQuantidadeArtigo();
        return quantidadeActual;
    }

    public synchronized List<ItemPedido> getItems() {
        ArrayList<ItemPedido> results = new ArrayList<>();
        results.addAll(this.carrinho);
        return results;
    }

    public long numeroItens() {
        long s = 0L;
        for (ItemPedido it : this.carrinho) {
            s += it.getQuantidadeArtigo();
        }
        return s;
    }

    public String actualizarQuantidade() {
        String changed = (String) FacesContext.getCurrentInstance()
                .getExternalContext().getSessionMap().get("changed");
        if ((changed != null) && changed.equals("true")) {
            setCartChanged(true);
        } else {
            setCartChanged(false);
        }
        if (isCartChanged()) {
            //   message(null, "QuantitiesUpdated");
        } else {
            //    message(null, "QuantitiesNotUpdated");
        }
        FacesContext.getCurrentInstance().getExternalContext()
                .getSessionMap().put("changed", "false");
        return (null);
    }

    public void imprimirRecibo(Long idIscricao) {
        String relatorio = "recibo_inscricao.jasper";
        HashMap parametros = new HashMap();
        Integer numeroRecibo = idIscricao.intValue();
        parametros.put("NUMERO_RECIBO", numeroRecibo);
        //     gestorImpressao.imprimirPDF(relatorio, parametros);
        // gestorImpressao.visualizarPDF(relatorio, parametros);

    }

}
