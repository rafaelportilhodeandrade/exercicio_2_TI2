package com.projetoTI2;

import java.sql.*;

public class Dao {
    private Connection conexao;

    public Dao() {
        conexao = null;
    }

    public boolean conectar() {
        String driverName = "org.postgresql.Driver";                    
        String serverName = "localhost";
        String mydatabase = "database1";
        int porta = 5432;
        String url = "jdbc:postgresql://" + serverName + ":" + porta + "/" + mydatabase;
        String username = "postgres";
        String password = "88018369D#";
        boolean status = false;

        try {
            Class.forName(driverName);
            conexao = DriverManager.getConnection(url, username, password);
            status = (conexao != null);
            System.out.println("Conexão efetuada com o postgres!");
        } catch (ClassNotFoundException e) { 
            System.err.println("Conexão NÃO efetuada com o postgres -- Driver não encontrado -- " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Conexão NÃO efetuada com o postgres -- " + e.getMessage());
        }

        return status;
    }

    public boolean close() {
        boolean status = false;
        try {
            conexao.close();
            status = true;
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return status;
    }

    public boolean inserirAluno(Aluno aluno) {
        boolean status = false;
        try {  
            String sql = "INSERT INTO aluno (nome, idade, nota) VALUES (?, ? , ?)";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, aluno.getNome());
            ps.setInt(2, aluno.getIdade());
            ps.setDouble(3, aluno.getNota());
            ps.executeUpdate();
            ps.close();
            status = true;
        } catch (SQLException u) {  
            throw new RuntimeException(u);
        }
        return status;
    }

    public boolean atualizarAluno(Aluno aluno) {
        boolean status = false;
        try {  
            String sql = "UPDATE aluno SET idade = ?, nota = ? WHERE nome = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setInt(1, aluno.getIdade());
            ps.setDouble(2, aluno.getNota());
            ps.setString(3, aluno.getNome());
            ps.executeUpdate();
            ps.close();
            status = true;
        } catch (SQLException u) {  
            throw new RuntimeException(u);
        }
        return status;
    }

    public boolean excluirAluno(String nome) {
        boolean status = false;
        try {  
            String sql = "DELETE FROM aluno WHERE nome = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, nome);
            ps.executeUpdate();
            ps.close();
            status = true;
        } catch (SQLException u) {  
            throw new RuntimeException(u);
        }
        return status;
    }

    public Aluno[] getAlunos() {
        Aluno[] alunos = null;
        try {
            Statement st = conexao.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet rs = st.executeQuery("SELECT * FROM aluno ORDER BY nome");        
            if(rs.next()){
                rs.last();
                alunos = new Aluno[rs.getRow()];
                rs.beforeFirst();
                for(int i = 0; rs.next(); i++) {
                    alunos[i] = new Aluno(
                        rs.getString("nome"),
                        rs.getInt("idade"),
                        rs.getDouble("nota")
                    );
                }
            }
            st.close();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return alunos;
    }

    public Aluno getAlunoByNome(String nome) {
        Aluno aluno = null;
        try {
            String sql = "SELECT * FROM aluno WHERE nome = ?";
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1, nome);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                aluno = new Aluno(
                    rs.getString("nome"),
                    rs.getInt("idade"),
                    rs.getDouble("nota")
                );
            }
            ps.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return aluno;
    }
}
