package model.statement;

import exceptions.MyException;
import exceptions.StatementException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.expression.Exp;
import model.programstate.PrgState;
import model.type.RefType;
import model.type.Type;
import model.value.RefValue;
import model.value.Value;

public class WriteHeapStmt implements IStmt {
    private final String varName;
    private final Exp exp;

    public WriteHeapStmt(String varName, Exp exp) {
        this.varName = varName;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, Value> symTable = state.getSymTable();
        MyIHeap heap = state.getHeap();

        if (symTable.isDefined(varName)) {
            Value varValue = symTable.lookup(varName);
            if (varValue.getType() instanceof RefType) {
                RefValue refValue = (RefValue) varValue;
                if (heap.contains(refValue.getAddr())) {
                    Value evaluated = exp.eval(symTable, heap);
                    if (evaluated.getType().equals(refValue.getLocationType())) {
                        heap.put(refValue.getAddr(), evaluated);
                    } else {
                        throw new StatementException("Type mismatch in WriteHeap");
                    }
                } else {
                    throw new StatementException("Address not in heap");
                }
            } else {
                throw new StatementException("Variable not RefType");
            }
        } else {
            throw new StatementException("Variable not defined");
        }
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typevar = typeEnv.lookup(varName);
        Type typexp = exp.typecheck(typeEnv);
        if (typevar.equals(new RefType(typexp))) {
            return typeEnv;
        } else {
            throw new MyException("WriteHeap: right hand side and left hand side have different types");
        }
    }

    @Override
    public String toString() {
        return "wH(" + varName + ", " + exp.toString() + ")";
    }
}