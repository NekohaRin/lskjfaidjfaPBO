    package Implemence;

    import java.sql.*;
    import java.util.*;
    import Connector.Connector;
    import Model.ManajemenPersonal;
    import Interface.ManajemenPersonalImplement;
    import java.util.logging.Level;
    import java.util.logging.Logger;
    import Model.UserSession;

    public class ManajemenPersonalDAO implements ManajemenPersonalImplement {
        private final Connection connection;

    // SQL query
        private static final String SELECT_ALL = "SELECT * FROM transaksi ";
        private static final String INSERT = "INSERT INTO transaksi (kategori, nominal, catatan, tanggal, jenis, username) VALUES (?, ?, ?, ?, ?, ?)";
        private static final String UPDATE = "UPDATE transaksi SET kategori=?, nominal=?, catatan=?, tanggal=?, jenis=? WHERE transaksi_id=?";
        private static final String DELETE = "DELETE FROM transaksi WHERE transaksi_id=?";
        private static final String SELECT_BY_USERNAME = "SELECT * FROM transaksi WHERE username = ?";
        private static final String Saldo = "";
        public ManajemenPersonalDAO() {
            this.connection = Connector.konek();
        }

        @Override
        public void insert(ManajemenPersonal f) {
            try (PreparedStatement statement = connection.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {
                statement.setString(1, f.getKategori());
                statement.setFloat(2, f.getNominal());
                statement.setString(3, f.getCatatan());
                statement.setDate(4, new java.sql.Date(f.getTanggal().getTime()));      
                statement.setString(5, f.getJenis());
                statement.setString(6, UserSession.getUser().getUsername());
                statement.executeUpdate();

                try (ResultSet rs = statement.getGeneratedKeys()) {
                    if (rs.next()) {
                        f.setTransaksi_id(rs.getInt(1));
                    }
                }
            } catch (SQLException ex) {
            System.out.println("Eror");            }
        }

        @Override
        public void update(ManajemenPersonal f) {
            try (PreparedStatement statement = connection.prepareStatement(UPDATE)) {
                statement.setString(1, f.getKategori());
                statement.setFloat(2, f.getNominal());
                statement.setString(3, f.getCatatan());
                statement.setDate(4, new java.sql.Date(f.getTanggal().getTime()));      
                statement.setString(5, f.getJenis());
                statement.setInt(6, f.getTransaksi_id());

                statement.executeUpdate();
            } catch (SQLException ex) {
                Logger.getLogger(ManajemenPersonalDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        @Override
        public void delete(int id) {
            try (PreparedStatement statement = connection.prepareStatement(DELETE)) {
                statement.setInt(1, id);
                statement.executeUpdate();
            } catch (SQLException ex) {
                Logger.getLogger(ManajemenPersonalDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        @Override
        public List<ManajemenPersonal> getAll() {
            List<ManajemenPersonal> list = new ArrayList<>();
            try (PreparedStatement statement = connection.prepareStatement(SELECT_ALL);
                 ResultSet rs = statement.executeQuery()) {

                while (rs.next()) {
                    ManajemenPersonal mp = new ManajemenPersonal();
                    mp.setTransaksi_id(rs.getInt("transaksi_id"));
                    mp.setKategori(rs.getString("kategori"));
                    mp.setNominal(rs.getFloat("nominal"));
                    mp.setCatatan(rs.getString("catatan"));
                    mp.setTanggal(rs.getDate("tanggal"));
                    mp.setJenis(rs.getString("jenis"));

                    list.add(mp);
                }
            } catch (SQLException ex) {
                Logger.getLogger(ManajemenPersonalDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
            return list;
        }

        public List<ManajemenPersonal> getAllByUsername(String username) {
        List<ManajemenPersonal> list = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(SELECT_BY_USERNAME)) {
            statement.setString(1, username);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    ManajemenPersonal mp = new ManajemenPersonal();
                    mp.setTransaksi_id(rs.getInt("transaksi_id"));
                    mp.setKategori(rs.getString("kategori"));
                    mp.setNominal(rs.getFloat("nominal"));
                    mp.setCatatan(rs.getString("catatan"));
                    mp.setTanggal(rs.getDate("tanggal"));
                    mp.setJenis(rs.getString("jenis"));
                    list.add(mp);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(ManajemenPersonalDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }
        public float hitungSaldo(String username) {
        float saldo = 0;
        String sql = "SELECT " +
                     "COALESCE(SUM(CASE WHEN jenis = 'pemasukan' THEN nominal ELSE 0 END), 0) - " +
                     "COALESCE(SUM(CASE WHEN jenis = 'pengeluaran' THEN nominal ELSE 0 END), 0) AS saldo " +
                     "FROM transaksi WHERE username = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    saldo = rs.getFloat("saldo");
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(ManajemenPersonalDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return saldo;
    }


    }
