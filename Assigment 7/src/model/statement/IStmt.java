package model.statement;

import exceptions.MyException;
import model.adt.MyIDictionary;
import model.programstate.PrgState;
import model.type.Type;

public interface IStmt {
    PrgState execute(PrgState state) throws MyException;
    // NEW: Type checking
    MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException;
}