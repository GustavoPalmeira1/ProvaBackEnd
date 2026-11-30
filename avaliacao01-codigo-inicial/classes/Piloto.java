package classes;

public class Piloto extends Pessoa {

    private String veja;
    private Aeronave pilota;

    
    public Piloto(String nome, String cpf, String veja) {
        super(nome, cpf);
        this.veja = veja;
    }
    
    public String getVeja() {
        return veja;
    }

    public void setVeja(String veja) {
        this.veja = veja;
    }

    public Aeronave getPilota() {
        return pilota;
    }

    public void setPilota(Aeronave pilota) {
        this.pilota = pilota;
    }


    public void exibirDados() {
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Veja: " + getVeja());
        System.out.println("Aeronave: " + (getPilota() != null ? getPilota().getModelo() : "Nenhuma"));
    }

    public void cadastrarAeronave(Aeronave aeronave) {
        this.pilota = aeronave;
    }
    
}