public class Worker extends Component{
    public Worker(String name){
        super(name);
    }

    @Override
    public void Print(int level){
        String indent="  ".repeat(level);
        System.out.println(indent+"Worker: " + name);
    }
}
