import java.util.ArrayList;
import java.util.Random;

/**
 * A classe Respondendor representa um objeto gerador de respostas.
 * É usado para gerar uma resposta automática para uma string de entrada.
 * 
 * Traduzido por Julio César Alves - 2023.10.17
 * 
 * @author     Michael Kölling and David J. Barnes
 * @version    0.1 (2016.02.29)
 */
public class Respondedor
{
    private Random random;
    private ArrayList<String> respostas;
    
    
    /**
     * Constrói um respondedor - nada a fazer.
     */
    public Respondedor()
    {
        random = new Random();
        respostas = new ArrayList<>();
        
        respostas.add("Interessante... isso nunca aconteceu nos meus testes, você pode reproduzir o problema passo a passo?");
        respostas.add("Esse problema parece estar além da documentação. Já pensou em atualizar para a versão mais recente?");
        respostas.add("Vou precisar de mais detalhes técnicos. Você poderia enviar de uma forma mais detalhada qual é o erro ?");
    }

    /**
     * Gera uma resposta.
     * @return Uma string que deveria ser exibida como resposta.
     */
    public String generateResponse()
    {
        int indice = random.nextInt(respostas.size());
        return respostas.get(indice);
    }
    
    /*
     * public Respondedor()
    {
    }
    
    public String generateResponse(String entrada)
    {
        entrada = entrada.toLowerCase(); // padroniza para minúsculo

        if (entrada.contains("travou") || entrada.contains("travando")) {
            return "Bem, nunca trava em nosso sistema. Deve ter algo a ver com o seu sistema. Conte mais sobre sua configuração.";
        }
        else if (entrada.contains("lento")) {
            return "Acredito que isso tem a ver com o seu hardware. Atualizar seu processador deve resolver todos os problemas de desempenho. Você tem algum problema com nosso software?";
        }
        else if (entrada.contains("desempenho")) {
            return "O desempenho foi bastante adequado em todos os nossos testes. Você está executando outros processos em segundo plano?";
        }
        else if (entrada.contains("bug") || entrada.contains("erro")) {
            return "Bem, você sabe, todo software tem alguns bugs. Mas nossos engenheiros de software estão trabalhando muito para corrigi-los. Você pode descrever o problema com mais detalhes?";
        }
        else if (entrada.contains("windows")) {
            return "Este é um bug conhecido relacionado ao sistema operacional Windows. Por favor, informe à Microsoft. Não há nada que possamos fazer a respeito.";
        }
        else if (entrada.contains("mac")) {
            return "Este é um bug conhecido relacionado ao sistema operacional Mac. Por favor, informe à Apple. Não há nada que possamos fazer a respeito.";
        }
        else if (entrada.contains("caro")) {
            return "O custo de nosso produto é bastante competitivo. Você deu uma olhada e realmente comparou nossos recursos?";
        }
        else if (entrada.contains("instalação")) {
            return "A instalação é realmente bastante simples. Temos muitos assistentes que fazem todo o trabalho para você. Você leu as instruções de instalação?";
        }
        else if (entrada.contains("memória")) {
            return "Se você ler atentamente os requisitos do sistema, verá que os requisitos de memória especificados são de 6 gigabytes. Você realmente deve atualizar sua memória. Mais alguma coisa que você gostaria de saber?";
        }
        else if (entrada.contains("linux")) {
            return "Levamos o suporte ao Linux muito a sério. Mas há alguns problemas. A maioria está relacionada a versões incompatíveis do glibc. Você pode ser um pouco mais preciso?";
        }
        else if (entrada.contains("bluej")) {
            return "Ah, o BlueJ, sim. Tentamos comprá-los há muito tempo, mas eles simplesmente não vendem… São pessoas teimosas. Não há nada que possamos fazer a respeito, desculpe.";
        }
        else {
            return "Interessante... poderia me dar mais detalhes sobre isso?";
        }
    }
     */
}
