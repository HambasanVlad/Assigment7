package repository;

import exceptions.MyException;
import model.programstate.PrgState;
import java.util.List;

public interface IRepository {
    void addPrg(PrgState prg);
    void logPrgStateExec(PrgState prgState) throws MyException;
    List<PrgState> getPrgList();
    void setPrgList(List<PrgState> prgList);
}