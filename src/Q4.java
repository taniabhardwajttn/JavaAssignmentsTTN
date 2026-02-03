public class Q4 {

    public static void main(String[] args) {

        // repeat()
        String repeatExample = "Java ";
        System.out.println("repeat(): " + repeatExample.repeat(3));

        // trim()  (removes only leading & trailing spaces - ASCII)
        String trimExample = "   Java   ";
        System.out.println("trim(): '" + trimExample.trim() + "'");

        // strip() (Unicode aware - Java 11)
        String stripExample = "   Java   ";
        System.out.println("strip(): '" + stripExample.strip() + "'");

        // isBlank()
        String blankExample = "   ";
        System.out.println("isBlank(): " + blankExample.isBlank());

        // indent()
        String indentExample = "Java\nSpring";
        System.out.println("indent():\n" + indentExample.indent(4));

        // transform()
        String transformExample = "java";
        String transformed =
                transformExample.transform(s -> s.toUpperCase());
        System.out.println("transform(): " + transformed);

        // stripIndent() (removes common indentation)
        String stripIndentExample = """
                    Java
                    Spring
                    Hibernate
                """;
        System.out.println("stripIndent():\n" + stripIndentExample.stripIndent());

        // translateEscapes()
        String escapeExample = "Java\\nSpring\\tBoot";
        System.out.println("translateEscapes():");
        System.out.println(escapeExample.translateEscapes());

        // Triple Quotes (Text Blocks)
        String textBlock = """
                This is a
                multi-line
                text block
                """;
        System.out.println("Triple Quotes:\n" + textBlock);

        // formatted()
        String formattedExample =
                "My name is %s and I have %d years of experience"
                        .formatted("Tania", 2);
        System.out.println("formatted(): " + formattedExample);
    }
}
