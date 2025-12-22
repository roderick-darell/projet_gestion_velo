package VISITOR;

import MODEL.Velo;
import MODEL.veloElectrique;
import MODEL.veloMecanique;

public class voleur implements abstractVisitor {

    public voleur() {}

    public void fix(Velo v) {
        v.accept(this);
    }

    @Override
    public void visit(Velo v) {
        
    }

    
}
