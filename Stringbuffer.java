public class Stringbuffer {
    public static void main(String[] args) {
        StringBuffer loveMessage = new StringBuffer("Love grows with ");

        loveMessage.append("kindness");
        loveMessage.append(", trust");
        loveMessage.append(", respect");
        loveMessage.append(", and understanding.");

        System.out.println(loveMessage);

        loveMessage.insert(17, "care, ");
        System.out.println("Updated message: " + loveMessage);

        int kindnessStart = loveMessage.indexOf("kindness");
        loveMessage.replace(kindnessStart, kindnessStart + "kindness".length(), "patience");
        System.out.println("Final message: " + loveMessage);
    }
}
