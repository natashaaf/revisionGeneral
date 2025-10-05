//public boolean main() {
//1. Datos personales: Declara variables para almacenar el nombre y la edad de una persona.
//Muestra un mensaje en pantalla con esos datos concatenados en una sola frase.
//    String nombre = "Jose";
//    int edad = 19;
//    System.out.println(String.format(nombre + " tiene " + edad + " años."));
//
/// /2. Constante matemática: Declara una constante con el valor de p y una variable con el radio de un
/// /círculo. Calcula y muestra el área del círculo.
//    double valorPI = 3.14;
//    double radioCirculo = 6.4;
//    System.out.println("Circulo: " + valorPI * (radioCirculo * radioCirculo));

import java.util.Scanner;

/// /6. Comparación de números: Declara dos variables enteras. Usa un condicional para determinar
/// /cuál de los dos números es mayor y muestra el resultado.
//    int num1 = 80;
//    int num2 = 9;
//
//    if (num1 > num2) {
//        System.out.println("Numero mayor: " + num1);
//    } else  {
//        System.out.println("Numero mayor: " + num2);
//    }
//    //7. Número par o impar: Declara una variable entera. Verifica si el número es par o impar y muestra
//    //el mensaje correspondiente.
//
//    int numero =7;
//    if (numero % 2 ==0) {
//        System.out.println("Es par" );
//    } else  {
//        System.out.println("Es impar" );
//    }
//    //9. Días de la semana: Declara una variable entera que represente un día de la semana (1 = lunes,
//    //2 = martes, 3 = miércoles, etc.). Utiliza un switch para mostrar el nombre del día correspondiente.
//
//    int dia = 5;
//    switch (dia) {
//        case 1:
//            System.out.println("Dia 1 = Lunes" );
//            break;
//            case 2:
//                System.out.println("Dia 2 = Martes" );
//                break;
//                case 3:
//                    System.out.println("Dia 3 = Miercoles" );
//                    break;
//                    case 4:
//                    System.out.println("Dia 4 = Jueves" );
//                    break;
//                    case 5:
//                        System.out.println("Dia 5 = Viernes" );
//                        break;
//                        case 6:
//                            System.out.println("Dia 6 = Sabado" );
//                            break;
//                            case 7:
//                            System.out.println("Dia 7 = Domingo" );
//                            break;
//        default:
//            System.out.println("número invalido.");
//    }
//    //10. Aplicar descuento: Declara una variable con el precio de un producto y una variable booleana
//    //que indique si tiene descuento. Si la variable booleana es verdadera, aplica un 10% de descuento
//    //y muestra el precio final.
//
//    double precioProducto = 46.80;
//    boolean descuento = true;
//    double precioFinal;
//
//    precioFinal = precioProducto*0.10;
//
//    if (descuento) {
//        System.out.println("Precio final: " + (precioProducto-precioFinal));
//    } else{
//        System.out.println("No tiene descuento.");
//    }
//    //5. Temperatura: Declara una variable con una temperatura en grados. Si es mayor a 30 muestra
//    //'Hace calor', de lo contrario muestra 'Clima agradable'.
//    int temperatura = 80;
//
//    if (temperatura > 30) {
//        System.out.println("Hace calor - " + temperatura);
//    } else  {
//        System.out.println("Clima agradable - " + temperatura);
//    }

//9. Día festivo: Declara una variable booleana que indique si hoy es festivo. Muestra 'Día libre' si es
//verdadero o 'Día laboral' si es falso.
//    boolean esFestivo = false;
//
//    if(esFestivo) {
//        System.out.println("Día libre.");
//    } else{
//        System.out.println("Día laboral.");
//    }
//10. Número dentro de rango: Declara una variable entera y verifica si se encuentra entre 1 y 10
//(inclusive). Muestra un mensaje indicando si está dentro o fuera del rango.

//    int num = 0;
//
//    if  (num <= 10 && num > 0) {
//        System.out.println("Dentro del rango");
//    } else  {
//        System.out.println("Fuera del rango");
//    }
//4.
//Usuario y contraseña: Declara dos variables String, una para usuario y otra para contraseña. Si usuario es 'admin'
// y contraseña es '1234', muestra 'Acceso permitido', en caso contrario 'Acceso denegado'.

