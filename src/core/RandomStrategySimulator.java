package core;

import java.util.ArrayList;


public class RandomStrategySimulator extends PrisonPuzzelSimulator {

    private int getValidRandomIndex(ArrayList<Integer> searchedIndexes){
        
        int indexToReturn;
        
        do
        {
            
            indexToReturn = random.nextInt(0, 100);
            
        } while (searchedIndexes.contains(indexToReturn));
        
        return indexToReturn;
    }
    
    @Override
    protected boolean searchPrisonerNumber(int prisonerNumber) {

        ArrayList<Integer> searchedIndexes = new ArrayList();
        
        int indexToCheck;
        for (int i = 0; i < 50; i++)
        {
            indexToCheck = getValidRandomIndex(searchedIndexes);
            
            if (_boxesRoom[indexToCheck].equals(prisonerNumber))
                return true;
                
            searchedIndexes.add(indexToCheck);
        }

        return false;
    }
    
}
