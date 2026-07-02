.PHONY: *

build:
	./mvnw clean verify

compile:
	./mvnw clean test-compile

run:
	./mvnw spring-boot:run

mutate-all:
	./mvnw clean test-compile -Ppitest

mutate-diff:
	./mvnw -Dfeatures="+GIT(from[main])" clean test-compile -Ppitest

mutate-local:
	./mvnw -Dfeatures="+GIT_mixed" clean test-compile -Ppitest
