package VISITOR;

import MODEL.Velo;
import MODEL.veloElectrique;
import MODEL.veloMecanique;

public interface visitor {
    void visit(Velo v);
    void visit(veloMecanique v);
    void visit(veloElectrique v);
}
