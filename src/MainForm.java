import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Arrays;

/**
 * Mainform class creates and handles the UI elements and their components as well as the functionality of components
 * when a user interacts with the interface.
 */
public class MainForm extends JFrame implements ActionListener
{
    // Create file manager class to be used later.
    FileManager fileManager = new FileManager();

    // The layout system to position components in the window.
    SpringLayout layout = new SpringLayout();

    // Declare the variables for all components in the window.
    JLabel lblTItle, lblName, lblAddress, lblPhone, lblWebSite, lblRecycle, lblFind, lblOutput;
    JTextField txtName, txtAddress, txtPhone, txtWebSite, txtFind;
    JTextField txtNameBox, txtAddressBox, txtPhoneBox, txtWebSiteBox, txtRecycleBox, txtFindBox, txtOutputBox;
    JTextArea txtRecycle;
    JButton btnFind, btnNew, btnSave, btnDelete, btnExit;
    JButton btnFirst, btnPrevious, btnNext, btnLast;
    JButton btnSort, btnBinary, btnFilter;
    JTextField txtFilter;
    JTextArea txtOutput;

    Contact[] contactsArray = new Contact[100];
    int numberOfEntries = 0;
    int currentEntry = 0;
    // Adds variable to be a toggle between saves.
    boolean isNewEntry = false;

