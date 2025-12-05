package visitor;

import model.Velo;
import model.veloMecanique;
import model.veloElectrique;

public class puncheur implements visitor {

    public puncheur() {}

    public void fix(Velo v) {}

    @Override
    public void visit(Velo v) {}

    @Override
    public void visit(veloMecanique v) {}

    @Override
    public void visit(veloElectrique v) {}
}
