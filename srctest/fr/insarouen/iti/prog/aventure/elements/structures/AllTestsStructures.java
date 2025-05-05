package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.elements.structure.TestPiece;
import fr.insarouen.iti.prog.aventure.elements.structure.TestPorte;
import fr.insarouen.iti.prog.aventure.elements.structure.TestPorteAvecSerrure;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({
    TestPiece.class,
    TestPorte.class,
    TestPorteAvecSerrure.class
})

public class AllTestsStructures {}