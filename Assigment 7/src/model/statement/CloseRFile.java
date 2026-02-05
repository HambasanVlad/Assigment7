package model.statement;

import exceptions.MyException;
import exceptions.StatementException;
import model.adt.MyIDictionary;
import model.expression.Exp;
import model.programstate.PrgState;
import model.type.StringType;
import model.type.Type;
import model.value.StringValue;
import model.value.Value;

import java.io.BufferedReader;
import java.io.IOException;

public class CloseRFile implements IStmt {
    private final Exp exp;

    public CloseRFile(Exp exp) {
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        Value value = exp.eval(state.getSymTable(), state.getHeap());
        if (value.getType().equals(new StringType())) {
            StringValue fileName = (StringValue) value;
            if (state.getFileTable().isDefined(fileName)) {
                BufferedReader br = state.getFileTable().lookup(fileName);
                try {
                    br.close();
                    state.getFileTable().remove(fileName);
                } catch (IOException e) {
                    throw new StatementException("Could not close file: " + e.getMessage());
                }
            } else {
                throw new StatementException("File not open: " + fileName.getVal());
            }
        } else {
            throw new StatementException("CloseRFile expression must be a string");
        }
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typexp = exp.typecheck(typeEnv);
        if (typexp.equals(new StringType()))
            return typeEnv;
        else
            throw new MyException("CloseRFile: expression must be a string");
    }

    @Override
    public String toString() {
        return "closeRFile(" + exp.toString() + ")";
    }
}