package org.amanda.ee_demo_4;


public class ProductNotFoundException extends RuntimeException{

    public ProductNotFoundException (String name){
        super(
                """
                       The product you are searching for could not be found
                       """ + name
        );

    }
}
