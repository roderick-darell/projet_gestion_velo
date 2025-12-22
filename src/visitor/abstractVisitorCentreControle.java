package VISITOR;

import MODEL.DistributionImpossibleException;
import MODEL.EmplacementInexistantException;
import MODEL.PlanInvalideException;
import MODEL.StationIntrouvableException;
import MODEL.Velo;
import MODEL.centreControle;
import MODEL.empltyEmplacementExeption;
import STATE.DoublonEtatException;

public class abstractVisitorCentreControle implements visitorcentrecontrole {
     public  void visit(centreControle c) throws PlanInvalideException, StationIntrouvableException,
                   DistributionImpossibleException, empltyEmplacementExeption, EmplacementInexistantException ,DoublonEtatException {
        c.accept(this);
    }

}
