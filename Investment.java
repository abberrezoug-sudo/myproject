public class Investment {
    private int capital;
    private Company company;
    private Investor investor;

    public Investment(int capital) {
        this.capital = capital;
    }

    public int getCapital() {
        return capital;
    }

    public Company getCompany() {
        return company;
    }

    public Investor getInvestor() {
        return investor;
    }

    public void setCapital(int capital) {
        this.capital = capital;
    }

    protected void setCompany(Company company) {
        this.company = company;
    }

    protected void setInvestor(Investor investor) {
        this.investor = investor;
    }

    public void create() {
        // Creation logic for investment.
    }

    public void delete() {
        if (company != null) {
            company.deleteLinkOwns(this);
        }
        if (investor != null) {
            investor.deleteLinkObjectInvestment(this);
        }
    }

    @Override
    public String toString() {
        return "Investment[capital=" + capital + ", company=" + (company != null ? company.getName() : "none")
                + ", investor=" + (investor != null ? investor.getName() : "none") + "]";
    }
}
