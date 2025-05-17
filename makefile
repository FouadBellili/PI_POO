SRC = ./src
SRCTEST = ./srctest
CLASSDIR = ./classes
CLASSTESTDIR = ./classestest
CLASSTESTPROFDIR = ./classestestprof
DOCDIR = ./doc
JUNIT = /usr/share/java/junit4.jar
HAMCREST = /usr/share/java/hamcrest-all.jar
CLASSPATH = $(CLASSDIR):$(JUNIT):$(HAMCREST)
CLASSTESTPATH = $(CLASSTESTDIR):$(CLASSPATH)
CLASSTESTPROFPATH = $(CLASSTESTPROFDIR):$(CLASSPATH)

all: compil compiltest

compil:
	mkdir -p $(CLASSDIR)
	javac -classpath $(CLASSPATH) -sourcepath $(SRC) -d $(CLASSDIR) $(shell find $(SRC) -name "*.java")

compiltest:
	mkdir -p $(CLASSTESTDIR)
	javac -classpath $(CLASSTESTPATH) -sourcepath $(SRCTEST) -d $(CLASSTESTDIR) $(shell find $(SRCTEST) -name "*.java")

doc:
	rm -rf ./doc
	mkdir -p $(DOCDIR)
	javadoc -sourcepath $(SRC) -d $(DOCDIR) -subpackages fr.insarouen.iti.prog.aventure

run:
	java -classpath $(CLASSTESTPATH):/usr/share/java/postgresql-jdbc4.jar fr.insarouen.iti.prog.aventure.Main

runtest:
	java -classpath $(CLASSTESTPATH):/usr/share/java/postgresql-jdbc4.jar org.junit.runner.JUnitCore fr.insarouen.iti.prog.aventure.AllTests

runtestprof:
	java -classpath $(CLASSTESTPROFPATH) org.junit.runner.JUnitCore fr.insarouen.iti.prog.aventure.AllTests

runtestSQL:
	java -classpath $(CLASSTESTPATH):/usr/share/java/postgresql-jdbc4.jar org.junit.runner.JUnitCore fr.insarouen.iti.prog.aventure.data.TestSQL

clean:
	rm -rf $(CLASSDIR) $(CLASSTESTDIR)

cleanall: clean
	rm -rf $(CLASSTESTPROFDIR)

javacc :
	javacc -OUTPUT_DIRECTORY=src/fr/insarouen/iti/prog/aventure/data/compil/analyseurs/ src/fr/insarouen/iti/prog/aventure/data/compil/analyseurs/FichierStructure.jj

.PHONY: all compil compiltest run runtest runtestprof clean cleanall doc
