package VISITOR;

import MODEL.DistributionImpossibleException;
import MODEL.EmplacementInexistantException;
import MODEL.PlanInvalideException;
import MODEL.StationIntrouvableException;
import MODEL.centreControle;
import MODEL.empltyEmplacementExeption;
import STATE.DoublonEtatException;

public interface visitorcentrecontrole {
    void visit(centreControle centre) throws PlanInvalideException, StationIntrouvableException,
                   DistributionImpossibleException, empltyEmplacementExeption, EmplacementInexistantException, DoublonEtatException;
        
     
}