    /**
     * Constructor of a class runs as soon as the class is crated and runs the code in it.
     */
    public MainForm()
    {
        // Size of the window frame.
        setSize(600,540);

        // Set a border and background colour around the main form panel.
        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(new CompoundBorder(
                new EmptyBorder(4,4,4,4),
                new LineBorder(new Color(0,97,0),3)
        ));
        mainPanel.setBackground(Color.WHITE);
        setContentPane(mainPanel);

        // Window frame relative to null, centres it on screen.
        setLocationRelativeTo(null);
        // Tells form to use layout system we made when making component positions.
        setLayout(layout);

        // Adds window listener to form using window adapter class. This will listen for when window
        // starts closing when the X button is pressed and shuts down the application forcefully.
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        // Position our left labels using the UI builder library. All other labels are built underneath the
        // previous component. And also set the label title colour to green and the rest below it white.
        lblTItle = UIBuilderLibrary.BuildJLabelWithNorthWestAnchor("Local Recycler Contacts",20,10,
                layout,this);
        // Set the title font, size and colour.
        lblTItle.setFont(new Font("Verdana",Font.BOLD,25));
        lblTItle.setForeground(new Color(0,91,12));
        add(lblTItle);
        lblName = UIBuilderLibrary.BuildJLabelInlineBelow("Business Name:", 18, layout, lblTItle);
        lblName.setForeground(Color.WHITE);
        add(lblName);
        lblAddress = UIBuilderLibrary.BuildJLabelInlineBelow("Address:", 12, layout, lblName);
        lblAddress.setForeground(Color.WHITE);
        add(lblAddress);
        lblPhone = UIBuilderLibrary.BuildJLabelInlineBelow("Phone:", 12, layout, lblAddress);
        lblPhone.setForeground(Color.WHITE);
        add(lblPhone);
        lblWebSite = UIBuilderLibrary.BuildJLabelInlineBelow("Web Site:", 12,layout, lblPhone);
        lblWebSite.setForeground(Color.WHITE);
        add(lblWebSite);
        lblRecycle = UIBuilderLibrary.BuildJLabelInlineBelow("Recycles:", 12,layout, lblWebSite);
        lblRecycle.setForeground(Color.WHITE);
        add(lblRecycle);

        // Create our left text fields next to the labels on the right. The first position is based on the first
        // label to the right of it, then the rest positioned blow the first text field.
        txtName = UIBuilderLibrary.BuildJTextFieldInlineToRight(20,30,layout,lblName);
        txtName.setBorder(new LineBorder(Color.BLUE, 2));
        add(txtName);
        txtAddress = UIBuilderLibrary.BuildJTextFieldInlineBelow(20,8,layout,txtName);
        txtAddress.setBorder(new LineBorder(Color.BLUE, 2));
        add(txtAddress);
        txtPhone = UIBuilderLibrary.BuildJTextFieldInlineBelow(10,8,layout,txtAddress);
        txtPhone.setBorder(new LineBorder(Color.BLUE, 2));
        add(txtPhone);
        txtWebSite = UIBuilderLibrary.BuildJTextFieldInlineBelow(20,8,layout,txtPhone);
        txtWebSite.setBorder(new LineBorder(Color.BLUE, 2));
        add(txtWebSite);
        // Create JText area and put it in txtRecycle variable.
        txtRecycle = new JTextArea();
        // Turn line wrap on for text area.
        txtRecycle.setLineWrap(true);
        // Prevent words from being cut off in the next line.
        txtRecycle.setWrapStyleWord(true);
        // Change border color of the text area.
        txtRecycle.setBorder(new LineBorder(Color.BLUE, 1));
        // Create a scroll pane and throw it in the text area box. Allows a scrollbar to be added.
        JScrollPane scroll = new JScrollPane(txtRecycle);
        // Set size of the scroll pane.
        scroll.setPreferredSize(new Dimension(225,60));
        // Set scroll pane to show up when needed.
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        // Set the position of the scroll pane and add it.
        layout.putConstraint(SpringLayout.WEST,scroll,0,SpringLayout.WEST,txtWebSite);
        layout.putConstraint(SpringLayout.NORTH,scroll,8,SpringLayout.SOUTH,txtWebSite);
        add(scroll);

        // Add the find label and text field. The find label will be positioned on the top right,
        // then the text field to the right of the label, and all the buttons will sit under the find label.
        lblFind = UIBuilderLibrary.BuildJLabelWithNorthWestAnchor("Find:",400,20,layout,this);
        lblFind.setForeground(Color.WHITE);
        add(lblFind);
        txtFind = UIBuilderLibrary.BuildJTextFieldInlineToRight(10,20,layout,lblFind);
        txtFind.setBorder(new LineBorder(Color.BLUE, 2));
        add(txtFind);
        // Now we add the buttons under the find label and text field. The first position is on the top right
        // and the rest sit directly below it from there. Also, explicitly set some underscore for some letters.
        btnFind = UIBuilderLibrary.BuildJButtonInlineBelow(159,25,"Find",6,this,
                layout,lblFind);
        btnFind.setMnemonic('F');
        btnFind.setDisplayedMnemonicIndex(0);
        add(btnFind);
        btnNew = UIBuilderLibrary.BuildJButtonInlineBelow(159,25,"New",10,this,
                layout,btnFind);
        btnNew.setMnemonic('N');
        btnNew.setDisplayedMnemonicIndex(0);
        add(btnNew);
        btnSave = UIBuilderLibrary.BuildJButtonInlineBelow(159,25,"Save",5,this,
                layout,btnNew);
        btnSave.setMnemonic('S');
        btnSave.setDisplayedMnemonicIndex(0);
        add(btnSave);
        btnDelete = UIBuilderLibrary.BuildJButtonInlineBelow(159,25,"Delete",5,this,
                layout,btnSave);
        btnDelete.setMnemonic('D');
        btnDelete.setDisplayedMnemonicIndex(0);
        // Add delete button further down to make space for navigation inputs.
        add(btnDelete);
        btnExit = UIBuilderLibrary.BuildJButtonInlineBelow(159,25,"Exit",45,this,
                layout,btnDelete);
        btnExit.setMnemonic('S');
        btnExit.setDisplayedMnemonicIndex(0);
        add(btnExit);

        // Add the navigation buttons between the Delete and Exit buttons.Then set the margins for each buttons so the
        // string can be seen in the UI.
        btnFirst = UIBuilderLibrary.BuildJButtonInlineBelow(35,25,"|<",40,this,
                layout,btnSave);
        btnFirst.setMargin(new Insets(0,0,0,0));
        add(btnFirst);
        btnPrevious = UIBuilderLibrary.BuildJButtonInlineToRight(35,25,"<<",5,this,
                layout,btnFirst);
        btnPrevious.setMargin(new Insets(0,0,0,0));
        add(btnPrevious);
        btnNext = UIBuilderLibrary.BuildJButtonInlineToRight(35,25,">>",9,this,
                layout,btnPrevious);
        btnNext.setMargin(new Insets(0,0,0,0));
        add(btnNext);
        btnLast = UIBuilderLibrary.BuildJButtonInlineToRight(35,25,">|",5,this,
                layout,btnNext);
        btnLast.setMargin(new Insets(0,0,0,0));
        add(btnLast);

        // Add the bottom part of the buttons, labels and fields. First button sits under the Recycle label and the rest
        // to the right of the buttons.
        btnSort = UIBuilderLibrary.BuildJButtonInlineBelow(120,25,"Sort by Busn Name",
                60,this,layout,lblRecycle);
        btnSort.setFont(new Font("Arial", Font.BOLD, 11));
        btnSort.setMargin(new Insets(0,0,0,0));
        btnSort.setMnemonic('o');
        btnSort.setDisplayedMnemonicIndex(1);
        add(btnSort);
        btnBinary = UIBuilderLibrary.BuildJButtonInlineToRight(169,25,"Binary Search by Busn Name:",
                5, this,layout,btnSort);
        btnBinary.setFont(new Font("Arial", Font.BOLD, 11));
        btnBinary.setMargin(new Insets(0,0,0,0));
        btnBinary.setMnemonic('B');
        btnBinary.setDisplayedMnemonicIndex(0);
        add(btnBinary);
        btnFilter = UIBuilderLibrary.BuildJButtonInlineToRight(130,25,"Filter by:",
                5,this,layout,btnBinary);
        btnFilter.setFont(new Font("Arial", Font.BOLD, 11));
        btnFilter.setMargin(new Insets(0,0,0,0));
        btnFilter.setMnemonic('i');
        btnFilter.setDisplayedMnemonicIndex(1);
        add(btnFilter);
        // Set filter text field.
        txtFilter = UIBuilderLibrary.BuildJTextFieldInlineToRight(9,7,layout,btnFilter);
        txtFilter.setBorder(new LineBorder(Color.BLUE, 2));
        txtFilter.setPreferredSize(new Dimension(30,25));
        add(txtFilter);
        // Set data output label.
        lblOutput = UIBuilderLibrary.BuildJLabelInlineBelow("Recyclers List:", 6, layout, btnSort);
        add(lblOutput);
        lblOutput.setForeground(Color.WHITE);
        // Set data output area below the data list label for sorting and filtering outputs.
        txtOutput = new JTextArea();
        // Commented out line wrap because output was harder to read.
        //txtOutput.setLineWrap(true);
        txtOutput.setWrapStyleWord(true);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtOutput.setBorder(new LineBorder(Color.BLUE, 1));
        JScrollPane outputPane = new JScrollPane(txtOutput);
        outputPane.setPreferredSize(new Dimension(550,160));
        outputPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        layout.putConstraint(SpringLayout.NORTH, outputPane,10,SpringLayout.SOUTH, lblOutput);
        layout.putConstraint(SpringLayout.WEST, outputPane,10,SpringLayout.WEST,this);
        add(outputPane);

        // Set the positions of the label background boxes, each box will sit within their own labels tags and then set
        // the label background colours to green.
        txtNameBox = UIBuilderLibrary.BuildJTextFieldWithNorthWestAnchor(10,-2,0,layout,lblName);
        txtNameBox.setEditable(false);
        txtNameBox.setFocusable(false);
        txtNameBox.setOpaque(true);
        txtNameBox.setBackground(new Color(32,114,98));
        add(txtNameBox);
        txtAddressBox = UIBuilderLibrary.BuildJTextFieldWithNorthWestAnchor(10,-2,0,layout,lblAddress);
        txtAddressBox.setEditable(false);
        txtAddressBox.setFocusable(false);
        txtAddressBox.setOpaque(true);
        txtAddressBox.setBackground(new Color(32,114,98));
        add(txtAddressBox);
        txtPhoneBox = UIBuilderLibrary.BuildJTextFieldWithNorthWestAnchor(10,-2,0,layout,lblPhone);
        txtPhoneBox.setEditable(false);
        txtPhoneBox.setFocusable(false);
        txtPhoneBox.setOpaque(true);
        txtPhoneBox.setBackground(new Color(32,114,98));
        add(txtPhoneBox);
        txtWebSiteBox = UIBuilderLibrary.BuildJTextFieldWithNorthWestAnchor(10,-2,0,layout,lblWebSite);
        txtWebSiteBox.setEditable(false);
        txtWebSiteBox.setFocusable(false);
        txtWebSiteBox.setOpaque(true);
        txtWebSiteBox.setBackground(new Color(32,114,98));
        add(txtWebSiteBox);
        txtRecycleBox = UIBuilderLibrary.BuildJTextFieldWithNorthWestAnchor(10,-2,0,layout,lblRecycle);
        txtRecycleBox.setEditable(false);
        txtRecycleBox.setFocusable(false);
        txtRecycleBox.setOpaque(true);
        txtRecycleBox.setBackground(new Color(32,114,98));
        add(txtRecycleBox);
        txtFindBox = UIBuilderLibrary.BuildJTextFieldWithNorthWestAnchor(4,-2,0,layout,lblFind);
        txtFindBox.setEditable(false);
        txtFindBox.setFocusable(false);
        txtFindBox.setOpaque(true);
        txtFindBox.setBackground(new Color(32,114,98));
        add(txtFindBox);
        txtOutputBox = UIBuilderLibrary.BuildJTextFieldWithNorthWestAnchor(49,-2,0,layout, lblOutput);
        txtOutputBox.setEditable(false);
        txtOutputBox.setFocusable(false);
        txtOutputBox.setOpaque(true);
        txtOutputBox.setBackground(new Color(32,114,98));
        add(txtOutputBox);

        // Get file manager to read from the file and then store the results in a variable.
        FileData data = fileManager.ReadFromFile();

        // Check if the data was retrieved successfully.
        if (data.contactsData == null)
        {
            // If not, popup an error message.
            JOptionPane.showMessageDialog(this,"Error loading file. Please restart and try " +
                    "again.");
        }
        else
        {
            // Otherwise, add the data to the array in the main form and update the numberOfEntries value.
            contactsArray = data.contactsData;
            numberOfEntries = data.count;
        }

        DisplayCurrentEntry();
        // Set the window and components visible and creates them onto the screen. This is needed to avoid
        // unusual UI behaviours or errors.
        setVisible(true);
    }

