//Ejercicio1
def myMethod(datos: List[Double]): Double = {
  val logs = datos.map(math.log)
  val promedio = logs.sum / logs.length
  val sumaCuadrados = logs.map(l => math.pow(l - promedio, 2)).sum
  math.sqrt(sumaCuadrados / logs.length)
}
//Ejercicio 2
//Parte generada con IA:
//Prompt:como generarias una funcion para ajustar las listas de precios segun este enunciado: En una tienda digital se trabaja con listas de precios que necesitan ser ajustadas antes de ser mostradas al usuario.
def procesarPrecios(precios: List[Double], reglaAjuste: Double => Double): List[Double] =
  precios.map(p => reglaAjuste(p))
//FIN DE LINEA GENERADA POR IA
def impuesto12(precio: Double): Double =
  precio * 1.12
def descuento10(precio: Double): Double =
  precio * 0.90
def promoGrandesCompras(precio: Double): Double =
  if (precio > 100) precio * 0.80 else precio

//Ejercicio 3
def generadorIncrementador(incremento: Int): Int => Int = {
  (x: Int) => x + incremento