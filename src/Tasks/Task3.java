package Tasks;

public class Task3 {
    public static String saitleriEvezEt(String metn) {


        if (metn == null || metn.isEmpty()) {
            return metn;
        }

        StringBuilder builder = new StringBuilder(metn);


        String saitler = "aeəıioöuüAEƏIİOÖUÜ";

        for (int i = 0; i < builder.length(); i++) {

            char hazirkiSimvol = builder.charAt(i);

            if (saitler.indexOf(hazirkiSimvol) != -1) {

                builder.setCharAt(i, '*');
            }
        }

        return builder.toString();
    }

    public static void main(String[] args) {
        String numuneCumle = "Bu bir test cümləsidir və Azərbaycan dilindədir.";

        System.out.println("Orijinal cümlə: " + numuneCumle);

        String netice = saitleriEvezEt(numuneCumle);

        System.out.println("Nəticə: " + netice);
    }
}
