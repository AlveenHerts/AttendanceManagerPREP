package Model;

/*
*Class for an individual student
*Encapsulates attendance-related data and calculations
*/

public class Student {

    private String name;
    private int sessionsAttended;
    private int totalSessions;

    public Student(String name) {
        this.name = name;
        this.sessionsAttended = 0;
        this.totalSessions = 0;
    }

    public String getName() {
        return name;
    }

    /*
    *Records present for a session by incrementing both attended sessions and total sessions
    */
    public void markPresent() {
        sessionsAttended++;
        totalSessions++;
    }

    /*
     *Records absent for a session by incrementing total sessions only
    */
    public void markAbsent() {
        totalSessions++;
    }

    /*
     *determine attendance percentage
    */
    public double getAttendancePercentage() {
        return 0.0;
    }

    /*
     *determine number of absences
    */
    public int getAbsences() {
        return 0;
    }

    /*
     * set attendance flag
    */
    public String getAttendanceStatus() {
        return "****unknown";
    }
}
