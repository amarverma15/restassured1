package jacksonSerialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


@JsonPropertyOrder(
	value = {"createdBy",
			"projectName",
			"teamSize",
			"status"
			
	}
)
@JsonIgnoreProperties(
		value = {"teamSize"
	
},allowSetters = true
		)

class Project{  /*   POJO Class(plain old java object)  */
	
	private String projectName;
	@JsonProperty(value="created By")
	private String createdBy;
	private int teamSize;
	private String Status;
	
	private Project() {}  /*  empty constructor required for de-serialization */
	
	public Project(String projectName, String createdBy, int teamSize, String status) {
		super();
		this.projectName = projectName;
		this.createdBy = createdBy;
		this.teamSize = teamSize;
		Status = status;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}
	
	
}

public class RunJacksonSrlnTest {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		Project pobj = new Project("amar", "ammie", 10, "Created");
		ObjectMapper objm = new ObjectMapper();
		objm.writeValue(new File("./project.json"), pobj);
		
		System.out.println("end");
	}
}
