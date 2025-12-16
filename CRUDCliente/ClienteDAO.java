import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import Conexao.ConexaoDB;

public class ClienteDAO {

    // MÉTODO CADASTRAR

    public void cadastrarCliente(Cliente objCliente) {
        String sql = "INSERT INTO cliente (nome, email, telefone) VALUES (?, ?, ?)";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            conn = ConexaoDB.getConnection();
            pstm = conn.prepareStatement(sql);
            pstm.setString(1, objCliente.getNome());
            pstm.setString(2, objCliente.getEmail());
            pstm.setString(3, objCliente.getTelefone());

            pstm.execute();
            JOptionPane.showMessageDialog(null, "Salvo com sucesso!");

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + erro);
        } finally {
            // Fechar conexões
            try {
                if (pstm != null)
                    pstm.close();
                if (conn != null)
                    conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // MÉTODO LISTAR

    public ArrayList<Cliente> listarClientes() {

        String sql = "SELECT * FROM cliente";
        ArrayList<Cliente> lista = new ArrayList<>();

        Connection conn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;

        try {
            conn = ConexaoDB.getConnection();
            pstm = conn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                Cliente obj = new Cliente();
                obj.setId(rs.getInt("id_cliente"));
                obj.setNome(rs.getString("nome"));
                obj.setEmail(rs.getString("email"));
                obj.setTelefone(rs.getString("telefone"));

                lista.add(obj);
            }

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar: " + erro);
        } finally {
            // Fechar conexões
            try {
                if (rs != null)
                    rs.close();
                if (pstm != null)
                    pstm.close();
                if (conn != null)
                    conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return lista;
    }

    // MÉTODO ALTERAR (UPDATE)

    public void alterarCliente(Cliente objCliente) {
        String sql = "UPDATE cliente SET nome=?, email=?, telefone=? WHERE id_cliente=?";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            conn = ConexaoDB.getConnection();
            pstm = conn.prepareStatement(sql);

            pstm.setString(1, objCliente.getNome());
            pstm.setString(2, objCliente.getEmail());
            pstm.setString(3, objCliente.getTelefone());
            pstm.setInt(4, objCliente.getId());

            pstm.execute();
            JOptionPane.showMessageDialog(null, "Dados alterados com sucesso!");

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar: " + erro);
        } finally {
            ConexaoDB.closeConnection(conn, pstm);
        }
    }

    // MÉTODO EXCLUIR (DELETE)

    public void excluirCliente(Cliente objCliente) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            conn = ConexaoDB.getConnection();
            pstm = conn.prepareStatement(sql);

            pstm.setInt(1, objCliente.getId());

            pstm.execute();
            JOptionPane.showMessageDialog(null, "Cliente excluído com sucesso!");

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir: " + erro);
        } finally {
            ConexaoDB.closeConnection(conn, pstm);
        }
    }

}
