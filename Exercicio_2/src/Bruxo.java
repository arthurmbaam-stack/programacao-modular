public class Bruxo {
    private String nome;
    private Integer idade;
    private double coragem;
    private double ambicao;
    private double inteligencia;
    private double lealdade;
    private String casa;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getIdade() {
        return idade;
    }
    public void setIdade(Integer idade) {
        this.idade = idade;
    }
    public double getCoragem() {
        return coragem;
    }
    public void setCoragem(double coragem) {
        this.coragem = coragem;
    }
    public double getAmbicao() {
        return ambicao;
    }
    public void setAmbicao(double ambicao) {
        this.ambicao = ambicao;
    }
    public double getInteligencia() {
        return inteligencia;
    }
    public void setInteligencia(double inteligencia) {
        this.inteligencia = inteligencia;
    }
    public double getLealdade() {
        return lealdade;
    }
    public void setLealdade(double lealdade) {
        this.lealdade = lealdade;
    }
    public String getCasa() {
        return casa;
    }
    public void setCasa(String casa) {
        this.casa = casa;
    }
    public Bruxo(){
        nome = "";
        idade = 0;
        coragem = 0.0;
        ambicao = 0.0;
        inteligencia = 0.0;
        lealdade = 0.0;
        casa = "";
    }
    public Bruxo(String nome, Integer idade, double coragem, double ambicao, double inteligencia, double lealdade, String casa){
        this.nome=nome;
        this.idade=idade;
        this.coragem=coragem;
        this.ambicao=ambicao;
        this.inteligencia=inteligencia;
        this.lealdade=lealdade;
        this.casa=casa;
    }
    public void exibirInformacoes(){
        System.out.println("Nome: "+ nome);
        System.out.println("Idade: " + idade);
        System.out.println("Coragem: "+ coragem);
        System.out.println("Ambicao: " + ambicao);
        System.out.println("Inteligencia" + inteligencia);
        System.out.println("Lealdade: " + lealdade);
        System.out.println("Casa: " + casa);
    }
    public String calcularCasa(){
        Double Grifinoria,Sonserina,Corvinal,Lufa_Lufa;
        Grifinoria= (2*coragem)+lealdade;
        Sonserina= (2*ambicao)+ inteligencia;
        Corvinal= (2*inteligencia)+ambicao;
        Lufa_Lufa= ((2*lealdade)+coragem)/3;
        Double maior= Grifinoria;
        casa="Grifinoria";
        if (Sonserina>maior){
            maior=Sonserina;
            casa="Sonserina";
        }
        if (Corvinal>maior){
            maior=Corvinal;
            casa="Corvinal";
        }
        if (Lufa_Lufa>maior){
            casa="Lufa_lufa";
        }
        return casa;
        
    }
}
