package VISITOR;

import MODEL.EmplacementInexistantException;
import MODEL.EmplacementNonVolableException;
import MODEL.Velo;
import MODEL.empltyEmplacementExeption;
import MODEL.station;
import STATE.DoublonEtatException;

public class AbstractVisitorStation  implements visitorstation{
    public  void visit(int index,station s)  throws EmplacementInexistantException, EmplacementNonVolableException,
               empltyEmplacementExeption, DoublonEtatException{
        s.accept(index,this);
    }

}
