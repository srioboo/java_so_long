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

.PHONY: all build run clean re maps help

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

maps:
	@ls maps/*.ber

clean:
	rm -rf $(BUILD_DIR)

re: clean build

help:
	@echo "make build              Compila y genera $(JAR)"
	@echo "make run [MAP=...]      Lanza el juego (por defecto MAP=$(MAP))"
	@echo "make maps               Lista los mapas disponibles"
	@echo "make clean | make re    Borra target/ | recompila desde cero"
