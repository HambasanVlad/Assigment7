package gui;

import controller.Controller;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import model.programstate.PrgState;
import model.value.Value;
import model.value.StringValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainWindowController {

    @FXML private TextField numberOfPrgStatesTextField;
    @FXML private TableView<HeapEntry> heapTableView;
    @FXML private TableColumn<HeapEntry, Integer> heapAddressColumn;
    @FXML private TableColumn<HeapEntry, String> heapValueColumn;
    @FXML private ListView<String> outputListView;
    @FXML private ListView<String> fileTableListView;
    @FXML private ListView<Integer> prgStateIdentifiersListView;
    @FXML private TableView<SymTableEntry> symbolTableView;
    @FXML private TableColumn<SymTableEntry, String> variableNameColumn;
    @FXML private TableColumn<SymTableEntry, String> variableValueColumn;
    @FXML private ListView<String> exeStackListView;
    @FXML private Button runOneStepButton;

    private Controller controller;

    public void setController(Controller controller) {
        this.controller = controller;
        populateAll();
    }

    @FXML
    public void initialize() {
        heapAddressColumn.setCellValueFactory(p -> new SimpleIntegerProperty(p.getValue().getAddress()).asObject());
        heapValueColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getValue()));

        variableNameColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getVariableName()));
        variableValueColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getValue()));

        // Allow single selection in lists
        prgStateIdentifiersListView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    }

    @FXML
    private void handleRunOneStep(ActionEvent actionEvent) {
        if (controller == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "No program selected", ButtonType.OK);
            alert.showAndWait();
            return;
        }

        try {
            List<PrgState> prgList = controller.getRepo().getPrgList();

            if (prgList.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Nothing left to execute", ButtonType.OK);
                alert.showAndWait();
                return;
            }

            // 1. Garbage Collection (conservative approach)
            // You should have a safeGarbageCollector method in Controller.
            // If not, we skip this or you need to make garbageCollector public in Controller.
            // controller.garbageCollector(prgList);

            // 2. Execution Step
            controller.oneStepForAllPrg(prgList);

            // 3. Remove completed threads
            // Refetch the list in case it changed
            prgList = controller.getRepo().getPrgList();
            controller.removeCompletedPrg(prgList);

            // 4. Update GUI
            populateAll();

        } catch (Exception e) {
            e.printStackTrace(); // Print stack trace to console for debugging
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK);
            alert.showAndWait();
        }
    }

    @FXML
    private void changePrgState(MouseEvent event) {
        populateSymTableAndExeStack();
    }

    private void populateAll() {
        populatePrgStateIdentifiers();
        populateHeap();
        populateOutput();
        populateFileTable();
        populateSymTableAndExeStack();
        populateNumberOfPrgStates();
    }

    private void populateNumberOfPrgStates() {
        if (controller != null && controller.getRepo() != null)
            numberOfPrgStatesTextField.setText(String.valueOf(controller.getRepo().getPrgList().size()));
    }

    private void populatePrgStateIdentifiers() {
        List<PrgState> prgStates = controller.getRepo().getPrgList();
        List<Integer> ids = prgStates.stream().map(PrgState::getId).collect(Collectors.toList());
        prgStateIdentifiersListView.setItems(FXCollections.observableArrayList(ids));

        // Auto-select first if nothing selected
        if (prgStateIdentifiersListView.getSelectionModel().isEmpty() && !ids.isEmpty()) {
            prgStateIdentifiersListView.getSelectionModel().select(0);
        }
    }

    private void populateHeap() {
        if (!controller.getRepo().getPrgList().isEmpty()) {
            // Heap is shared, so get it from first prg
            Map<Integer, Value> heapContent = controller.getRepo().getPrgList().get(0).getHeap().getContent();
            List<HeapEntry> heapEntries = new ArrayList<>();
            for (Map.Entry<Integer, Value> entry : heapContent.entrySet()) {
                heapEntries.add(new HeapEntry(entry.getKey(), entry.getValue().toString()));
            }
            heapTableView.setItems(FXCollections.observableArrayList(heapEntries));
        }
    }

    private void populateOutput() {
        if (!controller.getRepo().getPrgList().isEmpty()) {
            // Out is shared
            List<String> output = new ArrayList<>();

            // CAREFUL: This assumes getOut() returns a specific MyList implementation with getAll()
            // If getOut() returns a standard List, remove .getAll()
            // Use the new method we just created
            List<Value> outList = controller.getRepo().getPrgList().get(0).getOut().getList();

            for (Value v : outList) {
                output.add(v.toString());
            }
            outputListView.setItems(FXCollections.observableArrayList(output));
        }
    }

    private void populateFileTable() {
        if (!controller.getRepo().getPrgList().isEmpty()) {
            // FileTable is shared
            Map<StringValue, java.io.BufferedReader> fileMap = controller.getRepo().getPrgList().get(0).getFileTable().getContent();
            List<String> files = new ArrayList<>();
            for (StringValue file : fileMap.keySet()) {
                files.add(file.toString());
            }
            fileTableListView.setItems(FXCollections.observableArrayList(files));
        }
    }

    private void populateSymTableAndExeStack() {
        PrgState selectedPrg = getCurrentPrgState();
        if (selectedPrg != null) {
            // SymTable
            Map<String, Value> symTable = selectedPrg.getSymTable().getContent();
            List<SymTableEntry> symEntries = new ArrayList<>();
            for (Map.Entry<String, Value> entry : symTable.entrySet()) {
                symEntries.add(new SymTableEntry(entry.getKey(), entry.getValue().toString()));
            }
            symbolTableView.setItems(FXCollections.observableArrayList(symEntries));

            // ExeStack
            List<String> stackStr = new ArrayList<>();
            // Assuming the ToString method of the stack produces lines separated by newline
            String stackString = selectedPrg.getExeStack().toString();
            if (!stackString.isEmpty()) {
                String[] stackLines = stackString.split("\n");
                for (String s : stackLines) {
                    if (!s.trim().isEmpty()) stackStr.add(s);
                }
            }
            exeStackListView.setItems(FXCollections.observableArrayList(stackStr));
        } else {
            // clear tables if no program selected
            symbolTableView.setItems(FXCollections.observableArrayList());
            exeStackListView.setItems(FXCollections.observableArrayList());
        }
    }

    private PrgState getCurrentPrgState() {
        if (controller.getRepo().getPrgList().isEmpty()) return null;
        Integer selectedId = prgStateIdentifiersListView.getSelectionModel().getSelectedItem();
        if (selectedId == null) return null;

        return controller.getRepo().getPrgList().stream()
                .filter(p -> p.getId() == selectedId)
                .findFirst()
                .orElse(null);
    }

    // --- DTO Classes for TableViews ---

    public static class HeapEntry {
        private final int address;
        private final String value;
        public HeapEntry(int address, String value) { this.address = address; this.value = value; }
        public int getAddress() { return address; }
        public String getValue() { return value; }
    }

    public static class SymTableEntry {
        private final String variableName;
        private final String value;
        public SymTableEntry(String variableName, String value) { this.variableName = variableName; this.value = value; }
        public String getVariableName() { return variableName; }
        public String getValue() { return value; }
    }
}