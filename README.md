Java as a script

"!#/usr/bin/env java..." does work with files that end in .java.
So add this to the header instead:

"///usr/bin/env java --source 21 $0 $@ ; exit $?"

NOTE: Under Windows 10/11 best to run under bash.exe shell