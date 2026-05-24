
package Interface;
import Model.*;
import java.util.List;
public interface ManajemenPersonalImplement {
    public void insert(ManajemenPersonal f);
    public void update(ManajemenPersonal f);
    public void delete(int id);
    public List<ManajemenPersonal>getAll();
    public List<ManajemenPersonal> getAllByUsername(String username);

}
