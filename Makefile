


compile:
	mkdir -p classes
	javac -d classes $(shell find src -name "*.java")


compile-tests: compile
	javac -classpath junit-console.jar:classes test/nom/*.java -d test/classes


doc:
	@echo "Génération de la doc"
	javadoc -sourcepath src -subpackages games -d docs

test: compile-tests
	
	java -jar junit-console.jar -classpath test/classes:classes -scan-classpath


clean:
	rm -rf docs
	rm -rf classes
	rm -rf test/classes
	rm -f *.jar
