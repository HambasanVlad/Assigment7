package model.expression;

import exceptions.EvaluationException;
import exceptions.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.type.BoolType;
import model.type.Type;
import model.value.BoolValue;
import model.value.Value;

public class LogicExp implements Exp {
    private final Exp e1;
    private final Exp e2;
    private final int op;

    public LogicExp(int op, Exp e1, Exp e2) {
        this.e1 = e1;
        this.e2 = e2;
        this.op = op;
    }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl, MyIHeap heap) throws MyException {
        Value v1 = e1.eval(tbl, heap);
        if (v1.getType().equals(new BoolType())) {
            Value v2 = e2.eval(tbl, heap);
            if (v2.getType().equals(new BoolType())) {
                boolean b1 = ((BoolValue) v1).getVal();
                boolean b2 = ((BoolValue) v2).getVal();
                if (op == 1) return new BoolValue(b1 && b2);
                if (op == 2) return new BoolValue(b1 || b2);
            } else throw new EvaluationException("Second operand not bool");
        } else throw new EvaluationException("First operand not bool");
        return null;
    }

    @Override
    public Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typ1 = e1.typecheck(typeEnv);
        Type typ2 = e2.typecheck(typeEnv);
        if (typ1.equals(new BoolType())) {
            if (typ2.equals(new BoolType())) {
                return new BoolType();
            } else {
                throw new MyException("LogicExp: second operand is not a boolean");
            }
        } else {
            throw new MyException("LogicExp: first operand is not a boolean");
        }
    }

    @Override
    public String toString() {
        return e1.toString() + " " + op + " " + e2.toString();
    }
}