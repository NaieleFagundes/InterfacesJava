import java.io.*;//traz as bibliotecas de Input e Output e Serailizable
import java.nio.channels.FileLockInterruptionException; //trata erros de arquivo

public class Main {
    public static void main(String[] args) throws Exception{//avisa ao java q vai mexer em arquivos
        //se der erro, o Java fecha o programa
        Usuario u = new Usuario("João", new Carro()); //new carro cria um objeto direto no parênteses
        //cria dois objetos: usuário e carro e atribui o carro ao usuário
        Usuario u2 = new Usuario("Maria", new Bicicleta());
        Veiculo [] tipo = {u.getVeiculo(), u2.getVeiculo()}; //executa cada um dos veículos, chamando
        //a instância de cada um
        for (Veiculo v : tipo) { //cria uma variável v em Veículo e percorre Veículo de v até o último tipo
           v.mover(); //chama em v o que está em mover
        }
        // Note: Sem o segundo objeto dentro do parênteses
        System.out.println("-----------------------------");
        FileOutputStream fos = new FileOutputStream("usuario.u2"); //saída para criar ou
        //acessar o arquivo físico "usuario.u2" no disco
        ObjectOutputStream oos = new ObjectOutputStream(fos); //transforma objetos Java em uma sequência de bytes
        oos.writeObject(u2); //Pega o objeto 'u2' (Usuario), transforma em bytes e joga dentro do arquivo
        oos.close();//Fecha o fluxo de escrita e salva o arquivo (essencial para não corromper)
        System.out.println("Usuário salvo com sucesso");

        FileInputStream fis = new FileInputStream("usuario.u2");//entrada para ler os bytes do
        // arquivo físico "usuario.u2" que está no disco
        ObjectInputStream ois = new ObjectInputStream(fis); //le bytes e transforma de volta em objetos Java

        Usuario usuario = (Usuario) ois.readObject(); // Lê os bytes do arquivo, reconstrói e converte para z Usuario
        ois.close();// Fecha o fluxo de leitura e libera o arquivo que estava aberto na memória
        System.out.println("Usuário recuperado com sucesso");
        System.out.println("Nome recuperado: " + usuario.getNome());

    }
}
