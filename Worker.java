public class Worker extends Component{

    protected String role=null;

    public Worker(String name){
        super(name);
    }

    public Worker(String name, String role){
        super(name);
        this.role=role;
    }

    @Override
    public void Print(int level){
        String indent="  ".repeat(level);
        if(role==null) System.out.println(indent+"Worker: " + name);
        else System.out.println(indent+"Worker: " + name + " (" + role +")");
    }
}
