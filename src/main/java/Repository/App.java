package Repository;

import Utility.product_utility;

public class App 
{
    public static void main( String[] args )
    {
        
        product_utility.getSessionFactory();
        MainProduct.getdata();
    }
}
