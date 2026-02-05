package model.expression;

import exceptions.EvaluationException;
import exceptions.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.type.BoolType;
import model.type.IntType;
import model.type.Type;
import model.value.BoolValue;
import model.value.IntValue;
import model.value.Value;

public class RelationalExp implements Exp {
    private final Exp e1;
    private final Exp e2;
    private final String op;

    public RelationalExp(String op, Exp e1, Exp e2) {
        this.e1 = e1;
        this.e2 = e2;
        this.op = op;
    }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl, MyIHeap heap) throws MyException {
        Value v1 = e1.eval(tbl, heap);
        if (v1.getType().equals(new IntType())) {
            Value v2 = e2.eval(tbl, heap);
            if (v2.getType().equals(new IntType())) {
                int n1 = ((IntValue) v1).getVal();
                int n2 = ((IntValue) v2).getVal();
                if (op.equals("<")) return new BoolValue(n1 < n2);
                if (op.equals("<=")) return new BoolValue(n1 <= n2);
                if (op.equals("==")) return new BoolValue(n1 == n2);
                if (op.equals("!=")) return new BoolValue(n1 != n2);
                if (op.equals(">")) return new BoolValue(n1 > n2);
                if (op.equals(">=")) return new BoolValue(n1 >= n2);
            } else throw new EvaluationException("Second operand not int");
        } else throw new EvaluationException("First operand not int");
        return null;
    }

    @Override
    public Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typ1 = e1.typecheck(typeEnv);
        Type typ2 = e2.typecheck(typeEnv);
        if (typ1.equals(new IntType())) {
            if (typ2.equals(new IntType())) {
                return new BoolType();
            } else {
                throw new MyException("RelationalExp: second operand is not an integer");
            }
        } else {
            throw new MyException("RelationalExp: first operand is not an integer");
        }
    }

    @Override
    public String toString() {
        return e1.toString() + " " + op + " " + e2.toString();
    }
}