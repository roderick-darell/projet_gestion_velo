compile:
	@mkdir -p classes
	@javac -d classes $(shell find src -name "*.java")

compile-tests: compile
	@mkdir -p test/classes
	@javac -classpath junit-console.jar:classes -d test/classes $(shell find test src -name "*.java")

doc:
	@echo "Génération de la doc"
	@javadoc -d docs $(shell find src -name "*.java")

test: compile-tests
	@java -jar junit-console.jar -classpath test/classes:classes -scan-classpath

# =========================
# RUN SIMULATION
# =========================

# run simple (par defaut)
run: compile
	@echo "Lancement simulation par defaut"
	@echo "Intervalles=20 Stations=5 Users=10 Strategie=0 (ordre)"
	@java -cp classes MODEL.Simulation 20 5 10 0

# run parametrable
# usage: make run-custom ARGS="30 8 15 1"
run-custom: compile
	@if [ -z "$(ARGS)" ]; then \
		echo "Usage: make run-custom ARGS=\"<nbIntervalles> <nbStations> <nbUsers> <strategie>\""; \
		echo "Ex:    make run-custom ARGS=\"30 8 15 1\""; \
		exit 1; \
	fi
	@echo "Lancement simulation custom: $(ARGS)"
	@java -cp classes MODEL.Simulation $(ARGS)

clean:
	rm -rf docs
	rm -rf classes
	rm -rf test/classes
	rm -f *.jar
