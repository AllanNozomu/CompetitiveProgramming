CC := g++
CFLAGS := -std=c++17 -O2 -Wall -Wextra
DEBUGFLAGS := -std=c++17 -g -Wall -Wextra -fsanitize=address,undefined

# Build every .cpp in this directory into a matching .out binary
SRCS := $(wildcard *.cpp)
OBJS := $(patsubst %.cpp,%.out,$(SRCS))

all: $(OBJS)

%.out: %.cpp
	$(CC) $(CFLAGS) $< -o $@

# `make debug` rebuilds everything with sanitizers and debug info
debug: CFLAGS := $(DEBUGFLAGS)
debug: clean $(OBJS)

clean:
	rm -f *.out

.PHONY: all debug clean
