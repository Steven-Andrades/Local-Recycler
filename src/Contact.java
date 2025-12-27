/**
 * Contact class hold information about a Local Recycling business.
 */

public class Contact implements Comparable
{
    public String Name;
    public String Address;
    public String Phone;
    public String WebSite;
    public String Recycle;

    public Contact()
    {

    }

    public Contact(String name, String address, String phone, String webSite, String recycle)
    {
        Name = name;
        Address = address;
        Phone = phone;
        WebSite = webSite;
        Recycle = recycle;
    }

    @Override
    public String toString() { return Name + ";" + Address + ";" + Phone + ";" + WebSite + ";" + Recycle; }

    @Override
    public int compareTo(Object other)
    {
        if (other instanceof String)
        {
            //Parse the other from an object type to a String type then store it
            String searchTerm = (String)other;
            //Use the inbuilt compare method from the string class to compare the name string of this object
            //against the provided search string.
            return this.Name.toUpperCase().compareTo(searchTerm.toUpperCase());
        }

        //Parse the other from an object type to a contact type then store it
        Contact otherContact = (Contact)other;
        //Use the inbuilt compare method from the string class to compare the name string of this object
        //against the name fo the other object. Then return the result.
        return this.Name.toUpperCase().compareTo(otherContact.Name.toUpperCase());
    }
}