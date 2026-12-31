package jacksonSerialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class RunJacksonDesrln {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		
		
		ObjectMapper objm = new ObjectMapper();
		Project pobj = objm.readValue(new File("./project.json"), Project.class);  /* POJO class name dot class pass*/
		
		System.out.println(pobj.getProjectName());
		System.out.println(pobj.getCreatedBy());
		System.out.println(pobj.getStatus());
		System.out.println(pobj.getTeamSize());
	}
}
