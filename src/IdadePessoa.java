import java.util.Scanner;

public class IdadePessoa {
   private String nome;
    private int anoNasc;
    private int anoAtual;
    int idade;
Scanner tc = new Scanner(System.in);


    public int getIdade() {
        return idade;
    }

    public void capturardedados (){
        System.out.println("Bem vindo ao validador de idade");
        System.out.println("Favor informe seu nome: ");
        setNome(tc.nextLine());
        System.out.println("Favor informe o ano de nascimento: ");
        setAnoNasc(tc.nextInt());
        System.out.println("Favor informe o ano atual: ");
        setAnoAtual(tc.nextInt());

    }

    public void calcularIdade (){
        idade = getAnoAtual() - getAnoNasc();

        if (getIdade() <18 && getIdade()>0){

            System.out.println(" Você é menor de idade. Idade: " + getIdade() + " anos.");
            System.out.println("   Classificação: Criança/Adolescente/bebê");
            tc.close();
        }

        else if (getIdade() >=18  && getIdade()<60) {

            System.out.println(" Você é maior de idade: " + getIdade() + " anos.");
            System.out.println(getNome()+", sua Classificação é: Adulto/Jovem");

            tc.close();
        }
        else if (getIdade()>60){
            System.out.println("Você é maior de idade: " + getIdade() + " anos.");
            System.out.println(getNome()+", sua Classificação é: Idoso");
        }

        else {
            System.out.println("Ano de nascimento incorreto");
        }

    }

    private int getAnoNasc() {
        return anoNasc;
    }

    private int getAnoAtual() {
        return anoAtual;
    }

    private void setAnoAtual(int anoAtual) {
        this.anoAtual = anoAtual;
    }

    private void calcularidade (){

    }

    private String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    private int getIndade() {
        return anoNasc;
    }

    private void setAnoNasc(int anoNasc) {
        this.anoNasc = anoNasc;
    }
}
