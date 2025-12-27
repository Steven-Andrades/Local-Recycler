import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;


/**
 * Manages interactions between the application and the data store. The data store is a text file
 * containing semicolon delimited values.
 */
public class FileManager
{
    String fileName = "LocalRecycler.csv";


    /**
     * Writes the provided data to the file store in semicolon-delimited format using a buffered reader.
     *
     * @param contactsData An array of Contact class objects holding Name, Email, Phone and Address fields
     */
    public void WriteToFile(Contact[] contactsData)
    {
        try
        {
            //Creates the class used to write to our file. This uses a file writer and our filename
            //as an input so it knows where to connect.
            BufferedWriter output = new BufferedWriter(new FileWriter(fileName));
            //loop through all the contacts in the provided data array
            for (int i = 0; i < contactsData.length; i++)
            {
                //If the current index is empty, meaning there is no data left to write
                if (contactsData[i] == null)
                {
                    //Break the loop and stop it from running
                    break;
                }
                //Otherwise, write the current index to the file and start a new line
                output.write(contactsData[i].toString());
                output.newLine();
            }
            //Close the writer, which will make it push all the data it was provided to the file.
            output.close();
        }
        catch (Exception ex)
        {
            //If something goes wrong print an error message with the exception details/
            System.out.println(ex.getMessage());
        }
    }


    /**
     * Reads the file data from the data store and then puts them into an array for use. Then puts the array and
     * count of entries retrieved in a container.
     *
     * @return A FileData object which acts as a container for the data and the count of how many entries were read.
     */
    public FileData ReadFromFile()
    {
        //Create anb empty FileData object that can be handed our data as it is read from the file
        FileData data = new FileData();
        data.contactsData = new Contact[100];
        data.count = 0;

        try
        {
            //Create the reader class for accessing our file. This needs a file readon component and the
            //files name to be provided as inputs for it to work.
            BufferedReader input = new BufferedReader(new FileReader(fileName));
            //Create a string variable to hold each line that is read in
            String line;
            //Read the next line in and store it in the variable. Then check if it is null or not.
            //If the line variable has content the loop will run
            while ((line = input.readLine()) != null)
            {
                //Split the line where the semicolons are and store the remaining pieces as separate
                //strings in a temporary array
                String[] temp = line.split(";");
                //Go to the contacts data in the file data object and make the next index hold
                //a new contact with the details we just retrieved
                data.contactsData[data.count] = new Contact(temp[0],temp[1],temp[2],temp[3], temp[4]);
                //Increase our count to specify we have 1 more entry in the array.
                data.count++;
            }


            //Close the reader to free the file up for future connections.
            input.close();
        }
        catch (Exception ex)
        {
            //If an error occurs show an error message and then set the FileData back to empty
            //to indicate the issue to the frontend when it is returned.
            System.out.println();
            data.contactsData = null;
            data.count = 0;
        }
        //Return our file data object
        return data;
    }
}
