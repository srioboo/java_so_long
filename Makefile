# Construcción y lanzamiento de java_so_long usando solo el JDK (javac + jar).
JAVA_RELEASE ?= 25
SRC_DIR      := src/main/java
RES_DIR      := src/main/resources
BUILD_DIR    := target
CLASSES_DIR  := $(BUILD_DIR)/classes
JAR          := $(BUILD_DIR)/j_so_long.jar
MAIN_CLASS   := org.sirantar.Main
MAP          ?= maps/map.ber
SOURCES      := $(shell find $(SRC_DIR) -name '*.java')
RESOURCES    := $(shell find $(RES_DIR) -type f)

TEST_DIR     := src/test/java
TEST_CLASSES := $(BUILD_DIR)/test-classes
TEST_SOURCES := $(shell find $(TEST_DIR) -name '*.java')
JUNIT_VERSION := 6.1.3
JUNIT_JAR    := lib/junit-platform-console-standalone-$(JUNIT_VERSION).jar
JUNIT_URL    := https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/$(JUNIT_VERSION)/junit-platform-console-standalone-$(JUNIT_VERSION).jar
JUNIT_SHA256 := e62b96ac475dbcde8599ea905d088f65d90778f86e259b856a49fa5c4ea256ec
# sha256sum (GNU en Linux, BSD en macOS reciente) o shasum (macOS). Solo se usa su salida
# "hash  fichero", porque las opciones de -c cambian entre versiones.
SHA256       := $(shell command -v sha256sum >/dev/null 2>&1 && echo sha256sum || echo shasum -a 256)

.PHONY: all build run test clean re maps help

all: build

build: $(JAR)

$(JAR): $(SOURCES) $(RESOURCES)
	@mkdir -p $(CLASSES_DIR)
	cp -r $(RES_DIR)/. $(CLASSES_DIR)/
	javac --release $(JAVA_RELEASE) -encoding UTF-8 -d $(CLASSES_DIR) $(SOURCES)
	jar --create --file $(JAR) --main-class $(MAIN_CLASS) -C $(CLASSES_DIR) .
	@echo "Jar generado: $(JAR)"

run: $(JAR)
	java -jar $(JAR) $(MAP)

# Descarga JUnit una sola vez en lib/ y comprueba su SHA-256.
$(JUNIT_JAR):
	@mkdir -p lib
	curl -fsSL -o $@.tmp $(JUNIT_URL)
	@hash=$$($(SHA256) $@.tmp | awk '{print $$1}'); \
	if [ "$$hash" != "$(JUNIT_SHA256)" ]; then \
		echo "Error: SHA-256 de JUnit incorrecto ($$hash)"; rm -f $@.tmp; exit 1; \
	fi
	mv $@.tmp $@

test: $(JAR) $(JUNIT_JAR)
	@rm -rf $(TEST_CLASSES)
	@mkdir -p $(TEST_CLASSES)
	javac --release $(JAVA_RELEASE) -encoding UTF-8 -cp $(CLASSES_DIR):$(JUNIT_JAR) -d $(TEST_CLASSES) $(TEST_SOURCES)
	java -Djava.awt.headless=true -jar $(JUNIT_JAR) execute --disable-banner \
		--class-path $(TEST_CLASSES):$(CLASSES_DIR) --scan-class-path

maps:
	@ls maps/*.ber

clean:
	rm -rf $(BUILD_DIR)

re: clean build

help:
	@echo "make build              Compila y genera $(JAR)"
	@echo "make run [MAP=...]      Lanza el juego (por defecto MAP=$(MAP))"
	@echo "make test               Compila y pasa los tests JUnit (descarga JUnit la primera vez)"
	@echo "make maps               Lista los mapas disponibles"
	@echo "make clean | make re    Borra target/ | recompila desde cero"
