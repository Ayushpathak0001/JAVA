enum Days{
    MONDAY("FIRST DAY OF WEEK"),
    TUESDAY("SECOND DAY OF WEEK"),
    WEDNESDAY("THIRD DAY OF WEEK"),
    THURSDAY("FOURTH DAY OF WEEK"),
    FRIDAY("FIFTH DAY OF WEEK"),
    SATURDAY("SIXTH DAY OF WEEK"),
    SUNDAY("SEVENTH AND LAST DAY OF WEEK");
    

    private String description;

    private Days(String description){
        this.description=description;
    }

    public String getDescription(){
        return description;
    }
}
 public class EnumConstructor{
    public static void main(String args[]){
        Days myDays= Days.FRIDAY;
        System.out.println(myDays.getDescription());
    }
 }

