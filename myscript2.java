///usr/bin/env -S java --enable-preview --source 24 $0 $@ ; exit $?
//
// Windows 11 Pro 24H2 : GNU bash, version 5.2.37(1)-release (x86_64-pc-msys)

public static void main(String[] args) {
    println("Hello World");
    if (args.length > 0) {
        println("first args : " + args[0]);
    }
}
