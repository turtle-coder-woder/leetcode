package p150problems.other;

import java.util.*;

public class IntegerToRoman {
    //greedy is the best in this case
    public String intToRoman(int num) {
        List<Order> orderList = fillPriority();
        StringBuilder sb = new StringBuilder();
        int p=0;//priority
        while(num!=0){
            Order o = orderList.get(p);
            int dividend = num/o.divisor;
            if(dividend >0){
                while(dividend!=0){
                    sb.append(o.symbol);
                    dividend--;
                }
            }
            num %= o.divisor;
            p++;
        }

        return sb.toString();
    }

    List<Order> fillPriority(){
        List<Order> orderList = new ArrayList();
        orderList.add(new Order(orderList.size(),1000,"M"));
        orderList.add(new Order(orderList.size(),900,"CM"));
        orderList.add(new Order(orderList.size(),500,"D"));
        orderList.add(new Order(orderList.size(),400,"CD"));
        orderList.add(new Order(orderList.size(),100,"C"));
        orderList.add(new Order(orderList.size(),90,"XC"));
        orderList.add(new Order(orderList.size(),50,"L"));
        orderList.add(new Order(orderList.size(),40,"XL"));
        orderList.add(new Order(orderList.size(),10,"X"));
        orderList.add(new Order(orderList.size(),9,"IX"));
        orderList.add(new Order(orderList.size(),5,"V"));
        orderList.add(new Order(orderList.size(),4,"IV"));
        orderList.add(new Order(orderList.size(),1,"I"));
        return orderList;
    }

    class Order {
        public int priority;
        public int divisor;
        public String symbol;

        public Order(int p,int d,String s){
            priority=p;
            divisor=d;
            symbol=s;
        }
    }
}
