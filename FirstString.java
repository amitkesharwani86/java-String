public class FirstString {
    public static void main(String[] args) {
        String str = "Hello Java";

        // 1️⃣ length()
        System.out.println("Length: " + str.length());

        // 2️⃣ charAt()
        System.out.println("Char at index 1: " + str.charAt(1));

        // 3️⃣ substring()
        System.out.println("Substring (0,5): " + str.substring(0, 5));

        // 4️⃣ contains()
        System.out.println("Contains 'Java'? " + str.contains("Java"));

        // 5️⃣ equals() and equalsIgnoreCase()
        System.out.println("Equals 'Hello Java'? " + str.equals("Hello Java"));
        System.out.println("EqualsIgnoreCase 'hello java'? " + str.equalsIgnoreCase("hello java"));

        // 6️⃣ toUpperCase() and toLowerCase()
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        // 7️⃣ indexOf() and lastIndexOf()
        System.out.println("Index of 'J': " + str.indexOf('J'));
        System.out.println("Last index of 'a': " + str.lastIndexOf('a'));

        // 8️⃣ replace()
        System.out.println("Replace 'Java' with 'World': " + str.replace("Java", "World"));

        // 9️⃣ trim()
        String spaced = "   Hello   ";
        System.out.println("Trimmed: '" + spaced.trim() + "'");

        // 🔟 split()
        String[] parts = str.split(" ");
        for (String word : parts) {
            System.out.println("Word: " + word);
        }

        // 11️⃣ startsWith() and endsWith()
        System.out.println("Starts with 'He'? " + str.startsWith("He"));
        System.out.println("Ends with 'va'? " + str.endsWith("va"));

        // 12️⃣ compareTo()
        System.out.println("Compare to 'Hello World': " + str.compareTo("Hello World"));

        // 13️⃣ concat()
        System.out.println("Concatenated: " + str.concat(" Programming!"));
    }
}