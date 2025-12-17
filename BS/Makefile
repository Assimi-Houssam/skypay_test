# make all to build and run the java program

SRCS := $(shell find . -name '*.java')
JAVAC := javac
JAVA := java
JFLAGS := -g
MAIN := Main

.PHONY: all build run clean

all: run

build:
	@$(JAVAC) $(JFLAGS) $(SRCS)

run: build
	@$(JAVA) $(MAIN)

clean:
	@rm -f *.class