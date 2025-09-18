package com.springboot.varunp.expense_tracker.View;

import com.springboot.varunp.expense_tracker.Models.Client;
import com.springboot.varunp.expense_tracker.Models.Expense;
import com.springboot.varunp.expense_tracker.Service.ClientServiceImpl;  // <-- Import the Class
import com.springboot.varunp.expense_tracker.Service.ExpenseServiceImpl; // <-- Import the Class
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.BigDecimalField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;

import java.math.BigDecimal;

// This route catches the URL variable ":clientId"
@Route("expenses/:clientId")
public class ExpenseListView extends VerticalLayout implements BeforeEnterObserver {

    // --- Injected Services & Fields (using the Impl classes) ---
    private final ExpenseServiceImpl expenseService;
    private final ClientServiceImpl clientService;
    private Long clientId; // We save the client ID here

    // --- UI Components ---
    private Anchor backLink = new Anchor("/", "<- Back to All Clients");
    private H2 pageTitle = new H2();
    private Grid<Expense> grid = new Grid<>(); // Blank grid (we define columns manually)

    // --- Form Fields ---
    private TextField titleField = new TextField("Title");
    private BigDecimalField amountField = new BigDecimalField("Amount");
    private TextField currencyField = new TextField("Currency");
    private TextField descField = new TextField("Description");
    private Button saveExpenseButton = new Button("Add Expense");


    // 1. Inject BOTH service classes in the constructor
    public ExpenseListView(ExpenseServiceImpl expenseService, ClientServiceImpl clientService) {
        this.expenseService = expenseService;
        this.clientService = clientService;

        // 2. Add all components to the layout in order
        add(backLink, pageTitle, titleField, amountField, currencyField, descField, saveExpenseButton, grid);

        // 3. Manually configure grid columns...
        grid.addColumn(Expense::getId).setHeader("Id").setSortable(true);
        grid.addColumn(Expense::getTitle).setHeader("Title").setSortable(true);
        grid.addColumn(Expense::getDescription).setHeader("Description");
        grid.addColumn(Expense::getCurrency).setHeader("Currency");
        grid.addColumn(Expense::getAmount).setHeader("Amount").setSortable(true);
        grid.addColumn(Expense::getTimestampOfExpense).setHeader("Timestamp").setSortable(true);

        // 4. Add the component column for Edit/Delete
        grid.addComponentColumn(expense -> {
            Button editButton = new Button("Edit");
            Button deleteButton = new Button("Delete");

            deleteButton.addClickListener(e -> {
                expenseService.deleteExpense(expense.getId());
                refreshGrid();
            });

            editButton.addClickListener(e -> {
                openExpenseEditDialog(expense);
            });

            return new HorizontalLayout(editButton, deleteButton);
        }).setHeader("Actions");


        // 5. THIS IS THE MISSING LINE! Add the listener for the main "Add Expense" button
        saveExpenseButton.addClickListener(e -> saveNewExpense());
    }

    // This is a new helper method, just like saveNewExpense()
    private void openExpenseEditDialog(Expense expense) {
        Dialog dialog = new Dialog();

        // --- THIS IS THE FIXED PART ---
        // We need fields for ALL the expense properties, pre-filled with data
        TextField editTitle = new TextField("Title", expense.getTitle());
        // 1. Create the field with just the label
        BigDecimalField editAmount = new BigDecimalField("Amount");
        // 2. Set its initial value from the expense object
        editAmount.setValue(expense.getAmount());
        TextField editCurrency = new TextField("Currency", expense.getCurrency());
        TextField editDesc = new TextField("Description", expense.getDescription());
        // --- END OF FIXED PART ---

        Button saveEditButton = new Button("Save");
        Button cancelButton = new Button("Cancel", e -> dialog.close());

        saveEditButton.addClickListener(e -> {
            // 1. Set the new values on the ORIGINAL expense object
            expense.setTitle(editTitle.getValue());
            expense.setAmount(editAmount.getValue());
            expense.setCurrency(editCurrency.getValue());
            expense.setDescription(editDesc.getValue());

            // 2. Call our NEW backend update method
            expenseService.updateExpense(expense);

            // 3. Refresh the main grid and close the dialog
            refreshGrid();
            dialog.close();
        });

        // Add all our new fields to the dialog
        dialog.add(new VerticalLayout(editTitle, editAmount, editCurrency, editDesc,
                new HorizontalLayout(saveEditButton, cancelButton)));
        dialog.open();
    }


    // 5. This method runs BEFORE the page loads

    public void beforeEnter(BeforeEnterEvent event) {
        // Get the "clientId" from the URL and save it
        this.clientId = event.getRouteParameters().getLong("clientId").orElseThrow();

        // Use the clientId to get the Client object and set the page title
        // THIS WILL NOW WORK, because clientService is correctly injected
        Client client = clientService.getClientById(this.clientId);
        pageTitle.setText(client.getName() + "'s Expenses");

        // Load the grid with data
        refreshGrid();
    }

    // --- Helper Methods ---

    private void saveNewExpense() {
        String title = titleField.getValue();
        BigDecimal amount = amountField.getValue();
        String currency = currencyField.getValue();
        String desc = descField.getValue();

        // Validate required fields
        if (title != null && !title.isBlank() && amount != null && currency != null && !currency.isBlank()) {

            // Call the service, passing in the ID we saved from the URL
            expenseService.createExpense(amount, currency, title, desc, this.clientId);

            refreshGrid();
            clearForm();
        }
    }

    private void refreshGrid() {
        // Get expenses ONLY for the client ID we saved
        grid.setItems(expenseService.getExpensesForClient(this.clientId));
    }

    private void clearForm() {
        titleField.clear();
        amountField.clear();
        currencyField.clear();
        descField.clear();
    }
}