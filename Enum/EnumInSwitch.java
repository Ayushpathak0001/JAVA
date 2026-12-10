

enum Days{
    MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY,SUNDAY;
}
public class EnumInSwitch {
      public static void main(String args[]){
        Days myDays=Days.WEDNESDAY;
        switch(myDays){
            case MONDAY:
                System.out.println("1st day");
                break;
            case TUESDAY:
                System.out.println("2nd day");
                break;
            case WEDNESDAY:
                System.out.println("3rd day");
                break;
            case THURSDAY:
                System.out.println("4th day");
                break;
            case FRIDAY:
                System.out.println("5th day");
                break;
            case SATURDAY:
                System.out.println("6th day");
                break;
            case SUNDAY:
                System.out.println("7th day");
                
        }
        
      }
}
