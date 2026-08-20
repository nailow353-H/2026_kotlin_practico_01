fun main() {
    println("==================")
    println("= MENU =")
    println("==================")
    println("(1) ejercicio 1")
    println("(2) ejercicio 2")
    println("(3) ejercicio 3")
    println("(9) SALIR")
    println("SELECCIONE UNA OPCION")
    var op: Int=0
    op = readln()!!.toInt()
    when (op) {
        1-> Ejercicio_1()
        2-> Ejercicio_2()
        3-> Ejercicio_3()
        9-> println("ADIOS")
    }
}

fun Ejercicio_1() {
    var ant: Int= 0
    println("ingrese la antiguedad:")
    ant= readln()!!.toInt()
    var sal: Double= 0.0
    println("ingrese el salario:")
    sal= readln()!!.toDouble()
    bonoantiguedad(ant, sal)
}

fun Ejercicio_2() {
    var anio: Int= 0
    var porcentaje: Double = 0.0
    var monto: Double= 0.0
    println("ingrese el año:")
    anio= readln()!!.toInt()
    println("ingrese el porcentaje: ")
    porcentaje = readln()!!.toDouble()
    println("ingrese el monto: ")
    monto = readln()!!.toDouble()
    calcapital(anio,porcentaje,monto)
}
fun Ejercicio_3() {
    var n: Int= 0
    println("introduzca la cantidad de elementos")
    n= readln()!!.toInt()
    var vector: IntArray = IntArray(n)
    vector= serie(n)
    imprimirvector(n,vector)

}

fun imprimirvector(n: Int, vector: IntArray) {
    for (i in 0..n-1 ) {
        println("serie [$i]: ${vector[i]} ")
    }

}

fun serie(n: Int): IntArray {
    var res = IntArray(n)
    if(n>=1){
        res [0]=0
    }else if(n>=2){
        res[1]= 1
    }

    res[1]= 1
    for (i in 2..n-1) {
        if (n%2==0){
            res[i]=res[i-2]+4
        }else{
            res[i]=res[i-1]*2
        }

    }

    return res

}

fun calcapital(anio: Int, porcentaje: Double, monto: Double) {
    var montoact: Double =monto
    println("monto del año: 0 es ${"%.2f".format(montoact)}")
    for (i in 1..anio) {
        montoact = montoact + (montoact * porcentaje)/100
        println("monto del año: $i es ${"%.2f".format(montoact)} ")
    }
}

fun bonoantiguedad(ant: Int, sal: Double) {
    var porcentaje: Double=0.0
    var monto: Double=0.0
    when (ant){
        in 0..2 -> porcentaje = 0.0
        in 3..5 -> porcentaje= 5.0
        in 6..8 -> porcentaje=11.0
        in 9..11 -> porcentaje= 18.0
        in 12..15 ->porcentaje=  26.0
        in 16..20 ->porcentaje=  34.0
        in 21..25 -> porcentaje= 42.0
        else -> porcentaje= 50.0
    }
    monto = ((sal*3)*porcentaje)/100
    println("el porcentaje es $porcentaje y el bono es:$monto")
}