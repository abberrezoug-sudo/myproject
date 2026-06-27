public enum StatusProposal {
    Waiting,
    Rejected,
    Accepted;

    public StatusProposal changeStatus(StatusProposal newStatus) {
        return newStatus;
    }
}
