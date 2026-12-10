enum Menu{
    CHOCOLATE,BISCUIT,PASTRIES,BURGER;
}
public class Enumerated{
    public static void main(String args[]){
        Menu myOrder=Menu.CHOCOLATE;
        System.out.println(myOrder);

        Menu order[]=Menu.values();
        System.out.println(order[3]);

        for(Menu orders:order){
            System.out.println(orders+":"+orders.ordinal());
        }

        for(Menu ordersMenu:Menu.values()){
            System.out.println(ordersMenu);
        }
    }
}
