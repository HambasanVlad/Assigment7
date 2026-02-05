package model.expression;

import exceptions.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.type.Type;
import model.value.Value;

public interface Exp {
    Value eval(MyIDictionary<String, Value> tbl, MyIHeap heap) throws MyException;
    // NEW: Type checking
    Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException;
}