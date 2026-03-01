package com.sgp.modelo;

public class Filme {
    // Característica / Tipo / apelido
    private String nome; // Atributo privado de tipo String (nome)
    private int lancamento; // Atributo privado de tipo int (ano de lançamento)
    private String diretor;
    private String genero;

    // Construtor com parâmetros (CORRIGIDO - primeira letra maiúscula)
    public Filme(String nome, int lancamento, String diretor, String genero) {
        this.nome = nome;
        this.lancamento = lancamento;
        this.diretor = diretor;
        this.genero = genero;
    }

    // Construtor Padrão (CORRIGIDO - primeira letra maiúscula)
    public Filme() {
        this.nome = "RoboCop";
        this.lancamento = 1987;
        this.diretor = "Paul Verhoeven";
        this.genero = "Ação e Ficção Científica";
    }

    // Método específico (descrição) - CORRIGIDO (System com S maiúsculo)
    public void descricao() {
        System.out.println("O Filme " + nome + " foi lançado no ano de " + lancamento + 
            ", foi dirigido por " + diretor + " e pertence ao gênero de " + genero);
    }

    // Métodos Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getLancamento() {
        return lancamento;
    }

    public void setLancamento(int lancamento) {
        this.lancamento = lancamento;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    // Método toString SOLICITADO PELO PROFESSOR
    @Override
    public String toString() {
        return "Filme{" +
               "nome='" + nome + '\'' +
               ", lancamento=" + lancamento +
               ", diretor='" + diretor + '\'' +
               ", genero='" + genero + '\'' +
               '}';
    }
}