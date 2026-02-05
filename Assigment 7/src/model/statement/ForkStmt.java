package model.statement;

import exceptions.MyException;
import model.adt.MyIDictionary;
import model.adt.MyStack;
import model.programstate.PrgState;
import model.type.Type;
import model.value.Value;

public class ForkStmt implements IStmt {
    private final IStmt stmt;

    public ForkStmt(IStmt stmt) {
        this.stmt = stmt;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, Value> newSymTable = state.getSymTable().deepCopy();
        return new PrgState(new MyStack<>(), newSymTable, state.getOut(), state.getFileTable(), state.getHeap(), stmt);
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        stmt.typecheck(typeEnv.deepCopy());
        return typeEnv;
    }

    @Override
    public String toString() {
        return "fork(" + stmt.toString() + ")";
    }
}