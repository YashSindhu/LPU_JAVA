package Exceptions;

class PatientIdException extends Exception{
	PatientIdException(String msg){
		super(msg);
	}
}

class DatabaseConnectionException extends Exception{
	DatabaseConnectionException(String msg){
		super(msg);
	}
}

class PatientRecordSystem {

    boolean dbConnected;
    int validPatientId = 101;

    PatientRecordSystem(boolean dbConnected) {
        this.dbConnected = dbConnected;
    }

    void accessRecord(int patientId)
            throws PatientIdException, DatabaseConnectionException {

        if (!dbConnected) {
            throw new DatabaseConnectionException("Database connection failed");
        }

        if (patientId != validPatientId) {
            throw new PatientIdException("Patient ID does not exist");
        }

        System.out.println("Patient record accessed successfully");
    }
}


public class Main7 {
	public static void main(String[] args) {

        PatientRecordSystem prs = new PatientRecordSystem(true);

        try {
            prs.accessRecord(102);   
        } catch (PatientIdException e) {
            System.out.println(e.getMessage());
        } catch (DatabaseConnectionException e) {
            System.out.println(e.getMessage());
        }
    }
}
