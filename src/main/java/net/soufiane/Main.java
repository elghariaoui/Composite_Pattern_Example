package net.soufiane;

import net.soufiane.filesystem.Folder;
import net.soufiane.filesystem.File;

public class Main {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        root.addChild(new File("pom.xml"));
        root.addChild(new File("README.md"));
        Folder src = (Folder) root.addChild(new Folder("src"));

        src.addChild(new File("test.txt"));
        Folder java = (Folder) src.addChild(new Folder("java"));
        Folder test = (Folder) src.addChild(new Folder("Test"));
        java.addChild(new File("Main.java"));
        test.addChild(new File("Test.java"));
        root.print();

    }
}