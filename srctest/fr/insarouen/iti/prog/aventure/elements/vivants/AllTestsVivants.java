package fr.insarouen.iti.prog.aventure.elements.vivants;

import fr.insarouen.iti.prog.aventure.elements.vivants.TestVivant;
import fr.insarouen.iti.prog.aventure.elements.vivants.TestMonstre;
import fr.insarouen.iti.prog.aventure.elements.vivants.TestJoueurHumain;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({
    TestVivant.class,
    TestMonstre.class,
    TestJoueurHumain.class
})

public class AllTestsVivants {}