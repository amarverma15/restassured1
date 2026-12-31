package jacksonSerialization;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class RunPojo {
	
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		List<String> list = new ArrayList<String>();
		list.add("amar");
		list.add("jac");
		list.add("mac");
		
		ProjectManager pm = new ProjectManager("prity", "kitty");
		ProjectPojo pobj = new ProjectPojo("amar","Created",10,list,pm);
		
		ObjectMapper objm = new ObjectMapper();
		objm.writeValue(new File("./ProjectPojo.json"), pobj);
	}
}
	

	    
	    class ProjectPojo{
	    	
	  	  String projectName;
		  String status;
		  int teamSize;

		  List<String> teamMember;

		  ProjectManager projectManager;

		  

		    public ProjectPojo(String projectName, String status, int teamSize, List<String> teamMember,
				ProjectManager projectManager) {
			super();
			this.projectName = projectName;
			this.status = status;
			this.teamSize = teamSize;
			this.teamMember = teamMember;
			this.projectManager = projectManager;
		}
			public void setProjectName(String projectName) {
		        this.projectName = projectName;
		    }
		    public String getProjectName() {
		        return projectName;
		    }
		    
		    public void setStatus(String status) {
		        this.status = status;
		    }
		    public String getStatus() {
		        return status;
		    }
		    
		    public void setTeamSize(int teamSize) {
		        this.teamSize = teamSize;
		    }
		    public int getTeamSize() {
		        return teamSize;
		    }
		    
		    public void setTeamMember(List<String> teamMember) {
		        this.teamMember = teamMember;
		    }
		    public List<String> getTeamMember() {
		        return teamMember;
		    }
		    
		    public void setProjectManager(ProjectManager projectManager) {
		        this.projectManager = projectManager;
		    }
		    public ProjectManager getProjectManager() {
		        return projectManager;
		    }
	    }