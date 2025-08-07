public enum Denomination {
    TEN(10),TWENTY(20),FIFTY(50),HUNDRED(100);

    private final double value;

    Denomination(double value){
        this.value = value;
    }

    public double getValue(){
        return value;
    }

    public static boolean isValid(double amount){
        for(Denomination d: Denomination.values()){
            if(d.getValue() == amount){
                return true;
            }
        }
        return false;
    }
}
