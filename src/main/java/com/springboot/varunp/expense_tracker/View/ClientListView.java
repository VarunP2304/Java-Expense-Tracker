package com.springboot.varunp.expense_tracker.View;

import com.springboot.varunp.expense_tracker.Models.Client;
import com.springboot.varunp.expense_tracker.Service.ClientServiceImpl; // <-- Import the INTERFACE
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("") // This makes it the homepage!
public class ClientListView extends VerticalLayout {

    // --- Fields ---
    private final ClientServiceImpl clientService; // <-- Use the INTERFACE
    private Grid<Client> grid = new Grid<>(Client.class);
    private TextField clientNameField = new TextField("Enter Client Name");
    private Button saveButton = new Button("Save");


    // --- Constructor ---
    public ClientListView(ClientServiceImpl service) { // <-- Inject the INTERFACE
        this.clientService = service; // Save the injected service

        // 1. Add all components to the layout
        add(clientNameField, saveButton, grid);

        // 2. Load the initial data into the grid
        refreshGrid();

        // 3. Set up the SAVE button listener
        saveButton.addClickListener(clickEvent -> saveNewClient());

        // 4. Set up the GRID selection listener (for navigation)
        grid.asSingleSelect().addValueChangeListener(event -> {
            Client selectedClient = event.getValue();
            if (selectedClient != null) {
                // Navigate to the expense page for this client's ID
                getUI().ifPresent(ui ->
                        ui.navigate("expenses/" + selectedClient.getId())
                );
            }
        });

        // 5. Add the Delete Button column (THIS IS THE CODE YOU MOVED)
        // This adds a new, custom column that ISN'T in the Client object
        // Inside the ClientListView constructor...

        grid.addComponentColumn(client -> {
            // Create an "Edit" button for each row
            Button editButton = new Button("Edit");

            // Create a "Delete" button (this logic is the same as before)
            Button deleteButton = new Button("Delete");
            deleteButton.addClickListener(e -> {
                clientService.deleteClient(client.getId());
                refreshGrid();
            });

            // Add the "Edit" button's logic (THIS IS THE NEW PART)
            editButton.addClickListener(e -> {
                // When "Edit" is clicked, call a helper method to open a dialog
                openClientEditDialog(client);
            });

            // Return a horizontal layout containing both buttons
            return new HorizontalLayout(editButton, deleteButton);

        }).setHeader("Actions");
    }

    private void openClientEditDialog(Client client) {
        // Create a new pop-up dialog
        Dialog dialog = new Dialog();

        // Create a text field and pre-fill it with the client's current name
        TextField editNameField = new TextField("Client Name", client.getName());

        Button saveEditButton = new Button("Save");
        Button cancelButton = new Button("Cancel", e -> dialog.close()); // Button to close the dialog

        // When the dialog's "Save" button is clicked...
        saveEditButton.addClickListener(e -> {
            // 1. Set the new name on the original client object
            client.setName(editNameField.getValue());

            // 2. Call our new backend update method
            clientService.updateClient(client);

            // 3. Refresh the main grid and close the dialog
            refreshGrid();
            dialog.close();
        });

        // Add the fields and buttons to the dialog's layout
        dialog.add(new VerticalLayout(editNameField, new HorizontalLayout(saveEditButton, cancelButton)));
        dialog.open();
    }

    // --- Helper Methods ---

    private void saveNewClient() {
        String clientName = clientNameField.getValue();
        // Validate that the field isn't empty
        if (clientName != null && !clientName.isBlank()) {
            // 1. Save to database via the service
            clientService.createClient(clientName);
            // 2. Refresh the grid with the new data
            refreshGrid();
            // 3. Clear the text field
            clientNameField.clear();
        }
    }

    private void refreshGrid() {
        // Get all clients from the service and set them as the grid's items
        grid.setItems(clientService.getAllClients());
    }
}