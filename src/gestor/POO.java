package gestor;

import domain.model.*;

public class POO
{
    public static void main(String[] args)
    {
        Suite suite = new Suite(1, 8);
        
        suite.encenderFogata();
        System.out.println(suite);
        suite.apagarFogata();
        System.out.println(suite);

        suite.realizarInspeccionSanitaria();

        suite.encenderAC();
    }
}
