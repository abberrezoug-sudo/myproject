import java.util.ArrayList;
import java.util.List;

public class Report {
    private int reportCode;
    private String reportDate;
    private final List<Proposal> proposals;

    public Report(int reportCode, String reportDate) {
        this.reportCode = reportCode;
        this.reportDate = reportDate;
        this.proposals = new ArrayList<>();
    }

    public int getReportCode() {
        return reportCode;
    }

    public String getReportDate() {
        return reportDate;
    }

    public List<Proposal> getProposals() {
        return proposals;
    }

    public void viewReports() {
        // view reports logic can be added here
    }

    public void createReports() {
        // create reports logic can be added here
    }

    public void addProposal(Proposal proposal) {
        if (proposal != null && !proposals.contains(proposal)) {
            proposals.add(proposal);
        }
    }

    public void removeProposal(Proposal proposal) {
        proposals.remove(proposal);
    }

    @Override
    public String toString() {
        return "Report[reportCode=" + reportCode + ", reportDate=" + reportDate + ", proposals=" + proposals.size() + "]";
    }
}
