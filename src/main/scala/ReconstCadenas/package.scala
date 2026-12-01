import ArbolSufijos._
import Oraculo._

package object ReconstCadenas{


    def reconstruirCadenaIngenuo(n:Int,o: Oraculo): Seq[Char]={
        def sigmaN(n:Int): Seq[Seq[Char]]={
            for(x <- alfabeto; y <- sigmaN(n-1)) yield 

        }

        // hace falta caso base en la funcion auxiliar sigmaN y su yield

        (for(candidato <- sigmaN(n) if o(candidato)) yield candidato).headOption match{
            case None => throw new IllegalArgumentException("longitud 0, cadena vacia")
            case Some(candidato) => candidato
        }
            

    }
    

    def reconstruirCadenaMejorado(n:Int,o: Oraculo): Seq[Char]={


    }


    def reconstruirCadenaTurbo(n:Int,o: Oraculo): Seq[Char]={


    }


    def reconstruirCadenaTurboMejorada(n:Int,o: Oraculo): Seq[Char]={


    }


    def reconstruirCadenaTurboAcelerada(n:Int,o: Oraculo): Seq[Char]={


    }
}