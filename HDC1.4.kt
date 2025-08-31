import java.util.Scanner
import kotlin.math.PI

fun main() {
    val sc = Scanner(System.`in`)

    println("=== Cálculo de Áreas de Figuras Planas ===")
    println("Escolha a figura:")
    println("1 - Retângulo")
    println("2 - Quadrado")
    println("3 - Losango")
    println("4 - Trapézio")
    println("5 - Paralelogramo")
    println("6 - Triângulo")
    println("7 - Círculo")
    print("Opção: ")

    val opcao = sc.nextInt()

    when (opcao) {
        1 -> {
            print("Digite a base: ")
            val base = sc.nextDouble()
            print("Digite a altura: ")
            val altura = sc.nextDouble()
            val area = base * altura
            println("Área do Retângulo = $area")
        }
        2 -> {
            print("Digite o lado: ")
            val lado = sc.nextDouble()
            val area = lado * lado
            println("Área do Quadrado = $area")
        }
        3 -> {
            print("Digite a diagonal maior: ")
            val dMaior = sc.nextDouble()
            print("Digite a diagonal menor: ")
            val dMenor = sc.nextDouble()
            val area = (dMaior * dMenor) / 2
            println("Área do Losango = $area")
        }
        4 -> {
            print("Digite a base maior: ")
            val bMaior = sc.nextDouble()
            print("Digite a base menor: ")
            val bMenor = sc.nextDouble()
            print("Digite a altura: ")
            val h = sc.nextDouble()
            val area = ((bMaior + bMenor) * h) / 2
            println("Área do Trapézio = $area")
        }
        5 -> {
            print("Digite a base: ")
            val base = sc.nextDouble()
            print("Digite a altura: ")
            val altura = sc.nextDouble()
            val area = base * altura
            println("Área do Paralelogramo = $area")
        }
        6 -> {
            print("Digite a base: ")
            val base = sc.nextDouble()
            print("Digite a altura: ")
            val altura = sc.nextDouble()
            val area = (base * altura) / 2
            println("Área do Triângulo = $area")
        }
        7 -> {
            print("Digite o raio: ")
            val r = sc.nextDouble()
            val area = PI * r * r
            println("Área do Círculo = $area")
        }
        else -> println("Opção inválida!")
    }
}