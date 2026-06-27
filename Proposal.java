public class Proposal {
    private String proposalCode;
    private String proposalTitle;
    private String proposalText;
    private String proposalDate;
    private StatusProposal proposalStatus;
    private int applicantId;

    public Proposal(String proposalCode, String proposalTitle, String proposalText, String proposalDate, StatusProposal proposalStatus, int applicantId) {
        this.proposalCode = proposalCode;
        this.proposalTitle = proposalTitle;
        this.proposalText = proposalText;
        this.proposalDate = proposalDate;
        this.proposalStatus = proposalStatus;
        this.applicantId = applicantId;
    }

    public String getProposalCode() {
        return proposalCode;
    }

    public String getProposalTitle() {
        return proposalTitle;
    }

    public String getProposalText() {
        return proposalText;
    }

    public String getProposalDate() {
        return proposalDate;
    }

    public StatusProposal getProposalStatus() {
        return proposalStatus;
    }

    public int getApplicantId() {
        return applicantId;
    }

    public void viewProposal() {
        // view logic can be added here
    }

    public void viewStatus() {
        // view status logic can be added here
    }

    public void updateProposal(String title, String text, StatusProposal status) {
        this.proposalTitle = title;
        this.proposalText = text;
        this.proposalStatus = status;
    }

    public void deleteProposal() {
        // delete logic can be added here
    }

    public void archiveProposal() {
        this.proposalStatus = StatusProposal.Rejected;
    }

    public void viewApplicant(int applicantId) {
        this.applicantId = applicantId;
    }

    @Override
    public String toString() {
        return "Proposal[proposalCode=" + proposalCode + ", proposalTitle=" + proposalTitle + ", proposalText=" + proposalText
                + ", proposalDate=" + proposalDate + ", proposalStatus=" + proposalStatus + ", applicantId=" + applicantId + "]";
    }
}
