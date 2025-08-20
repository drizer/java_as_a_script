///usr/bin/env -S java --enable-preview --source 21 $0 $@ ; exit $?
//
// Linux 6.6.87.2-microsoft-standard-WSL2 : GNU bash, version 5.2.21(1)-release (x86_64-pc-linux-gnu)

public static void main(String[] args) {
    System.out.println("Hello World");
    if (args.length > 0) {
        System.out.println("first args : " + args[0]);
    }
}
