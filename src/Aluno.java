public class Aluno {

    private String nome;
    private int idade;
    private String curso;
    private boolean matriculado;
    private double nota1;
    private double nota2;

    //Construtor

    public Aluno(String nome, int idade, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false;
        this.nota1 = 0.0;
        this.nota2 = 0.0;

    }

    //Metodos Geterrs e Setters

    public String getNome() {
        return this.nome;
    }

    public void setNome( String nome) {
        this.nome = nome;
    }

    public int getIdade () {
        return this.idade;
    }

    public String getCurso() {
        return this.curso;
    }

    public void setCurso ( String curso) {
        this.curso = curso;
    }

    public boolean idMatriculado(){
        return this.matriculado;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1( double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setnota2 ( double nota2) {
        this.nota2 = nota2;
    }

    //Metodos Comportamentais

    public void matricular() {

    }

}
