package programa; // nosso pacote programa
import java.util.Scanner; // scanner que vai guardar informações

public class Cadastro {
    Scanner sc = new Scanner(System.in);
    public void cadastro() {
        String nomeProfessor = nomeProf();
        olaProfessor(nomeProfessor);
        String nomeEstudante = nomeEst();
        System.out.println("Digite a primeira nota: ");
        float n1 = sc.nextFloat();
        System.out.println("Digite a segunda nota: ");
        float n2 = sc.nextFloat();
        Float media = obterMedia(n1,n2);
        resultados(nomeEstudante, n1, n2, media);
    }
    private String nomeProf() {
        System.out.println("Digite o nome do professor: ");
        return sc.nextLine();
    }
    private String nomeEst() {
        System.out.println("Digite o nome do estudante: ");
        return sc.nextLine();
    }
    private void olaProfessor(String nomeProfessor) {
        System.out.println("Olá, \u001B[32m" + nomeProfessor + "!\u001B[0m Seja bem-vindo!");
        System.out.println("--------------------------------");
    }
    private Float obterMedia(Float n1, Float n2){
        return (n1 + n2) / 2;
    }
    private void resultados(String nomeEstudante, float n1, float n2, float media){
        System.out.println("--------------------------");
        System.out.println("NOME: " + nomeEstudante);
        System.out.println("NOTA 1: " + n1);
        System.out.println("NOTA 2: " + n2);

        String corMedia;
        if (media < 7) {
            corMedia = "\u001B[31m";
        } else {
            corMedia = "\u001B[32m";
        }

        System.out.println("MÉDIA: " + corMedia + media + "\u001B[0m");
        System.out.println("--------------------------");
    }
}
