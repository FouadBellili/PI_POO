package fr.insarouen.iti.prog.aventure.elements;

import fr.insarouen.iti.prog.aventure.elements.TestEntite;
import fr.insarouen.iti.prog.aventure.elements.vivants.AllTestsVivants;
import fr.insarouen.iti.prog.aventure.elements.structure.AllTestsStructures;
import fr.insarouen.iti.prog.aventure.elements.objets.AllTestsObjets;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({
    TestEntite.class,
    AllTestsVivants.class,
    AllTestsStructures.class,
    AllTestsObjets.class
})

public class AllTestsElements {}