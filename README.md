Java as a script
----------------

https://openjdk.org/jeps/330
https://openjdk.org/jeps/458


"!#/usr/bin/env java..." does not work with files that end in .java - So add this to the header instead:

"///usr/bin/env java --source 21 $0 $@ ; exit $?"

*NOTE* Under Windows 10/11 best to run under bash shell (winget install Git.Git - C:\Program Files\Git\bash.exe)

```bash
#check java is in path
which java

#set java source files as executable
chmod +x myscript.java
chmod +x myscript2.java
chmod +x myscript3.java

#run
./myscript.java
./myscript2.java
./myscript3.java
```

Run java as script from jshell - jshell can load .java source and execute within a script

```bash
jshell jshell_script.jsh
```