package core;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;


public abstract class PrisonPuzzelSimulator {

    public enum EnSearchStrategies{
        
        RandomStrategy,
        EnhancedStrategy
        
    }
    
    public static final Random random = new Random();
    
    protected Integer[] _boxesRoom = new Integer[100];

    private void initializeBoxesRoom(){
        
        for (int i = 0; i < 100; i++)
        {
            _boxesRoom[i] = i;
        }

        shuffleBoxesRoom();
    }
    
    public PrisonPuzzelSimulator() {
    
        initializeBoxesRoom();
    
    }
    
    /**
     * starts the simulation
     * @return true if and only if all prisoners found their numbers in the boxes, otherwise false
     */
    public boolean runSimulation(){

        for (int prisonerNumber = 0; prisonerNumber < 100; prisonerNumber++)
        {

            if (!searchPrisonerNumber(prisonerNumber))
                return false;
            
        }

        return true;
    }

    public void shuffleBoxesRoom(){
        
        Collections.shuffle(Arrays.asList(_boxesRoom));

    }
    
    /**
     * this is the method used to perform the search strategy
     * @param prisonerNumber the number of the prisoner to search for
     * @return true if and only if the number was found, otherwise false
     */
    protected abstract boolean searchPrisonerNumber(int prisonerNumber);
    
}
