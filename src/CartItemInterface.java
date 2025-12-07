import java.util.ArrayList;
public interface CartItemInterface {

    void addToCart(ArrayList<CartItemInterface> cart);
    String getName();
}