package model.expression;

import exceptions.EvaluationException;
import exceptions.MyException;
import model.adt.MyIDictionary;
import model.adt.MyIHeap;
import model.type.RefType;
import model.type.Type;
import model.value.RefValue;
import model.value.Value;

public class ReadHeapExp implements Exp {
    private final Exp exp;

    public ReadHeapExp(Exp exp) {
        this.exp = exp;
    }

    @Override
    public Value eval(MyIDictionary<String, Value> tbl, MyIHeap heap) throws MyException {
        Value v = exp.eval(tbl, heap);
        if (v instanceof RefValue) {
            RefValue refV = (RefValue) v;
            int addr = refV.getAddr();
            if (heap.contains(addr)) {
                return heap.get(addr);
            } else {
                throw new EvaluationException("Address not in heap");
            }
        } else {
            throw new EvaluationException("Expression is not a RefValue");
        }
    }

    @Override
    public Type typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typ = exp.typecheck(typeEnv);
        if (typ instanceof RefType) {
            RefType reft = (RefType) typ;
            return reft.getInner();
        } else {
            throw new MyException("ReadHeap: argument is not a RefType");
        }
    }

    @Override
    public String toString() {
        return "rH(" + exp.toString() + ")";
    }
}