//    String usuario = "admin";
//    String contrasena = "1234";
//
//    if (usuario== "admin" && contrasena=="1234") {
//        System.out.println("Acceso permitido.");
//    } else  {
//        System.out.println("No tiene permisos para este usuario.");
//    }
//8.
//Contraseña segura: Declara una variable String con una contraseña. Si la longitud es mayor o igual a 8 y
// contiene el carácter '@' muestra 'Contraseña segura', en caso contrario 'Contraseña insegura'.

//    String contrasena = "1236@";
//
//    if (contrasena.length() >= 8 && contrasena.contains("@")) {
//        System.out.println("Contrasena segura");
//    } else{
//        System.out.println("Contrasena insegura");
//    }
//9.
//Evaluar dos números: Declara dos números enteros. Si ambos son positivos muestra 'Ambos positivos',
// si ambos son negativos 'Ambos negativos', en otro caso 'Son diferentes'.

//    int num1 = 2;
//    int num2 = 2;
//
//    if (num1 % 2 == 0 && num2 % 2 == 0) {
//        System.out.println("Ambos son positivos.");
//    } else if (num1 % 2 != 0 && num2 % 2 != 0) {
//        System.out.println("Ambos son negativos.");
//    } else{
//        System.out.println("Ambos son diferentes.");
//    }
//10.
//Operador ternario: Declara una variable entera con una edad. Usa el operador ternario para guardar en una
// variable String 'Mayor de edad' o 'Menor de edad' según corresponda, y muéstralo.
//
//    int edad = 3;
//
//    System.out.printf((edad >= 18)? "Mayor" : "Menor");
//3. Radar de velocidad: Ingresa la velocidad de un coche. Si es mayor a 120 km/h muestra
//'Multa', si es menor o igual 'Velocidad correcta'.
//
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Ingrese la velocidad: ");
//
//    int velocidade = sc.nextInt();
//
//    System.out.println((velocidade <= 120)? "Velocidad correcta" : "Multa");

//7. Juego de adivinanza: Ingresa un número secreto y luego una suposición. Indica si acertó, si
//el número secreto es mayor o menor.

//    Scanner sc = new Scanner(System.in);
//
//    int numSecreto = 12;
//
//    System.out.println("JUEGO DE ADIVINANZA");
//    System.out.println("Indique un número:");
//    int suposicion = sc.nextInt();
//
//    if (numSecreto == suposicion) {
//        System.out.println("Acertó");
//    } else{
//        System.out.println("Intente nuevamente");
//    }
//9. Sistema de votación: Ingresa 3 votos (String: 'A', 'B' o 'C'). Muestra quién ganó o si hay
//empate.

//    Scanner sc = new Scanner(System.in);
//    System.out.println("Vote A, B o C: ");
//    String voto1 = sc.nextLine().toLowerCase();
//
//    System.out.println("Vote A, B o C: ");
//    String voto2 = sc.nextLine().toLowerCase();
//
//    System.out.println("Vote A, B o C: ");
//    String voto3 = sc.nextLine().toLowerCase();
//
//    int votoA = 0;
//    int votoB = 0;
//    int votoC = 0;
//
//    if (voto1.equals("a")) {
//        votoA++;
//    } else if (voto1.equals("b")) {
//        votoB++;
//    } else {
//        votoC++;
//    }
//
//    if (voto2.equals("a")) {
//        votoA++;
//    } else if (voto2.equals("b")) {
//        votoB++;
//    } else {
//        votoC++;
//    }
//
//    if (voto3.equals("a")) {
//        votoA++;
//    } else if (voto3.equals("b")) {
//        votoB++;
//    } else {
//        votoC++;
//    }
//
//    if (votoA > votoB && votoA > votoC) {
//        System.out.println("Ganador: A");
//    } else if (votoB > votoA && votoB > votoC) {
//        System.out.println("Ganador: B");
//    } else if (votoC > votoA && votoC > votoB) {
//        System.out.println("Ganador: C");
//    } else {
//        System.out.println("Empate.");
//10. Calculadora básica: Ingresa dos números y una operación (+, -, *, /). Muestra el resultado
//según la operación.

