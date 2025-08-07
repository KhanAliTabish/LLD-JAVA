public class AudienceUser implements IObserver {
    private final String name;
    public AudienceUser(String name){
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println("Name: "+this.name + "   message --->"+ message);
    }
    
}
