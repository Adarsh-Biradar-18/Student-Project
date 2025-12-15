package studentManagement.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Student {
	
	//Chrome URL:--> "http://localhost:8090/swagger-ui/index.html"
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Schema(description="This field specifies the name of the Student")
	private String name;
	@Schema(description="This field specifies the gender of the Student")
	private String gender;
	@Schema(description="This field specifies the bloodGroup of the Student")
	@JsonProperty("bloodGroup") 
	private String booldGroup;
	@Schema(description="This field specifies the college of the Student")
	private String college;
	@Schema(description="This field specifies the city of the Student")
	private String city;

	@Lob
	private byte[] image;
	
	@ManyToMany
	private List<Subject>subjects;
	
}
