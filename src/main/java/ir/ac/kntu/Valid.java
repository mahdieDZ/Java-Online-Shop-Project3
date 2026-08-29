package ir.ac.kntu;

import java.util.regex.Pattern;
import java.util.List;


public class Valid {

    public boolean validEmail(String email) {

        return Pattern.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$", email);
    }

    public boolean validPassword(String password) {
        return Pattern.matches("(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%!^&+=]).{8,}", password);
    }

    public boolean validNumber(String number) {
        return Pattern.matches("^\\d{10,15}$", number);
    }

    public boolean sellerPassword(List<Seller> sellerList, String check){
        for(Seller s : sellerList){
            if(s.getPassword().equalsIgnoreCase(check)){
                return true;
            }
        }
        return false;
    }

    public boolean sellerNumber(List<Seller> sellerList, String check){
        for(Seller s : sellerList){
            if(s.getPhone().equalsIgnoreCase(check)){
                return true;
            }
        }
        return false;
    }

    public boolean personId(List<Seller> sellerList, String check){
        for(Seller s : sellerList){
            if(s.getSellerId().equalsIgnoreCase(check)){
                return true;
            }
        }
        return false;
    }

    public boolean title(List<Seller> sellerList, String check){
        for(Seller s : sellerList){
            if(s.getTitle().equalsIgnoreCase(check)){
                return true;
            }
        }
        return false;
    }
}
