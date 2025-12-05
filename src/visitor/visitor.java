package visitor;

import model.Velo;
import model.veloMecanique;
import model.veloElectrique;

public interface visitor {
    void visit(Velo v);
    void visit(veloMecanique v);
    void visit(veloElectrique v);
}
