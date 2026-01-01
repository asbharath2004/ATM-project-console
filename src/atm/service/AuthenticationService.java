package atm.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/**
 * @author Bharath
 **/
public class AuthenticationService {

  private  final int[] arr={111,222,333,444};


    public boolean login(int pin){
        for(int i=0;i<arr.length;i++){
        if(pin==arr[i]){
            System.out.println("Login susccessful");
            return true;
        }}
        System.out.println("Invalid Account Number");
        return false;
    }
}
