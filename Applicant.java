public class Applicant {
    private int applicantId;
    private String applicantName;
    private String applicantJob;
    private String applicantAddress;
    private Gender applicantGender;
    private char applicantTel;

    public Applicant(int applicantId, String applicantName, String applicantJob, String applicantAddress, Gender applicantGender, char applicantTel) {
        this.applicantId = applicantId;
        this.applicantName = applicantName;
        this.applicantJob = applicantJob;
        this.applicantAddress = applicantAddress;
        this.applicantGender = applicantGender;
        this.applicantTel = applicantTel;
    }

    public int getApplicantId() {
        return applicantId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public String getApplicantJob() {
        return applicantJob;
    }

    public String getApplicantAddress() {
        return applicantAddress;
    }

    public Gender getApplicantGender() {
        return applicantGender;
    }

    public char getApplicantTel() {
        return applicantTel;
    }

    public void insertApplicant() {
        // insert logic can be added here
    }

    public void updateApplicant(String name, String job, String address, Gender gender, char tel) {
        this.applicantName = name;
        this.applicantJob = job;
        this.applicantAddress = address;
        this.applicantGender = gender;
        this.applicantTel = tel;
    }

    public void deleteApplicant() {
        // delete logic can be added here
    }

    @Override
    public String toString() {
        return "Applicant[applicantId=" + applicantId + ", applicantName=" + applicantName + ", applicantJob=" + applicantJob
                + ", applicantAddress=" + applicantAddress + ", applicantGender=" + applicantGender + ", applicantTel=" + applicantTel + "]";
    }
}
