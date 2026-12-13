package core;


public class EnhancedStrategySimulator extends PrisonPuzzelSimulator {

    @Override
    protected boolean searchPrisonerNumber(int prisonerNumber) {

        int indexToCheck = prisonerNumber;
        
        for (int i = 0; i < 50; i++)
        {
            if (_boxesRoom[indexToCheck].equals(prisonerNumber))
                return true;
            
            indexToCheck = _boxesRoom[indexToCheck];
        }

        return false;
    }
    
}
