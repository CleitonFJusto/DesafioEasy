fun main () {

    print("Digite um operação de no máximo 2 digitos: ")
    val conta = readln()!!

    val operador = conta.find { it == '+' || it == '-' ||  it == '*' || it == '/'}

    if (operador == null){
        println("Operador desconhecido")
        return
    }

    var partes = conta.split(operador)

    val n1 = partes[0].toDouble()
    val n2 = partes[1].toDouble()

    val resultado = when(operador){
        '+' -> n1 + n2
        '-' -> n1 - n2
        '*' -> n1 * n2
        '/' -> n1 / n2
        else -> 0.0
    }
    println("O resultado é : $resultado")

}