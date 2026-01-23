package Exceptions;


class WrongCredentialsException extends Exception {
    WrongCredentialsException(String msg) {
        super(msg);
    }
}

class ServerDownException extends Exception {
    ServerDownException(String msg) {
        super(msg);
    }
}

class TokenExpiredException extends Exception {
    TokenExpiredException(String msg) {
        super(msg);
    }
}

class MobileAppLogin {

    boolean serverUp;
    boolean tokenValid;
    String correctUser = "admin";
    String correctPass = "1234";

    MobileAppLogin(boolean serverUp, boolean tokenValid) {
        this.serverUp = serverUp;
        this.tokenValid = tokenValid;
    }

    void login(String username, String password)
            throws WrongCredentialsException,
                   ServerDownException,
                   TokenExpiredException {

        if (!serverUp) {
            throw new ServerDownException("Server is down");
        }

        if (!tokenValid) {
            throw new TokenExpiredException("Session token expired");
        }

        if (!username.equals(correctUser) || !password.equals(correctPass)) {
            throw new WrongCredentialsException("Wrong username or password");
        }

        System.out.println("Login successful");
    }
}


public class Main10 {
	public static void main(String[] args) {
		 MobileAppLogin app = new MobileAppLogin(true, true);
	        try {
	            app.login("admin", "1234");   // change values to test
	        } catch (WrongCredentialsException e) {
	            System.out.println(e.getMessage());
	        } catch (ServerDownException e) {
	            System.out.println(e.getMessage());
	        } catch (TokenExpiredException e) {
	            System.out.println(e.getMessage());
	        }
	        
	}
}
