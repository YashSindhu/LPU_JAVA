package Exceptions;

class InternetDisconnectionException extends Exception{
	InternetDisconnectionException(String msg){
		super(msg);
	}
}

class SessionTimeoutException extends Exception{
	SessionTimeoutException(String msg){
		super(msg);
	}
}

class FileUploadException extends Exception{
	FileUploadException(String msg){
		super(msg);
	}
}

class OnlineExam {

    boolean internet;
    boolean sessionActive;
    boolean fileUploaded;

    OnlineExam(boolean internet, boolean sessionActive, boolean fileUploaded) {
        this.internet = internet;
        this.sessionActive = sessionActive;
        this.fileUploaded = fileUploaded;
    }

    void submitExam() throws InternetDisconnectionException,
                              SessionTimeoutException,
                              FileUploadException {

        if (!internet) {
            throw new InternetDisconnectionException("Internet disconnected");
        }

        if (!sessionActive) {
            throw new SessionTimeoutException("Session timed out");
        }

        if (!fileUploaded) {
            throw new FileUploadException("File upload failed");
        }

        System.out.println("Exam submitted successfully");
    }
}

public class Main6 {
	public static void main(String[] args) {
		OnlineExam exam = new OnlineExam(true, false, true);

        try {
            exam.submitExam();
        } catch (InternetDisconnectionException e) {
            System.out.println(e.getMessage());
        } catch (SessionTimeoutException e) {
            System.out.println(e.getMessage());
        } catch (FileUploadException e) {
            System.out.println(e.getMessage());
        }
	}
}
