
package Employee.pckg.myapp;
import databse.pckg.myapp.Database;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Employee {
    
    private int id;
    private String nombre;
    private String departamento;
    
    public Employee() {
    }
    
    public Employee(int id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
    }
    
     public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
     public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
     
     public ArrayList<Employee> getEmployees() {
        ArrayList<Employee> lista = new ArrayList<>();
        Database db = new Database();
        
        try {
            String sql = "SELECT * FROM empleados";
            ResultSet rs = db.ExecuteQuery(sql);
            
            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setNombre(rs.getString("nombre"));
                emp.setDepartamento(rs.getString("departamento"));
                lista.add(emp);
            }
            
            db.Close();
            
        } catch (SQLException ex) {
            Logger.getLogger(Employee.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return lista;
    }
    
    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Departamento: " + departamento;
    }
}
