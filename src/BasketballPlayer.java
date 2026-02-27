import java.util.Comparator;

public class BasketballPlayer implements Comparable<BasketballPlayer> {
    String firstName;
    String lastName;
    double shotsMade;
    double shotsTookOf;
    double shotsBlocked;
    double goodPassMade;
    double ballLost;

    double totalPoints(){
        double result = shotsMade - shotsTookOf + (2 * shotsBlocked) + (1.5 * goodPassMade) - (2 * ballLost);
        return result;
    }

    public BasketballPlayer(String firstName, String lastName, double shotsMade, double shotsTookOf, double shotsBlocked, double goodPassMade, double ballLost) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.shotsMade = shotsMade;
        this.shotsTookOf = shotsTookOf;
        this.shotsBlocked = shotsBlocked;
        this.goodPassMade = goodPassMade;
        this.ballLost = ballLost;
    }

    public String getFirstName() {return firstName;}
    public void setFirstName(String firstName) {this.firstName = firstName;}

    public String getLastName() {return lastName;}
    public void setLastName(String lastName) {this.lastName = lastName;}

    public double getShotsMade() {return shotsMade;}
    public void setShotsMade(double shotsMade) {this.shotsMade = shotsMade;}

    public double getShotsTookOf() {return shotsTookOf;}
    public void setShotsTookOf(double shotsTookOf) {this.shotsTookOf = shotsTookOf;}

    public double getShotsBlocked() {return shotsBlocked;}
    public void setShotsBlocked(double shotsBlocked) {this.shotsBlocked = shotsBlocked;}

    public double getGoodPassMade() {return goodPassMade;}
    public void setGoodPassMade(double goodPassMade) {this.goodPassMade = goodPassMade;}

    public double getBallLost() {return ballLost;}
    public void setBallLost(double ballLost) {this.ballLost = ballLost;}

    @Override
    public int compareTo(BasketballPlayer o) {
        return Double.compare(this.totalPoints(), o.totalPoints());
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " Total Points: " + totalPoints();
    }
}
