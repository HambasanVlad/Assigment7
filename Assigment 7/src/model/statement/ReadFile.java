package model.statement;

import exceptions.MyException;
import exceptions.StatementException;
import model.adt.MyIDictionary;
import model.expression.Exp;
import model.programstate.PrgState;
import model.type.IntType;
import model.type.StringType;
import model.type.Type;
import model.value.IntValue;
import model.value.StringValue;
import model.value.Value;

import java.io.BufferedReader;
import java.io.IOException;

public class ReadFile implements IStmt {
    private final Exp exp;
    private final String varName;

    public ReadFile(Exp exp, String varName) {
        this.exp = exp;
        this.varName = varName;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        if (state.getSymTable().isDefined(varName)) {
            if (state.getSymTable().lookup(varName).getType().equals(new IntType())) {
                Value value = exp.eval(state.getSymTable(), state.getHeap());
                if (value.getType().equals(new StringType())) {
                    StringValue fileName = (StringValue) value;
                    if (state.getFileTable().isDefined(fileName)) {
                        BufferedReader br = state.getFileTable().lookup(fileName);
                        try {
                            String line = br.readLine();
                            int intValue;
                            if (line == null) {
                                intValue = 0;
                            } else {
                                intValue = Integer.parseInt(line);
                            }
                            state.getSymTable().update(varName, new IntValue(intValue));
                        } catch (IOException e) {
                            throw new StatementException("Could not read from file: " + e.getMessage());
                        }
                    } else {
                        throw new StatementException("File not open: " + fileName.getVal());
                    }
                } else {
                    throw new StatementException("ReadFile expression must be a string");
                }
            } else {
                throw new StatementException("ReadFile variable must be of type int");
            }
        } else {
            throw new StatementException("ReadFile variable '" + varName + "' not defined");
        }
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typevar = typeEnv.lookup(varName);
        Type typexp = exp.typecheck(typeEnv);
        if (typevar.equals(new IntType())) {
            if (typexp.equals(new StringType())) {
                return typeEnv;
            } else {
                throw new MyException("ReadFile: expression must be a string");
            }
        } else {
            throw new MyException("ReadFile: variable must be an int");
        }
    }

    @Override
    public String toString() {
        return "readFile(" + exp.toString() + ", " + varName + ")";
    }
}