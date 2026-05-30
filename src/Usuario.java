import java.io.Serializable;
public class Usuario implements Serializable{//não implementa Veiculo porque ela POSSUI
    //um veículo, mas NÃO é um veículo
    //Não precisa saber como se mover, mas dá um comando para o veículo que possui

    private String nome;
    private Veiculo veiculo;
   ///* * POLIMORFISMO E FLEXIBILIDADE:
   //     * Ao declarar a variável como o tipo da Interface (Veiculo) em vez de uma classe específica (Carro),
   //     * permitimos que este Usuario utilize QUALQUER objeto que implemente Veiculo.
   //     * * Se usássemos 'private Carro veiculo', o usuário ficaria "preso" a carros.
   //     * Com 'private Veiculo veiculo', o código aceita 'new Carro()' ou 'new Bicicleta()'
   //     * sem precisar alterar nada nesta classe no futuro.
   //     */

    public Usuario (String nome, Veiculo veiculo){
        this.nome = nome;
        this.veiculo = veiculo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }
}
