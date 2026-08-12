# DevOps Experiment 2 — Task 6: Jenkins integration with Git (SCM)

Plain-Java project built by a Jenkins freestyle job that pulls this repository
from GitHub and rebuilds automatically whenever a change is pushed.

## Run from the command line

```bash
javac -d classes src/*.java
java -cp classes Main
```

`Main` prints the results of `NumberUtils` and then runs `SelfTest`, which exits
non-zero if any assertion fails — that is what makes the Jenkins build go red.
