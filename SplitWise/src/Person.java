public class Person {
    private String email;
    private String userId;
    private String name;
    

    public Person(String name,String email,String userId){
        this.email=email;
        this.name = name;
        this.userId = userId;
    }

    public String getEmail() {
      return this.email;
    }
    public void setEmail(String value) {
      this.email = value;
    }

    public String getUserId() {
      return this.userId;
    }
    public void setUserId(String value) {
      this.userId = value;
    }

    public String getName() {
      return this.name;
    }
    public void setName(String value) {
      this.name = value;
    }
}
