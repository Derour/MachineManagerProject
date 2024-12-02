import java.sql.Connection;
import java.sql.ResultSetMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

public class Agent {
    // instancia del agente
    protected static Agente mInstancia = null;
    // Conexion con la base de datos
    protected static Connection mBD;
    // Identificador ODBC de la base de datos
    private static String url = "jdbc:mysql://localhost:3306/legacyproyect";
    // Driver para conectar con bases de datos MySQL
    private static String driver = "com.mysql.cj.jdbc.Driver";

    // Constructor
    private Agente() throws Exception {
        conectar();
    }

    // Implementacion del patron singleton
    public static Agente getAgente() throws Exception {
        if (mInstancia == null) {
            mInstancia = new Agente();
        }
        return mInstancia;
    }

    // Metodo para realizar la conexion a la base de datos
    private void conectar() throws Exception {
        Class.forName(driver);
        mBD = DriverManager.getConnection(url, "root", "admin");
        // poner usuario y contraseña de vuestra conexión MySQL
    }

    // Método para desconectar de la base de datos
    public static void desconectar() throws Exception {
        mBD.close();
    }

    // Método para realizar una insercion en la base de datos
    public int insert(String SQL) throws SQLException, Exception {
        conectar();
        PreparedStatement stmt = mBD.prepareStatement(SQL);
        int res = stmt.executeUpdate();
        stmt.close();
        desconectar();
        return res;
    }

    // Método para realizar una eliminacion en la base de datos
    public int delete(String SQL) throws SQLException, Exception {
        conectar();
        PreparedStatement stmt = mBD.prepareStatement(SQL);
        int res = stmt.executeUpdate();
        stmt.close();
        desconectar();
        return res;
    }

    // Método para realizar una eliminacion en la base de datos
    public int update(String SQL) throws SQLException, Exception {
        conectar();
        PreparedStatement stmt = mBD.prepareStatement(SQL);
        int res = stmt.executeUpdate();
        stmt.close();
        desconectar();
        return res;
    }

    /*
     * Metodo para realizar una busqueda o seleccion de informacion enla base de
     * datos El método select develve un vector de vectores, donde cada uno de los
     * vectores que contiene el vector principal representa los registros que se
     * recuperan de la base de datos.
     */
    public Vector<Object> select(String SQL) throws SQLException, Exception {
        Vector<Object> vectoradevolver = new Vector<Object>();
        conectar();
        Statement stmt = mBD.createStatement();
        ResultSet res = stmt.executeQuery(SQL);
        ResultSetMetaData rsmd = res.getMetaData();
        int numCol = rsmd.getColumnCount();
        while (res.next()) {
            Vector<Object> v = new Vector<Object>();
            // nuevo
            for (int i = 1; i <= numCol; i++) {
                v.add(res.getObject(i));
            }
            vectoradevolver.add(v);
        }
        stmt.close();
        desconectar();
        return vectoradevolver;
    }
}
