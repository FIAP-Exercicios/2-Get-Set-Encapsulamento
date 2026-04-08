package br.techcorp.departamento;

import br.techcorp.funcionario.Funcionario;

public class Departamento {
    private String codigo;
    private String nome;
    private Funcionario[] funcionarios;
    private int index;

    public Departamento(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        this.funcionarios = new Funcionario[5];
    }

    public void adicionarFuncionario(Funcionario f){

        if (index < funcionarios.length && f.isAtivo()){
            funcionarios[index++] = f;
        }
    }
    public double calcularFolhaTotalLiquida(){
        double total= 0;

        for (int i = 0; i < index; i++) {
            if (funcionarios[i].isAtivo()){

                total+= calcularFolhaTotalLiquida();
            }

        }
        return total;

    }

    public int getTotalFuncionariosAtivos(){
        int total = 0;
        for (int i = 0; i < index; i++) {
            if (funcionarios[i].isAtivo()){
                total++;
            }
        }
        return total;
    }
    public Funcionario buscarFuncionario(String matricula){
        for (int i = 0; i < index; i++) {
            if (funcionarios[i].getMatricula().equalsIgnoreCase(matricula)){

                return funcionarios[i];
            }
        }
        return null;
    }
    public void removerFuncionario(String matricula){
        Funcionario aux= buscarFuncionario(matricula);
        if (aux != null){
            aux.desligar();
        }

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }
}