//    Scanner sc = new Scanner(System.in);
//    System.out.println("Número 1: ");
//    int num1= sc.nextInt();
//
//    System.out.println("Número 2: ");
//    int num2= sc.nextInt();
//
//    System.out.println("Ingrese la operación +, - , * , /");
//    char operacion = sc.next().charAt(0);
//
//    if (operacion == '+'){
//        System.out.println(num1 + num2);
//    } else if (operacion == '-'){
//        System.out.println(num1 - num2);
//    }else if (operacion == '*'){
//        System.out.println(num1 * num2);
//    } else {
//        System.out.println(num1/num2);
//    }
//1. La NASA está probando sensores de temperatura en las alas de un avió n experimental.
//Crea un array de enteros que represente las temperaturas registradas en cada ala. Recorre el
//array y muestra ú nicamente las temperaturas que superan los 100 grados.

//    int temperatura[] = {200, 100, 50, 20, 500, 700};
//
//    System.out.println("Temperaturas: ");
//
//    for (int i = 0; i < temperatura.length; i++) {
//        if (temperatura[i] > 100) {
//            System.out.println(temperatura[i]);
//        }
//    }

//2. Un streamer guarda la cantidad de espectadores en cada hora de transmisió n en un array.
//Recorre el array e imprime en qué horas el nú mero de espectadores fue mayor a 1000.
//Ademá s, cuenta cuá ntas veces se superó esa cifra.

//    int horaTransmission[] = {2000, 1000, 3000, 200, 20};
//    int contador = 0;
//
//    for (int i = 0; i < horaTransmission.length; i++) {
//        if (horaTransmission[i] > 1000) {
//            System.out.println(horaTransmission[i]);
//            contador++;
//        }
//    }
//    System.out.println("La cifra fue superada " + contador + " veces.");

//3. Un banco registra en un array los movimientos de una cuenta (positivos ingresos,
//negativos gastos). Recorre el array y calcula el saldo final. Muestra tambié n cuá ntos
//movimientos fueron ingresos y cuántos fueron gastos.

//    double movimientosCuenta[] = {-2, -4, 1, 800, 900, -9, 2};
//    double saldo = 0;
//    int contadorMovimientoIngreso = 0;
//    int contadorMovimientoGasto = 0;
//
//    for (int i = 0; i < movimientosCuenta.length; i++) {
//        saldo += movimientosCuenta[i]; // suma el movimiento al saldo
//
//        if (movimientosCuenta[i] >= 0) {
//            contadorMovimientoIngreso++;
//        } else {
//            contadorMovimientoGasto++;
//        }
//    }
//
//    System.out.println("Saldo final: " + saldo);
//    System.out.println("Número de ingresos: " + contadorMovimientoIngreso);
//    System.out.println("Número de gastos: " + contadorMovimientoGasto);

//}

//4. Un profesor guarda las notas de 20 alumnos en un array. Recorre el array y determina
//cuá ntos alumnos han aprobado (nota >= 5). Crea una funció n que reciba una nota y
//devuelva si es aprobado o suspenso.
//public class Main {
//    public static void main(String[] args) {
//
//        double notas[] = {9, 8, 5, 3, 1, 9, 8, 5, 3, 1, 0, 8, 0, 3, 1, 9, 8, 5, 3, 1};
//
//        int contadorAprobados = 0;
//
//        for (int i = 0; i < notas.length; i++) {
//            if (notas[i] >= 5) {
//                contadorAprobados++;
//            }
//        }
//        System.out.println("Alumnos aprobados: " + contadorAprobados);
//
//        for (int i = 0; i < notas.length; i++) {
//            System.out.println("Nota: " + notas[i] + " - " + (aprobado(notas[i]) ? "Aprobado" : "Suspenso"));
//        }
//
//    }
//
//    public static boolean aprobado(double nota) {
//        return nota >= 5; // true si la nota es mayor o igual a 5
//    }

//5. Tienes un array con el tiempo de ejecució n (en milisegundos) de varios algoritmos.
//Recorre el array y encuentra cuá l fue el tiempo má s rá pido y el má s lento.
//public void main() {
//
//    double tiempoEjecucion[] = {0.2, 0.003, 1, 0.5, 0.690, 9};
//
//    double mayorTiempo = tiempoEjecucion[0];
//    double menorTiempo = tiempoEjecucion[0];
//
//    for (int i = 0; i < tiempoEjecucion.length; i++) {
//        if (tiempoEjecucion[i] > mayorTiempo){
//            mayorTiempo = tiempoEjecucion[i];
//        } else if (tiempoEjecucion[i] < menorTiempo) {
//            menorTiempo = tiempoEjecucion[i];
//        }
//    }
//    System.out.println("Mayor tiempo: " + mayorTiempo);
//    System.out.println("Menor tiempo: " + menorTiempo);

