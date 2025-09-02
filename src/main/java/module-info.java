/**
 *
 * <p>
 *     Provides a basic interface for java swing design, event handling, and file management. The UISystem class represents a top level representation of the application. Calling UISystem.load("filepath") will load an xml file, structured in JSML, and set up a tree structure made of Java Swing components. This allows fast prototyping for basic GUI applications. The xml file structure is similar to HTML, with tags like &lt;JFrame&gt;&lt;/JFrame&gt; to represent a swing JFrame. You can override the JComponent wrapper classes to attach custom behaviors to GUI elements. For example, If you created a class named MyCustomButton.java, and then used the tag &lt;MyCustomButton&gt;&lt;/MyCustomButton&gt;, you can write whatever you want in MyCustomButton.java, and it will respond to GUI events how you programmed it.
 * </p>
 *
 * @since 1.0-SNAPSHOT
 * @author obedh
 */
module jsml {
    requires java.base;

    exports com.obedotto.jsml.ui;
}