package br.com.cadastro_fornecedores.ctr;
import java.sql.ResultSet;
import br.com.cadastro_fornecedores.dto.FornecedorDTO;
import br.com.cadastro_fornecedores.dao.FornecedorDAO;
import br.com.cadastro_fornecedores.dao.ConexaoDAO;

public class FornecedorCTR {
    FornecedorDAO fornecedorDAO = new FornecedorDAO();
    
    public FornecedorCTR(){
        
    }
    
    public String inserirFornecedor(FornecedorDTO fornecedorDTO){
        try{
            if(fornecedorDAO.inserirFornecedor(fornecedorDTO)){
                return "Fornecedor cadastrado com sucesso!";
            }
            else{
                return "Fornecedor NÃO cadastrado!";
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            return "Fornecedor NÃO cadastrado!";
        }
    }
    
    public ResultSet consultarFornecedor (FornecedorDTO fornecedorDTO, int opcao){

        ResultSet rs = null;
        
        rs = fornecedorDAO.consultarFornecedor(fornecedorDTO, opcao);
        
        return rs;
    }
    
    public String alterarFornecedor(FornecedorDTO fornecedorDTO){
        try{
            if(fornecedorDAO.alterarFornecedor(fornecedorDTO)){
                return "Fornecedor alterado com sucesso!!";
            } else {
                return "Fornecedor NÃO alterado!!";
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            return "Fornecedor NÃO alterado!!";
        }
    }
    
public String excluirFornecedor(FornecedorDTO fornecedorDTO){
        try{
            if(fornecedorDAO.excluirFornecedor(fornecedorDTO)){
                return "Fornecedor Excluído com Sucesso!";
            }
            else {
                return "Fornecedor não excluído!";
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            return "Fornecedor Não excluído!!";
        }
    }

    public void CloseDB(){
        ConexaoDAO.CloseDB();
    }
    
}