    private void DisplayCurrentEntry()
    {
        // Check the array has existing entries.
        if (numberOfEntries == 0)
        {
            // Return out of the method and do nothing.
            ClearFormForNewEntry();
            return;
        }
        // Otherwise, go to each text field in the main form and copy the data from the index number that matches the
        // current entry variable in the array and get its related values.
        txtName.setText(contactsArray[currentEntry].Name);
        txtAddress.setText(contactsArray[currentEntry].Address);
        txtPhone.setText(contactsArray[currentEntry].Phone);
        txtWebSite.setText(contactsArray[currentEntry].WebSite);
        txtRecycle.setText(contactsArray[currentEntry].Recycle);
    }

    /**
     * Setups of action events for buttons when they are pressed.
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e)
    {
        // If save or new button was pressed with no changes, set isNewEntry as false to avoid issues.
        if(e.getSource() != btnNew && e.getSource() != btnSave)
        {
            isNewEntry = false;
        }

        if (e.getSource() == btnNew)
        {
            if (numberOfEntries == contactsArray.length)
            {
                // If data list is full, let user know and stop there.
                JOptionPane.showMessageDialog(this,"Contact List Full!");
                return;
            }
            ClearFormForNewEntry();
        }

        // Save and Update entry button functionality.
        if (e.getSource() == btnSave)
        {
            // Check statis of isNewEntry. If it's set to true, run IF code block for adding a new entry. Otherwise, the
            // ELSE block will run the updating of a current entry into the array.
            if (isNewEntry == true)
            {
                // Create a new empty data container for the new contact.
                Contact newContact = new Contact();
                // Copy across the data from the UI fields in the form to the container.
                newContact.Name = txtName.getText();
                newContact.Address = txtAddress.getText();
                newContact.Phone = txtPhone.getText();
                newContact.WebSite = txtWebSite.getText();
                newContact.Recycle = txtRecycle.getText();
                // Add our new contact to the next available entry in our array. This will be the index position
                // that matches our number od entries variable.
                contactsArray[numberOfEntries] = newContact;
                // Update the number of entries and current entry variables to account for the extra index in the array
                // and the fact we are looking at the new entry on screen now.
                numberOfEntries++;
                currentEntry = numberOfEntries - 1;

                JOptionPane.showMessageDialog(this,"Entry Added!");
            }
            else
            {
                // Go to the array index for the entry we are currently viewing and copy the data from the UI in our
                // form into the related fields for each value.
                contactsArray[currentEntry].Name = txtName.getText();
                contactsArray[currentEntry].Address = txtAddress.getText();
                contactsArray[currentEntry].Phone = txtPhone.getText();
                contactsArray[currentEntry].WebSite = txtWebSite.getText();
                contactsArray[currentEntry].Recycle = txtRecycle.getText();

                JOptionPane.showMessageDialog(this,"Entry Updated!");
            }

            fileManager.WriteToFile(contactsArray);
            isNewEntry = false;
        }

        // Delete entry functionality.
        if (e.getSource() == btnDelete)
        {
            // If the array is already empty, let the user know and do nothing more.
            if (numberOfEntries == 0)
            {
                JOptionPane.showMessageDialog(this,"No Entries to Delete.");
                return;
            }

            // Creates a confirmation message box to ask the user to confirm their deletion.
            int result = JOptionPane.showConfirmDialog(this,"Delete this Entry?",
                    "Delete Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.ERROR_MESSAGE);
            // If the user pressed anything other than yes, return out of the method and cancel the deletion.
            if (result != JOptionPane.YES_NO_OPTION)
            {
                return;
            }

            // Loop through our array, starting at the current entry and stopping at the last index with data in it.
            for (int i = currentEntry; i < numberOfEntries; i++)
            {
                // If the loop is on the last entry in the array, make that index null/empty and break out fo the loop.
                if (i == numberOfEntries - 1)
                {
                    contactsArray[i] = null;
                    break;
                }
                // Otherwise, access the index for that loop and copy the data from the next index over it.
                contactsArray[i] = contactsArray[i + 1];
            }

            // Reduce the number of entries by 1.
            numberOfEntries--;
            // If the current entry matches the number of entries, meaning we deleted the last entry with data
            if (currentEntry == numberOfEntries)
            {
                // Update it to the new last entry index.
                currentEntry = numberOfEntries -1;
            }
            // Writes the current data state to the file, once it has been changed
            fileManager.WriteToFile(contactsArray);

            // Display whatever id now the current entry to update the UI.
            DisplayCurrentEntry();
        }

        // Exit button functionality.
        if (e.getSource() == btnExit)
        {
            // Prompy user if they are sure they want to exit the application?
            int exit = JOptionPane.showConfirmDialog(this,"Are you sure you want to Exit?",
                    "Exit Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.ERROR_MESSAGE);
            // If the user pressed anything other than yes, return out of the method and cancel the exit.
            if (exit != JOptionPane.YES_NO_OPTION)
            {
                return;
            }
            // Otherwise, exit the app.
            System.exit(0);
        }

        // Navigation buttons functionality
        if (e.getSource() == btnFirst)
        {
            // Change the current entry value to the first index, then display it.
            currentEntry = 0;
            DisplayCurrentEntry();
        }
        if (e.getSource() == btnPrevious)
        {
            // If the data is not already on the first entry
            if (currentEntry != 0)
            {
                // Decrease the current entry by one then display the new current entry.
                currentEntry--;
                DisplayCurrentEntry();
            }
        }
        if (e.getSource() == btnNext)
        {
            // If the data is not already on the first entry.
            if (currentEntry != numberOfEntries -1)
            {
                // Increase the current entry by one then display the new current entry.
                currentEntry++;
                DisplayCurrentEntry();
            }
        }
        if (e.getSource() == btnLast)
        {
            // Set the current entry to the last index with content in it, then display it.
            // This will be the index that is one lass than our number of entries value because our indexes start at 0.
            currentEntry = numberOfEntries - 1;
            DisplayCurrentEntry();
        }

        // Find button functionality.
        if (e.getSource() == btnFind)
        {
            // Retrieve the search keyword fromm the search field and store it in lower case.
            String keyword = txtFind.getText().toLowerCase();
            // Create a boolean to track if a match has been found yet.
            boolean notFound = true;
            // Loop through the array until you run out of entries with contents in them
            for (int i = 0; i < numberOfEntries; i++)
            {
                //Check if the current index's name contains the keyword we are looking for.
                if (contactsArray[i].Name.toLowerCase().contains(keyword))
                {
                    // If so, set the current entry variable to the index we are currently checking, then display
                    // it in the text fields on screen.
                    currentEntry = i;
                    DisplayCurrentEntry();
                    //Set the notFound variable as false to indicate a match was found then break/stop the loop.
                    notFound = false;
                    break;
                }
            }
            if (notFound == true)
            {
                JOptionPane.showMessageDialog(this, "No match found!");
            }
        }

        // Sort list and Binary search.
        if (e.getSource() == btnSort || e.getSource() == btnBinary)
        {
            // Print a heading into the lower text area
            txtOutput.setText("CONTACTS SORTED BY NAME\n\n");
            // Create a new array of contacts that is just big enough to hold all our entries
            Contact[] sortedArray = new Contact[numberOfEntries];
            // Copy the entries with data from the main array to our new array
            System.arraycopy(contactsArray,0,sortedArray,0,numberOfEntries);
            // Sort the array. This wil use our compareTo method in the Contact class to do this.
            Arrays.sort(sortedArray);
            // Loop through the newly sorted list and print each entry to the screen
            for (int i = 0; i < numberOfEntries; i++)
            {
                txtOutput.append(sortedArray[i].toString() + "\n");
            }

            if (e.getSource() == btnBinary)
            {
                // Get the search term form the filter field and store it in upper case.
                String searchName = txtFilter.getText().toUpperCase();
                // Run the binary search method from the Arrays library against the search term and store the result.
                int index = Arrays.binarySearch(sortedArray,0,numberOfEntries,searchName);
                // If index is found.
                if (index >= 0)
                {
                    // Print message to tell the user where it was.
                    txtOutput.append("\nSearch Name: " + searchName + " was found at index " + index);
                }
                else
                {
                    // Otherwise, print a message to let them know it was not found.
                    txtOutput.append("\nSearch Name: " + searchName + " was not found");
                }
            }
        }

        // Filter button functionality.
        if (e.getSource() == btnFilter)
        {
            // Retrieve the filter term from the text field and store it as lower case
            String filter = txtFilter.getText().toLowerCase();
            // Print a heading into the lower text area
            txtOutput.setText("ITEMS MATCHING FILTER\n\n");
            // Loop through all the contact entries that have data
            for (int i = 0; i < numberOfEntries; i++)
            {
                // If the current array entry's address contains the filter value
                if (contactsArray[i].Recycle.toLowerCase().contains(filter))
                {
                    // Add the current entry's details to the output, under the current content
                    txtOutput.append(contactsArray[i].toString() + "\n");
                }
            }
        }
    }

    // Clear entries from the text fields.
    private void ClearFormForNewEntry()
    {
        // Clear inputs fields in the UI.
        txtName.setText("");
        txtAddress.setText("");
        txtPhone.setText("");
        txtWebSite.setText("");
        txtRecycle.setText("");
        // Toggle the isNewEntry to true to indicate a new entry is being created.
        isNewEntry = true;
    }
}
