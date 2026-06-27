import java.util.ArrayList;
import java.util.List;

public class Investor {
    private String name;
    private final String nationality;
    private final List<Investment> investments;

    public Investor(String name, String nationality) {
        this.name = name;
        this.nationality = nationality;
        this.investments = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getNationality() {
        return nationality;
    }

    public List<Investment> getInvestments() {
        return investments;
    }

    public void create() {
        // Creation logic for investor.
    }

    public void delete() {
        investments.forEach(inv -> inv.delete());
        investments.clear();
    }

    public void updateName(String name) {
        this.name = name;
    }

    public void createLinkObjectInvestment(Investment investment) {
        if (investment != null && !investments.contains(investment)) {
            investments.add(investment);
            investment.setInvestor(this);
        }
    }

    public void deleteLinkObjectInvestment(Investment investment) {
        if (investments.remove(investment)) {
            if (investment.getInvestor() == this) {
                investment.setInvestor(null);
            }
        }
    }

    @Override
    public String toString() {
        return "Investor[name=" + name + ", nationality=" + nationality + ", investments=" + investments.size() + "]";
    }
}
