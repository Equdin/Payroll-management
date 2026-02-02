package com.example.payroll.ui;


import com.example.payroll.model.*;
import com.example.payroll.service.PayrollService;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;


public class PayrollController {


	@FXML private ComboBox<String> typeCombo;
	@FXML private TextField idField, nameField, param1Field, param2Field, param3Field, param4Field;
	@FXML private TableView<Employee> table;
	@FXML private TableColumn<Employee, Number> idCol;
	@FXML private TableColumn<Employee, String> nameCol, typeCol;
	@FXML private TableColumn<Employee, Number> salaryCol;


	private PayrollService service = new PayrollService();
	private ObservableList<Employee> employees = FXCollections.observableArrayList();


//	@FXML
//	public void initialize() {
//		typeCombo.getItems().addAll("Full Time", "Part Time", "Contract", "Intern");
//		table.setItems(employees);
//	}
	@FXML
	public void initialize() {

	    typeCombo.getItems().addAll("Full Time", "Part Time", "Contract", "Intern");

	    idCol.setCellValueFactory(data ->
	            new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()));

	    nameCol.setCellValueFactory(data ->
	            new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

	    typeCol.setCellValueFactory(data ->
	            new javafx.beans.property.SimpleStringProperty(data.getValue().getType()));

	    salaryCol.setCellValueFactory(data ->
	            new javafx.beans.property.SimpleDoubleProperty(data.getValue().calculateSalary()));

	    table.setItems(employees);
	}

	@FXML
	public void addEmployee() {
		int id = Integer.parseInt(idField.getText());
		String name = nameField.getText();
		String type = typeCombo.getValue();


		Employee emp = switch (type) {
		case "Full Time" -> new FullTimeEmployee(id, name,
				Double.parseDouble(param1Field.getText()),
				Double.parseDouble(param2Field.getText()),
				Double.parseDouble(param3Field.getText()),
				Double.parseDouble(param4Field.getText()));
		case "Part Time" -> new PartTimeEmployee(id, name,
				Double.parseDouble(param1Field.getText()),
				Integer.parseInt(param2Field.getText()));
		case "Contract" -> new ContractEmployee(id, name,
				Double.parseDouble(param1Field.getText()));
		default -> new Intern(id, name,
				Double.parseDouble(param1Field.getText()));
		};


		employees.add(emp);
		System.out.println("Employee added: " + emp.getName());
	}
}
