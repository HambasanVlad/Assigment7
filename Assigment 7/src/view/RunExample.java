package view;

import controller.Controller;
import exceptions.MyException;
import model.adt.MyDictionary;
import model.adt.MyIDictionary;
import model.statement.IStmt;
import model.type.Type;

public class RunExample extends Command {
    private final Controller ctr;
    private final IStmt originalProgram;

    public RunExample(String key, String description, Controller ctr, IStmt program) {
        super(key, description);
        this.ctr = ctr;
        this.originalProgram = program;
    }

    @Override
    public void execute() {
        try {
            // Type checking BEFORE execution
            MyIDictionary<String, Type> typeEnv = new MyDictionary<>();
            originalProgram.typecheck(typeEnv);

            // Run
            ctr.allStep();
        } catch (MyException e) {
            System.out.println("Type check error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Runtime error: " + e.getMessage());
        }
    }
}