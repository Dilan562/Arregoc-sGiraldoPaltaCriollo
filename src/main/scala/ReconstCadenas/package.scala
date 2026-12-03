import ArbolSufijos._
import Oraculo._

package object ReconstCadenas{
    val vacua = Seq(Nil)
    val SC0 = Seq[Seq[Nil]]


    def reconstruirCadenaIngenuo(n:Int,o: Oraculo): Seq[Char]={
        
        
        def sigmaN(k:Int): Seq[Seq[Char]]={
     
            if (k<=0) SC0
            else for(x <- alfabeto; y <- sigmaN(k-1)) yield x+: y
            
        } 

        (for(candidato <- sigmaN(n) if o(candidato)) yield candidato).headOption match{
            case None => vacua
            case Some(candidato) => candidato
        }
            

    }
    

    def reconstruirCadenaMejorado(n:Int,o: Oraculo): Seq[Char]={

        def SCadenas(k:Int): Seq[Seq[Char]]={
            
            if (k<=0) SC0
            else for(y <- SCadenas(k-1); x <- alfabeto; candidato = y:+ x if o(candidato)) yield candidato

        } 

        SCadenas(n).headOption match{
            case None => vacua
            case Some(candidato) => candidato
        }


    }


    def reconstruirCadenaTurbo(n:Int,o: Oraculo): Seq[Char]={

         def HalfCadenas(k:Int): Seq[Seq[Char]]={
            
            if (k<=0) SC0
            else for(y <- SCadenas(k/2); x <- alfabeto; candidato = y:+ x if o(candidato)) yield candidato

        } 

        HalfCadenas(n).headOption match{
            case None => throw new IllegalArgumentException("pendiente")
            case Some(candidato) => candidato
        }


    }


    def reconstruirCadenaTurboMejorada(n:Int,o: Oraculo): Seq[Char]={


    }


    def reconstruirCadenaTurboAcelerada(n:Int,o: Oraculo): Seq[Char]={


    }
}