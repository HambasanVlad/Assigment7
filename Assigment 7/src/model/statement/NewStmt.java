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

public class NewStmt implements IStmt {
    private final String varName;
    private final Exp exp;

    public NewStmt(String varName, Exp exp) {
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
                Value evaluated = exp.eval(symTable, heap);
                RefType refType = (RefType) varValue.getType();
                if (evaluated.getType().equals(refType.getInner())) {
                    int newPosition = heap.allocate(evaluated);
                    symTable.put(varName, new RefValue(newPosition, refType.getInner()));
                } else {
                    throw new StatementException("Types do not match for NewStmt");
                }
            } else {
                throw new StatementException("Variable is not of RefType");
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
        if (typevar.equals(new RefType(typexp)))
            return typeEnv;
        else
            throw new MyException("NEW stmt: right hand side and left hand side have different types");
    }

    @Override
    public String toString() {
        return "new(" + varName + ", " + exp.toString() + ")";
    }
}