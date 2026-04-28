package br.com.cadastro_fornecedores.ctr;

import java.sql.ResultSet;
import br.com.cadastro_fornecedores.dto.FornecedorDTO;
import br.com.cadastro_fornecedores.dto.ProdutoDTO;
import br.com.cadastro_fornecedores.dao.ProdutoDAO;
import br.com.cadastro_fornecedores.dao.ConexaoDAO;

public class ProdutoCTR {
    
    ProdutoDAO produtoDAO = new ProdutoDAO();
    
    public ProdutoCTR(){
        
    }
    
    public String inserirProduto(ProdutoDTO produtoDTO, FornecedorDTO fornecedorDTO){
        try{
            if(produtoDAO.inserirProduto(produtoDTO, fornecedorDTO))
                return "Produto Cadastrado com sucesso!";
            else
                return "Produto Não Cadastrado!";
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return "produto Não Cadastrado";
        }
    }
    
    public String alterarProduto(ProdutoDTO produtoDTO, FornecedorDTO fornecedorDTO){
        try{
            if(produtoDAO.alterarProduto(produtoDTO, fornecedorDTO))
                return "Produto Alterado com sucesso!";
            else
                return "Produto Não Alterado!";
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return "produto Não Alterado";
        }
    }
    
    public String excluirProduto(ProdutoDTO produtoDTO){
        try{
            if(produtoDAO.excluirProduto(produtoDTO))
                return "Produto Excluido com sucesso!";
            else
                return "Produto Não Excluido!";
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return "produto Não Excluido";
        }
    }
    
    public ResultSet consultarProduto(ProdutoDTO produtoDTO,int opcao){
        ResultSet rs = null;
        rs = produtoDAO.consultarProduto(produtoDTO, opcao);
        return rs;
    }
    
    public void CloseDB(){
        ConexaoDAO.CloseDB();
    }
}
