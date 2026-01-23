package Exceptions;

class InvalidCouponException extends Exception{
	InvalidCouponException(String msg){
		super(msg);
	}
}

class PaymentGatewayTimeoutException extends Exception{
	PaymentGatewayTimeoutException(String msg){
		super(msg);
	}
}

class AddressNotFoundException extends Exception{
	AddressNotFoundException(String msg){
		super(msg);
	}
}

class Order {

    boolean validCoupon;
    boolean paymentSuccess;
    boolean addressFound;

    Order(boolean validCoupon, boolean paymentSuccess, boolean addressFound) {
        this.validCoupon = validCoupon;
        this.paymentSuccess = paymentSuccess;
        this.addressFound = addressFound;
    }

    void placeOrder()
            throws InvalidCouponException,
                   PaymentGatewayTimeoutException,
                   AddressNotFoundException {

        if (!validCoupon) {
            throw new InvalidCouponException("Invalid coupon applied");
        }

        if (!paymentSuccess) {
            throw new PaymentGatewayTimeoutException("Payment gateway timeout");
        }

        if (!addressFound) {
            throw new AddressNotFoundException("Delivery address not found");
        }

        System.out.println("Order placed successfully");
    }
}

public class Main8 {
	public static void main(String[] args) {
		Order order = new Order(true, true, true);

        try {
            order.placeOrder();
        } catch (InvalidCouponException e) {
            System.out.println(e.getMessage());
        } catch (PaymentGatewayTimeoutException e) {
            System.out.println(e.getMessage());
        } catch (AddressNotFoundException e) {
            System.out.println(e.getMessage());
        }
	}
}
