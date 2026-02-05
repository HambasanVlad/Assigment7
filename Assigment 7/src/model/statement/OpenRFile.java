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
import java.io.FileNotFoundException;
import java.io.FileReader;

public class OpenRFile implements IStmt {
    private final Exp exp;

    public OpenRFile(Exp exp) {
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        Value value = exp.eval(state.getSymTable(), state.getHeap());
        if (value.getType().equals(new StringType())) {
            StringValue fileName = (StringValue) value;
            if (!state.getFileTable().isDefined(fileName)) {
                try {
                    BufferedReader br = new BufferedReader(new FileReader(fileName.getVal()));
                    state.getFileTable().put(fileName, br);
                } catch (FileNotFoundException e) {
                    throw new StatementException("File not found: " + fileName.getVal());
                }
            } else {
                throw new StatementException("File is already open: " + fileName.getVal());
            }
        } else {
            throw new StatementException("OpenRFile expression must be a string");
        }
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typexp = exp.typecheck(typeEnv);
        if (typexp.equals(new StringType()))
            return typeEnv;
        else
            throw new MyException("OpenRFile: expression must be a string");
    }

    @Override
    public String toString() {
        return "openRFile(" + exp.toString() + ")";
    }
}