//6. En un partido de baloncesto, un array almacena los puntos anotados por cada jugador de
//un equipo. Recorre el array y muestra el total de puntos del equipo. Ademá s calcula la media
//de puntos por jugador.

//    double puntosJugadores [] ={9, 7, 4, 5, 1};
//    double contadorPuntos = 0;
//
//    for (int i = 0; i < puntosJugadores.length; i++) {
//        contadorPuntos += puntosJugadores[i];
//    }
//
//    System.out.println("Puntos del equipo: " + contadorPuntos);
//    System.out.println("Media de puntos: " + contadorPuntos/puntosJugadores.length);
//
//7. Un saté lite envía un array con niveles de radiació n detectados en distintas ó rbitas.
//Recorre el array y genera un nuevo array solo con los valores superiores a 50. Imprime el
//array resultante.

//    double nivelRadiacion[] = {3, 4, 50, 60, 80, 90, 2};
//    ArrayList<Double> radiacionAlta = new ArrayList<>();
//
//    for (int i = 0; i < nivelRadiacion.length; i++) {
//        if (nivelRadiacion[i] > 50) {
//            radiacionAlta.add(nivelRadiacion[i]);
//        }
//    }
//    System.out.println("radiacion alta: " + radiacionAlta);

//8. Convierte el String “La verdad es que estos ejercicios me cuecen" en un array de chars y,
//usando StringBuilder, construye un nuevo String solo con las vocales. Muestra el resultado.

//    String frase = "La verdad es que estos ejercicios me cuecen";
//    char[] caracteres = frase.toCharArray();
//
//    StringBuilder soloVocales = new StringBuilder();
//
//    for (int i = 0; i < caracteres.length; i++) {
//        char encontrarVocal = Character.toLowerCase(caracteres[i]); // convert para minúscula
//        if (encontrarVocal == 'a' || encontrarVocal == 'e' || encontrarVocal == 'i' || encontrarVocal == 'o' || encontrarVocal == 'u') {
//            soloVocales.append(encontrarVocal);
//        }
//    }
//
//    System.out.println("Vocales encontradas: " + soloVocales.toString());

//9. Un nú mero de cuenta bancaria se guarda en un String. Convierte el String a char[],
//recórrelo y con StringBuilder genera un nuevo String que solo contenga los dígitos pares.

//    String cuentaBancaria = "fgj7623456abc";
//    char[] caracterNumero = cuentaBancaria.toCharArray();
//
//    StringBuilder numerosPares = new StringBuilder();
//
//    for (int i = 0; i < caracterNumero.length; i++) {
//        char encontrarNumero = caracterNumero[i];
//
//        if (Character.isDigit(encontrarNumero)) {
//            int digito = Character.getNumericValue(encontrarNumero);
//            if (encontrarNumero % 2 == 0) {
//                numerosPares.append(encontrarNumero);
//            }
//        }
//
//    }
//    System.out.println("Número par encontrado: " + numerosPares.toString());
//}

