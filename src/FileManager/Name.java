package FileManager;
import FileManager.Interfaces.IComparable;

public class Name implements IComparable<Name> {
    private String _firstName;
    private String _lastName;

    public Name(String firstName, String lastName) {
        _firstName = firstName;
        _lastName = lastName;
    }

    public Name(String[] name){
        _firstName = name[0];
        _lastName = name[1];
        //System.out.println(this.toString());
    }

    public String GetFirstName(){
        return _firstName;
    }

    public String GetLastName(){
        return _lastName;
    }

    public void SetFirstName(String firstName){
        _firstName = firstName;
    }

    public void SetLastName(String lastName){
        _lastName = lastName;
    }

    @Override
    public String toString() {
        return _lastName + "," + _firstName;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(!(obj instanceof Name)){
            return false;
        }
        Name other = (Name)obj;
        return _firstName.equals(other.GetFirstName()) && _lastName.equals(other.GetLastName());
    }

    @Override
    public int hashCode() {
        return _firstName.hashCode() + _lastName.hashCode();
    }

    //This comparison function sorts by last name first, then the first name if the lastnames are the same
    @Override
    public int CompareTo(Name o) {
        int compareLastName = _lastName.compareTo(o.GetLastName());
        if(compareLastName != 0){
            return compareLastName;
        }
        return _firstName.compareTo(o.GetFirstName());
    }
}
