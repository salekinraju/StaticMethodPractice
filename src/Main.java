public class Main {
    public static void main(String[] args) {
        // Static = Makes a variable or method belong to the class rather than to any specific object.
        //          Commonly used for utility methods or shared resources.

        Friend friend1 = new Friend("Sim");
        Friend friend2 = new Friend("Anika");
        Friend friend3 = new Friend("Nousin");
        Friend friend4 = new Friend("Voot");


        //System.out.println(Friend.numOfFriends);
        Friend.showFriends();
       // System.out.println(Math.round(3.99)); Math is static


    }

}



