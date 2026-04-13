package testbag;

public class Test {
    private int autoNumber;
    private String personName;

    public int getAutoNumber() {
        return this.autoNumber;
    }
    public void setAutoNumber(int autoNumber) {this.autoNumber = autoNumber;}
    public String getPersonName() {
        return this.personName;
    }
    public void setPersonName(String personName) {this.personName = personName;}

    public Test() {
        this.autoNumber = 0;
        this.personName = "";
    }

    public Test(int autoNumber,String personName) {
        this.autoNumber = autoNumber;
        this.personName = personName;
    }
}
