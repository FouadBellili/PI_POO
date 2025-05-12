package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.AllTestsElements;
import fr.insarouen.iti.prog.aventure.data.AllTestsData;
import fr.insarouen.iti.prog.aventure.TestMonde;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({
    AllTestsElements.class,
    TestMonde.class,
    AllTestsData.class
})

public class AllTests {}