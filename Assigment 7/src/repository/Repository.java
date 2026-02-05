package repository;

import exceptions.MyException;
import model.programstate.PrgState;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Repository implements IRepository {
    private List<PrgState> prgStates;
    private final String logFilePath;

    public Repository(PrgState initialPrgState, String logFilePath) {
        this.prgStates = new ArrayList<>();
        this.logFilePath = logFilePath;
        this.addPrg(initialPrgState);
        try (PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, false)))) {
        } catch (IOException ignored) {}
    }

    @Override
    public void addPrg(PrgState prg) {
        prgStates.add(prg);
    }

    @Override
    public List<PrgState> getPrgList() {
        return prgStates;
    }

    @Override
    public void setPrgList(List<PrgState> prgList) {
        this.prgStates = prgList;
    }

    @Override
    public void logPrgStateExec(PrgState state) throws MyException {
        try (PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {
            logFile.println("Id: " + state.getId());
            logFile.println("ExeStack:");
            logFile.println(state.getExeStack().toString());
            logFile.println("SymTable:");
            logFile.println(state.getSymTable().toString());
            logFile.println("Out:");
            logFile.println(state.getOut().toString());
            logFile.println("FileTable:");
            logFile.println(state.getFileTable().toString());
            logFile.println("Heap:");
            logFile.println(state.getHeap().toString());
            logFile.println("-----------------------------------");
        } catch (IOException e) {
            throw new MyException("Error writing to log file: " + e.getMessage());
        }
    }
}