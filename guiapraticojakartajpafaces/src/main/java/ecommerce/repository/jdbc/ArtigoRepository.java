
package ecommerce.repository.jdbc;

import ecommerce.entidades.Artigo;
import ecommerce.entidades.FamiliaArtigo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ArtigoRepository {
      private static final String INSERT = "INSERT INTO artigo(nome_artigo, descricao_artigo, preco_artigo, stock_artigo,id_familia_artigo)VALUES(?, ?, ?, ?, ?);";
    private static final String UPDATE = "UPDATE artigo SET nome_artigo = ?, descricao_artigo = ?, preco_artigo = ?, stock_artigo = ?, id_familia_artigo = ? WHERE id_artigo = ?";
    private static final String LIST_ALL = "SELECT id_artigo, nome_artigo, descricao_artigo, preco_artigo, stock_artigo, familia_artigo FROM artigo a INNER JOIN familia_artigo fa ON a.id_familia_artigo=fa.id_familia_artigo";
    private static final String LIST_BY_ID = "SELECT id_artigo, nome_artigo, descricao_artigo, preco_artigo, stock_artigo, familia_artigo FROM artigo a INNER JOIN familia_artigo fa ON a.id_familia_artigo=fa.id_familia_artigo WHERE id_artigo = ?";
    private static final String DELETE = "DELETE FROM artigo WHERE id_artigo = ?";

    public void save(Artigo artigo) {
        PreparedStatement ps = null;
        Connection conn = null;
        try {
            conn = ConnectionDB.getConnection();
            ps = conn.prepareStatement(INSERT);
            ps.setString(1, artigo.getNomeArtigo());
            ps.setString(2, artigo.getDescricaoArtigo());
            ps.setDouble(3, artigo.getPrecoArtigo());
            ps.setInt(4, artigo.getStockArtigo());
            ps.setLong(5, artigo.getFamiliaArtigo().getIdFamiliaArtigo());
            int retorno = ps.executeUpdate();
            if (retorno > 0) {
                System.out.println("Dados inseridos com sucesso: " + ps.getUpdateCount());

            }

        } catch (SQLException ex) {
            System.err.println("Erro ao inserir dados: "+ex.getLocalizedMessage());
        } finally {
            try {

                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (SQLException ex) {
                System.err.println("Erro ao desalocar recurso: " + ex.getMessage());
            }

        }

    }

    public void update(Artigo artigo) {
        PreparedStatement ps = null;
        Connection conn = null;
        try {
            conn = ConnectionDB.getConnection();
            ps = conn.prepareStatement(UPDATE);
             ps.setString(1, artigo.getNomeArtigo());
            ps.setString(2, artigo.getDescricaoArtigo());
            ps.setDouble(3, artigo.getPrecoArtigo());
            ps.setInt(4, artigo.getStockArtigo());
            ps.setLong(5, artigo.getFamiliaArtigo().getIdFamiliaArtigo());
            ps.setLong(6, artigo.getIdArtigo());
            int retorno = ps.executeUpdate();
            if (retorno > 0) {
                System.out.println("Dados actualizados com sucesso: " + ps.getUpdateCount());

            }

        } catch (SQLException ex) {
            System.err.println("Erro ao actualizar dados: " + ex.getLocalizedMessage());
        } finally {
            try {

                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (SQLException ex) {
                System.err.println("Erro ao desalocar recurso: " + ex.getMessage());
            }

        }

    }

    public void delete(Long id) {

        Connection conn = null;
        PreparedStatement ps = null;
     
        if (id == null) {
            System.err.println("O campo  nao pode ser nulo");
        }
        try {
            conn = ConnectionDB.getConnection();
            ps = conn.prepareStatement(DELETE);
            ps.setLong(1, id);
            int retorno = ps.executeUpdate();
            if (retorno > 0) {
                System.out.println("Dados eliminados com sucesso: " + ps.getUpdateCount());
               
            }

        } catch (SQLException e) {

            System.out.println("Erro ao eliminar dados: " + e.getMessage());

        } finally {
            try {

                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (SQLException ex) {
                System.err.println("Erro ao desalocar recurso: " + ex.getMessage());
            }

        }

    }

    public Artigo findById(Long id) {
        PreparedStatement ps = null;
        Connection conn = null;
        ResultSet rs = null;
        Artigo artigo = new Artigo();
        try {
            conn = ConnectionDB.getConnection();
            ps = conn.prepareStatement(LIST_BY_ID);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (!rs.next()) {
                System.err.println("ArtigoRepository:findById: nenhum registo com o id: " + id);
            }
            this.popularComDados(artigo, rs);

        } catch (SQLException ex) {
            System.err.println("ArtigoRepository:findeById: Erro ao ler dados: " + ex.getLocalizedMessage());
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (SQLException ex) {
                System.err.println("Erro ao desalocar recurso: " + ex.getMessage());
            }

        }
        return artigo;
    }

    public List<Artigo> findAll() {
        PreparedStatement ps = null;
        Connection conn = null;
        ResultSet rs = null;
        ArrayList<Artigo> artigos = new ArrayList<>();
        try {
            conn = ConnectionDB.getConnection();
            ps = conn.prepareStatement(LIST_ALL);
            rs = ps.executeQuery();
            while (rs.next()) {
                Artigo artigo = new Artigo();
                this.popularComDados(artigo, rs);
                artigos.add(artigo);
            }
            return artigos;
        } catch (SQLException ex) {
            System.err.println("Erro ao ler dados: " + ex.getLocalizedMessage());
        } finally {

            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (SQLException ex) {
                System.err.println("Erro ao desalocar recurso: " + ex.getMessage());
            }

        }
        return artigos;
    }

    private void popularComDados(Artigo artigo, ResultSet rs) {
        try {
            artigo.setIdArtigo(rs.getLong("id_artigo"));
            artigo.setNomeArtigo(rs.getString("nome_artigo"));
            artigo.setDescricaoArtigo(rs.getString("descricao_artigo"));
            artigo.setPrecoArtigo(rs.getDouble("preco_artigo"));
            artigo.setStockArtigo(rs.getInt("stock_artigo"));

            FamiliaArtigo familiaArtigo = new FamiliaArtigo();
            familiaArtigo.setFamiliaArtigo(rs.getString("familia_artigo"));
            artigo.setFamiliaArtigo(familiaArtigo);

        } catch (SQLException ex) {
            System.err.println("ArtigoRepository: popularComDados: Erro ao carregar dados: " + ex.getLocalizedMessage());
        }
    }
 
}
