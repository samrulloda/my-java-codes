public class HoranghaePrinter {
    public static void main(String[] args) {
        
        String[] horanghaeArray = new String[1000];
        
        
        for (int i = 0; i < horanghaeArray.length; i++) {
            horanghaeArray[i] = "Horanghae";
        }

        
        for (String element : horanghaeArray) {
            System.out.println(element);
        }
    }
}

//Just practicing arrays 