//10. En un array se registran las velocidades de los corredores en una marató n. Recorre el
//array y muestra qué corredores superaron los 20 km/h. Crea una función que reciba la
//velocidad y devuelva un mensaje indicando si es 'Rá pido' o 'Normal'.
//public void main() {
//
//    double velocidadesCorredores[] = {200, 100, 30,10, 50, 20};
//
//    for (int i = 0; i < velocidadesCorredores.length; i++) {
//        System.out.println("Corredor " + (i+1) + ": " + esRapido(velocidadesCorredores[i]));
//    }
//}
//
//public static String esRapido(double velocidad) {
//    if (velocidad > 20) {
//        return "Rápido";
//    } else {
//        return "Normal";
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        //1. Crea una función que muestre por pantalla 'Robot inicializado'. Llama a la función desde el main.
//
//        System.out.println(mensaje());
//    }
//    public static String mensaje() {
//        return "Robot inicializado.";
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        //2. Crea una función que imprima el mensaje 'Sensores calibrados correctamente'. Llama a la
//        //función.
//        System.out.println(mensaje());
//    }
//    public static String mensaje (){
//       return "Sensores calibrados correctamente.";
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//
//        //3. Crea una función que muestre un mensaje con tu nombre como si fueras el programador del
//        //robot.
//        System.out.println(nombreProgramadorx ());
//    }
//    public static String nombreProgramadorx (){
//        return "Programado por Natasha";
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        //4. Crea una función que reciba el nombre de un robot como parámetro y muestre un mensaje de
//        //bienvenida.
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Escriba el nombre del robot:");
//        String nombre = sc.nextLine();
//
//        System.out.println("Bienvenidx, " + nombreRobot(nombre) + "!");
//    }
//    public static String nombreRobot(String nombre){
//        return nombre;
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        //5. Crea una función que reciba dos números y devuelva la suma como si fueran datos de sensores.
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Escriba el primer numero: ");
//        int num1 = Integer.parseInt(scanner.nextLine());
//
//        System.out.println("Escriba el segundo numero: ");
//        int num2 = Integer.parseInt(scanner.nextLine());
//
//        System.out.println(suma(num1, num2));
//    }
//
//    public static int suma(int a, int b) {
//        return a + b;
//    }
//}


//void main() {
//    //6. Crea una función que reciba la velocidad de un motor y muestre si es segura (<100) o peligrosa
//    //(>=100).
//    Scanner scanner = new Scanner(System.in);
//    System.out.println("Ingrese la velocidad del motor: ");
//    int velocidadUsuario = Integer.parseInt(scanner.nextLine());
//    System.out.println("Velocidad "+ velocidadMotor(velocidadUsuario)+ ".");
//}
//public static String velocidadMotor(int velocidad) {
//    if (velocidad < 100) {
//        return "Segura";
//    }
//    return "Peligrosa";
//}

//public class Main {
//    public static void main(String[] args) {
//        //7. Crea una función que reciba un número N y en un bucle muestre 'Movimiento ejecutado' N
//        //veces.
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Ingrese un número: ");
//        int numN = Integer.parseInt(scanner.nextLine());
//
//        System.out.println("Movimiento ejecutado " + movimientos(numN) + " veces.");
//    }
//    public static int movimientos(int ejecucion) {
//        for (int i = 1; i <= ejecucion; i++) {
//        }
//        return ejecucion;
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        //8. Crea una función que reciba una temperatura y muestre si el robot debe enfriarse (>40 grados) o
//        //seguir funcionando.
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Ingrese la temperatura: ");
//        float temperaturaUsuario = Float.parseFloat(scanner.nextLine());
//
//        System.out.printf (mensaje(temperaturaUsuario));
//
//    }
//    public static String mensaje(float temperatura) {
//       if  (temperatura > 40) {
//           return temperatura + " Debe enfriarse.";
//       }
//       return temperatura + " Debe seguir funcionando.";
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        //9. Crea una función que reciba tres lecturas de un sensor de distancia y devuelva la más pequeña
//        //(mínima).
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Digite el primer valor:");
//        int lectura1 = Integer.parseInt(scanner.nextLine());
//        System.out.println("Digite el segundo valor:");
//        int lectura2 = Integer.parseInt(scanner.nextLine());
//        System.out.println("Digite el tercer valor:");
//        int lectura3 = Integer.parseInt(scanner.nextLine());
//
//        System.out.println("Valor mínimo: "+ valorDistancia(lectura1, lectura2, lectura3));
//    }
//    public static int valorDistancia(int a, int b, int c) {
//        int menor = a;
//
//        if (b < menor) {
//            menor = b;
//        }
//        if (c < menor) {
//            menor = c;
//        }
//
//        return menor;
//    }
//}
public class Main {
    public static void main(String[] args) {
        //10. Crea una función que reciba un número N y, usando un bucle, simule que el robot da N pasos,
        //mostrando cada paso.

        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduzca un número: ");
        int pasosUsuario = Integer.parseInt(scanner.nextLine());

        pasosRobot(pasosUsuario);
    }
    public static void pasosRobot(int pasos) {

        for (int i = 1; i <= pasos; i++) {
            System.out.println("Paso " + i);
        }
    }
}

