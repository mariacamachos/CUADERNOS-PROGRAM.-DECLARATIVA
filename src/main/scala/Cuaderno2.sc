import scala.collection.immutable.::

//EJEMPLOS
//RECURSIVIDAD NORMAL
def sumaMal(l: List[Int]): Int = l match
  case Nil => 0
  case h :: t => h + sumaMal(t)

sumaMal(List(1,2,3,4))

//RECURSIVIDAD DE COLA
def suma(l: List[Int]): Int =
  def sumaAux(l: List[Int], acc: Int): Int = l match
    case h  :: t => sumaAux(t, acc + h)
    case Nil => acc

  sumaAux(l,0)

//RECURSIVIDAD DE COLA CON LISTAS PARES (num elementos par)
def sumapar(l: List[Int]): Int =
  def sumaAuxpar(l: List[Int], acc: Int): Int = l match
    case el1 :: el2 :: t => sumaAuxpar(t, acc + el1 + el2)
    case h :: t => sumaAuxpar(t, acc + h)
    case Nil => acc

  sumaAuxpar(l, 0)

//RECURSIVIDAD DE COLA CON LISTAS IMPARES Y PAR
def sumalista(l: List[Int]): Int =
  def sumaAuxlista(l: List[Int], acc: Int): Int = l match
    case el1 :: el2 :: t => sumaAuxlista(t, acc + el1 + el2)
    case el1 :: Nil => el1 + acc
    case Nil => acc

  sumaAuxlista(l, 0)


