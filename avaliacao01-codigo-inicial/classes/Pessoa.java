package classes;

public class Pessoa {
    
    private String nome;
    private String cpf;
   
   
   
    public Pessoa(String nome, String cpf) {
        setNome(nome);
        setCpf(cpf);
    }

    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        if (cpf.matches("\\d{3}[.]{1}\\d{3}[.]{1}\\d{3}[-]{1}\\d{2}")) {
            this.cpf = cpf;
    }   else{
       System.out.println("cpf invalido");
    };
    }
    

    public boolean procurarCpf(String cpf){
        if (getCpf().equals(cpf)){
            return true;
        } else {
            return false;
        }
    }


    
}
