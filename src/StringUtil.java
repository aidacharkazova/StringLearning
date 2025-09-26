public class StringUtil {
    public static void main(String[] args) {

        String sentence = "She is a great person";
        sentence = sentence.toLowerCase();
        System.out.println(sentence);

        int count = sentence.length();
        System.out.println(count);

        sentence =  sentence.toUpperCase();
        System.out.println(sentence);

        sentence = sentence.replace("E", "_");
        System.out.println(sentence);


        System.out.println(sentence.charAt(1));

       String[] array =  sentence.split(" ");
       for (String word : array) {
           System.out.println(
                   word + " " + word.length()
           );
       }


    }
}
