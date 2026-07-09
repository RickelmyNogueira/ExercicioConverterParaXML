public class Pessoa {
    private int id;
    private String nome;
    private String idade;

    public Pessoa(int id, String nome, String idade) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
    }

    public String toXML(){
        return "    <pessoa>\n" +
                "        <id>" + id + "</id>\n" +
                "        <nome>" + nome + "</nome>\n" +
                "        <idade>" + idade + "</idade>\n" +
                "    </pessoa>";
    }


}
