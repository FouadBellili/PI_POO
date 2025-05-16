package fr.insarouen.iti.prog.aventure.data;

import fr.insarouen.iti.prog.aventure.data.TestSQL;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({
    TestSQL.class,
    TestCompil.class
})

public class AllTestsData {}