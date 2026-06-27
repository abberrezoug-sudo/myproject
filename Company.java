import java.util.ArrayList;
import java.util.List;

public class Company {
    private String name;
    private int totalCapital;
    private City locatedIn;
    private final List<Investment> investments;

    public Company(String name, int totalCapital) {
        this.name = name;
        this.totalCapital = totalCapital;
        this.investments = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getTotalCapital() {
        return totalCapital;
    }

    public City getLocatedIn() {
        return locatedIn;
    }

    public List<Investment> getInvestments() {
        return investments;
    }

    public void create() {
        // Creation logic for company.
    }

    public void delete() {
        investments.forEach(inv -> inv.delete());
        investments.clear();
        locatedIn = null;
    }

    public void updateName(String name) {
        this.name = name;
    }

    public void createLinkOwns(Investment investment) {
        if (investment != null && !investments.contains(investment)) {
            investments.add(investment);
            investment.setCompany(this);
        }
    }

    public void deleteLinkOwns(Investment investment) {
        if (investments.remove(investment)) {
            if (investment.getCompany() == this) {
                investment.setCompany(null);
            }
        }
    }

    public void createLinkLocatedIn(City city) {
        this.locatedIn = city;
    }

    public void deleteLinkLocatedIn() {
        this.locatedIn = null;
    }

    public void createLinkObjectInvestment(Investment investment) {
        createLinkOwns(investment);
    }

    public void deleteLinkObjectInvestment(Investment investment) {
        deleteLinkOwns(investment);
    }

    @Override
    public String toString() {
        return "Company[name=" + name + ", totalCapital=" + totalCapital + ", locatedIn="
                + (locatedIn != null ? locatedIn.getName() : "none") + ", investments=" + investments.size() + "]";
    }
}
