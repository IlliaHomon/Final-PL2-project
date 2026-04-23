public class Main{
    public static void main(String[] args) {
        
        Group topMgmt = new Group("Top management", "Scrooge McDuck");

        Worker grandma = new Worker("Grandma Duck");

        Group marketing = new Group("Marketing", "Donald Duck");
        Worker gus = new Worker("Gus Goose");
        marketing.add(gus);

        topMgmt.add(grandma);
        topMgmt.add(marketing); 

        topMgmt.Print(0); 
    }
}