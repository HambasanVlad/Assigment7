package model.programstate;

import exceptions.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.adt.MyIList;
import model.adt.MyIStack;
import model.statement.IStmt;
import model.value.StringValue;
import model.value.Value;
import java.io.BufferedReader;

public class PrgState {
    private MyIStack<IStmt> exeStack;
    private MyIDictionary<String, Value> symTable;
    private MyIList<Value> out;
    private MyIDictionary<StringValue, BufferedReader> fileTable;
    private MyIHeap heap;
    private IStmt originalProgram;

    private int id;
    private static int nextId = 0;

    public PrgState(MyIStack<IStmt> stk, MyIDictionary<String, Value> symtbl, MyIList<Value> ot,
                    MyIDictionary<StringValue, BufferedReader> ft, MyIHeap hp, IStmt prg) {
        exeStack = stk;
        symTable = symtbl;
        out = ot;
        fileTable = ft;
        heap = hp;
        originalProgram = prg;
        id = getNewId();

        if (prg != null) {
            stk.push(prg);
        }
    }

    private static synchronized int getNewId() {
        return ++nextId;
    }

    public int getId() { return id; }

    public MyIStack<IStmt> getExeStack() { return exeStack; }
    public MyIDictionary<String, Value> getSymTable() { return symTable; }
    public MyIList<Value> getOut() { return out; }
    public MyIDictionary<StringValue, BufferedReader> getFileTable() { return fileTable; }
    public MyIHeap getHeap() { return heap; }

    public void setExeStack(MyIStack<IStmt> exeStack) { this.exeStack = exeStack; }
    public void setSymTable(MyIDictionary<String, Value> symTable) { this.symTable = symTable; }
    public void setOut(MyIList<Value> out) { this.out = out; }
    public void setFileTable(MyIDictionary<StringValue, BufferedReader> fileTable) { this.fileTable = fileTable; }
    public void setHeap(MyIHeap heap) { this.heap = heap; }

    public Boolean isNotCompleted() {
        return !exeStack.isEmpty();
    }

    public PrgState oneStep() throws MyException {
        if (exeStack.isEmpty()) {
            throw new MyException("PrgState stack is empty");
        }
        IStmt crtStmt = exeStack.pop();
        return crtStmt.execute(this);
    }

    @Override
    public String toString() {
        return "Id: " + id + "\nPrgState{" +
                "\nexeStack=" + exeStack +
                "\n, symTable=" + symTable +
                "\n, out=" + out +
                "\n, fileTable=" + fileTable +
                "\n, heap=" + heap +
                "\n}";
    }
}