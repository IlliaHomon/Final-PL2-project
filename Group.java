import java.util.ArrayList;
import java.util.List;

public class Group extends Component {
    protected String bossName;
    private List<Component> children = new ArrayList<>();

    public Group(String name, String bossName) {
        super(name);
        this.bossName = bossName;
    }

    public void add(Component component) {
        children.add(component);
    }

    public void remove(Component component) {
        children.remove(component);
    }

    @Override
    public void Print(int level) {
        String indent = "  ".repeat(level);
        System.out.println("\n" + indent + "Group: " + name + ", boss's name: " + bossName);
        
        for (Component child : children) {
            child.Print(level + 1);
        }
    }

    public Group findGroup(String targetName) {
        if (this.name.equalsIgnoreCase(targetName)) {
            return this;
        }

        for (Component child : children) {
            if (child instanceof Group) {
                Group found = ((Group) child).findGroup(targetName);
                if (found != null) {
                    return found;
                }
            }
        }

        return null;
    }
}