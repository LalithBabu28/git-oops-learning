package web;

import java.util.*;




public class details{

    int sellerid=0;
    int buyerid=0;

    HashMap<Integer,List<String>> sellerdetails=new HashMap<>();

    HashMap<Integer,List<String>>  buyerdetails=new HashMap<>();

    public boolean  checkseller(int id)
    {
        if(sellerdetails.containsKey(id))
        { return true;
        }
        return false;
    }

    public boolean checkbuyer(int id)
    {
        if(buyerdetails.containsKey(id)) return true;
        return false;
    }

    public void  createseller(String username,String password)
    {
        List<String> temp = new ArrayList<>();
        temp.add(username);
        temp.add(password);
        sellerdetails.put(sellerid + 1,temp);
        System.out.println("details add successfully");
        System.out.println(sellerdetails); 
    }

    public void  createbuyer(String username,String password)
    {
        buyerdetails.put(++buyerid,new ArrayList<>(Arrays.asList(username)));
        buyerdetails.get(buyerid).add(password);
        System.out.println("details add successfully");
        System.out.println(buyerdetails);
    }

    public void printseller()
    {
        System.out.println(sellerdetails);   
    }
    public void printbuyer()
    {
        System.out.println(buyerdetails);   
    }


}