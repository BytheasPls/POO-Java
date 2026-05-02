package org.example;

public class VideoGame {
    private String title; // Titulo del videojuego
    private String genre; // Género del videojuego
    private int hoursPlayed; //THoras jugadas al video juego
    private boolean isCompleted; // Estado de avance del juego

    public VideoGame(String title, String genre) {
        this.title = title;
        this.genre = genre;
        this.hoursPlayed = 0;
        this.isCompleted = false;
    }

    /*
    Log hours servirá para contar las horas jugadas cada ves que ingresa al juego
    y lo almacenará en la propiedad de hoursPlayed
     */
    public void longHours(int hours) {
        this.hoursPlayed += hours;
        System.out.println("______________________________________________\n" +
                           "Has jugado  : " + hours + " horas\n" +
                           "Al juego    : " + this.title + "\n" +
                           "Y su numero total de horas jugadas es: " + this.hoursPlayed + "\n" +
                           "______________________________________________"
        );
    }

    public void markAskCompleted(){
        this.isCompleted = true;
        System.out.println("*************************\n" +
                           "       FELICIDADES       \n" +
                           " Has completado el juego \n" +
                           "          " + this.isCompleted + "\n" +
                           "***************************"
        );
    }

//    public void markAskCompletePro(boolean status){
//
//        if (status == true) {
//            this.isCompleted = status;
//            System.out.println("*************************\n" +
//                    "       FELICIDADES       \n" +
//                    " Has completado el juego \n" +
//                    "         " + this.isCompleted + "       \n" +
//                    "***************************"
//            );
//        }else {
//            System.out.println(
//                    "**************************\n" +
//                    "        Lo SIENTO         \n" +
//                    "No has completado el juego\n" +
//                    "    " + this.isCompleted + "\n" +
//                    "****************************"
//            );
//        }
//    }

    public void displayGameInfo(){
        //USANDO TERNARIO
        String message;
        if (this.isCompleted){
            message = "Juego Completado\n";
        }else {
            message = "Juego no Completado\n";
        }
        //TERNARIO QUE PODRIA HABERSE USADO, PERO PRESENTA ERRORES DEBIDO A SU TIPO
        // this.isCompleted ? "Juego Completado\n" : "Juego Completado\n";

        System.out.println(
                "______________________________________________\n" +
                "                  " + this.title + "\n" +
                "______________________________________________\n" +
                "Genero         : " + this.genre + "\n" +
                "Horas jugadas  : " + this.hoursPlayed + "\n" +
                message +
                "______________________________________________"
        );
    }


}
