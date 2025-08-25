package br.com.edukacode.api;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lead")
public class LeadController {

    @PostMapping("/leads")
public String criarLead(@RequestBody List<DadosCadastroLead> listaDados) {
    for (DadosCadastroLead dados : listaDados) {
        System.out.println("Lead criado com os dados: " + dados);
        // Processa cada lead, por exemplo, salvar no banco
    }
    return "Leads criados com sucesso!";
}

    @PostMapping
    public String criarLead(@RequestBody DadosCadastroLead dados){
        System.out.println("Lead criado com so dados: "+dados);
       
        return "Lead criado com sucesso!";
    }
    @GetMapping
    public void listarLead(){
        
    }
    @PutMapping
    public void atualizarLead(){
        
    }
    @DeleteMapping
    public void excluirLead(){
        
    }
}
