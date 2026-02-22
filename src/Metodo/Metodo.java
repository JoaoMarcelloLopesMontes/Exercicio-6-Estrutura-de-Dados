
package Metodo;

public class Metodo {
    
    public Metodo(){
    super();
    }
    
   public  int SomaNumeros(int VarA ,int VarB ){
    //Retorna quando valor de b for = 0.
    // Construido com base no seguinte raciocinio
    // A + B = VAL
    // Quando somamos por exemplo: 
    // 3 + 3 = 6
    // O mesmo resultado pode ser obtido com:
    // 4 + 2
    // 5 + 1
    // 6 + 0
    // Ou seja, quando B for zero A sera igual a soma de A + B
    if(VarB == 0)return VarA;
    
    // A função nada mais chama ela mesma incrementando + 1 para VarA ao mesmo tempo que decrementa para VarB
    //Retornando ao final VarA quando VarB = 0
    return SomaNumeros(VarA + 1, VarB - 1);
   }
}
