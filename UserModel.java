package Model;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import org.springframework.data.annotation.Id;
@Data
@Entity
@Table(name="password")
public class UserModel
{
    @Id
    int id;
    String username;
    String pass;
}
