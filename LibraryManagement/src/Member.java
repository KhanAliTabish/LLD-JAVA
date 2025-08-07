public abstract class Member {
    private final String memberId;
    private final String name;
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }
    public String getId() { return memberId; }
    public String getName() { return name; }

}
