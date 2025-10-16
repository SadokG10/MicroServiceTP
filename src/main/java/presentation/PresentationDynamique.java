package presentation;

import dao.IDao;
import metier.IMetier;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;

public class PresentationDynamique {

    public PresentationDynamique() throws IOException, ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        InputStream inputStream = PresentationDynamique.class.getClassLoader().getResourceAsStream("config.txt");
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String NomClasseDao = reader.readLine().trim();
        String NomClasseMetier = reader.readLine().trim();
        reader.close();

        Class<?> ClasseDao = Class.forName(NomClasseDao);
        Class<?> ClasseMetier = Class.forName(NomClasseMetier);

        IDao dao = (IDao) ClasseDao.getDeclaredConstructor().newInstance();
        IMetier metier = (IMetier) ClasseMetier.getDeclaredConstructor().newInstance();

    }
}
