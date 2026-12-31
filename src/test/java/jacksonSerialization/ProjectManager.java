package jacksonSerialization;

public class ProjectManager {


	   String name;
	   String id;

	    public ProjectManager(String name, String id) {
		super();
		this.name = name;
		this.id = id;
	}
		public void setName(String name) {
	        this.name = name;
	    }
	    public String getName() {
	        return name;
	    }
	    
	    public void setId(String id) {
	        this.id = id;
	    }
	    public String getId() {
	        return id;
	    }
}
