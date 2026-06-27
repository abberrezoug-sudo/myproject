import java.util.ArrayList;
import java.util.List;

public class User {
    private int userId;
    private int departmentId;
    private String userUsername;
    private String userPassword;
    private String userName;
    private Gender userGender;
    private String userEmail;
    private RoleUser userRole;
    private Login login;
    private final List<Proposal> proposals;
    private final List<Report> reports;

    public User(int userId, int departmentId, String userUsername, String userPassword, String userName, Gender userGender, String userEmail, RoleUser userRole) {
        this.userId = userId;
        this.departmentId = departmentId;
        this.userUsername = userUsername;
        this.userPassword = userPassword;
        this.userName = userName;
        this.userGender = userGender;
        this.userEmail = userEmail;
        this.userRole = userRole;
        this.login = new Login(userUsername, userPassword);
        this.proposals = new ArrayList<>();
        this.reports = new ArrayList<>();
    }

    public int getUserId() {
        return userId;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getUserUsername() {
        return userUsername;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public String getUserName() {
        return userName;
    }

    public Gender getUserGender() {
        return userGender;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public RoleUser getUserRole() {
        return userRole;
    }

    public Login getLogin() {
        return login;
    }

    public List<Proposal> getProposals() {
        return proposals;
    }

    public List<Report> getReports() {
        return reports;
    }

    public void userLogin() {
        login.loginStatus();
    }

    public void addProposal(Proposal proposal) {
        if (proposal != null && !proposals.contains(proposal)) {
            proposals.add(proposal);
        }
    }

    public void viewProposal(Proposal proposal) {
        if (proposal != null) {
            proposal.viewProposal();
        }
    }

    public void confirmProposal(Proposal proposal) {
        if (proposal != null) {
            proposal.updateProposal(proposal.getProposalTitle(), proposal.getProposalText(), StatusProposal.Accepted);
        }
    }

    public void createReports(Report report) {
        if (report != null && !reports.contains(report)) {
            reports.add(report);
        }
    }

    public void viewReports() {
        // view reports logic can be added here
    }

    public void updateDepartment(int departmentId) {
        this.departmentId = departmentId;
    }

    @Override
    public String toString() {
        return "User[userId=" + userId + ", departmentId=" + departmentId + ", userUsername=" + userUsername
                + ", userName=" + userName + ", userGender=" + userGender + ", userEmail=" + userEmail
                + ", userRole=" + userRole + ", proposals=" + proposals.size() + ", reports=" + reports.size() + "]";
    }
}
