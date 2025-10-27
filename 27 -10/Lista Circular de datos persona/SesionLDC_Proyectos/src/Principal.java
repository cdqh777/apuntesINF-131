
public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LD_CircularPer A =  new LD_CircularPer();
		A.adiFinal("marce", 20);
		A.adiFinal("alan", 15);
		A.adiFinal("juan", 18);
		A.adiFinal("monica", 21);
		A.adiFinal("ruben", 23);
		
		//A.leer2(5);
		A.mostrar();
		System.out.println("---------------------------");
		//A.eliFinal();
		//A.eliPrimero();
		//A.mostrar();
		//System.out.println("---------------------------");
		//A.eliPrimero();
		//A.eliPrimero();
		//A.mostrar();
		//System.out.println("---------------------------");
		//A.eliPrimero();
		//A.eliPrimero();
		//A.mostrar();
		//System.out.println(A.nroNodos());
		
		//a) mostrar el anterior y siguiente de la persona de nombre x
			//si es el ultimo mostrar como siguiente el primer 
		String nomx = "juan";
		System.out.println("\na) Mostrar el anterior y siguiente de " + nomx);
		mostrarAntSig(A,nomx);
		
		//b) eliminar y mostrar el nodo anterior de la persona x
			//si es el primero eliminar el ultimo 
		nomx = "juan";
		NodoPer z = eliAnterior(A, nomx);
		System.out.println("\nb) Eliminar y mostrar el nodo anterior de " + nomx);
		if (z != null) {
		    System.out.println("Nodo eliminado: " + z.getNom() + " " + z.getEdad());
		}
		A.mostrar();
		
		//c) usando solo punteros, eliminar de la lista a las personas
		//con edad menor o igual a x
		int edadx = 18;
		eliPerMenores(A, edadx);
		System.out.println("\nc) Elimar personas de edad menor a " + edadx);
		A.mostrar();
		
		//d)usando solo punteros mostrar de manera invertida la lista
		System.out.println("\nd) Mostrar la lista invertida");
		listaInvertida(A);
	}
	static void mostrarAntSig(LD_CircularPer A, String nomx) {
		NodoPer R = A.getP();
		boolean sw = false;
		int nd = A.nroNodos();
		for (int i = 0; i < nd; i++) {
			if(R.getNom().equals(nomx)) {
				System.out.println("Anterior: " + R.getAnt().getNom());
				System.out.println("Siguiente: " + R.getSig().getNom());
				sw = true;
			}
			R = R.getAnt();
		}
		if(!sw)
			System.out.println("No existe el nombre");
	}
	static NodoPer eliAnterior(LD_CircularPer A, String nomx) {
	    NodoPer R = A.getP();
	    NodoPer nodoX = null;
	    int nd = A.nroNodos();
	    boolean encontrado = false;
	    for (int i = 0; i < nd; i++) {
	        if (R.getNom().equals(nomx)) {
	            nodoX = R;
	            encontrado = true;
	            break;
	        }
	        R = R.getAnt();
	    }
	    if (!encontrado) {
	        System.out.println("No existe la persona: " + nomx);
	        return null;
	    }
	    NodoPer nodoAnterior = nodoX.getAnt();
	    if (nd == 1) {
	        System.out.println("No se puede eliminar, solo existe un nodo");
	        return null;
	    }
	    
	    if (nd == 2) {
	        NodoPer nodoAEliminar = nodoAnterior;
	        
	        nodoX.setAnt(nodoX);
	        nodoX.setSig(nodoX);
	        if (nodoAEliminar == A.getP()) {
	            A.setP(nodoX);
	        }
	        nodoAEliminar.setAnt(null);
	        nodoAEliminar.setSig(null);
	        
	        return nodoAEliminar;
	    }
	    NodoPer nodoAnteriorDelAnterior = nodoAnterior.getAnt();
	    nodoAnteriorDelAnterior.setSig(nodoX);
	    nodoX.setAnt(nodoAnteriorDelAnterior);
	    
	    if (nodoAnterior == A.getP()) {
	        A.setP(nodoX);
	    }
	    nodoAnterior.setAnt(null);
	    nodoAnterior.setSig(null);
	    
	    return nodoAnterior;
	}
	static void eliPerMenores(LD_CircularPer A, int edadx) {
	    if (A.getP() == null) return;
	    NodoPer actual = A.getP();
	    NodoPer inicio = A.getP();
	    do {
	        NodoPer siguiente = actual.getSig();
	        if (actual.getEdad() <= edadx) {
	            if (actual == siguiente) {
	                A.setP(null);
	                return;
	            }
	            NodoPer ant = actual.getAnt();
	            NodoPer sig = actual.getSig();
	            ant.setSig(sig);
	            sig.setAnt(ant);
	            if (actual == A.getP()) {
	                A.setP(sig);
	            }
	            actual.setAnt(null);
	            actual.setSig(null);
	        }
	        actual = siguiente;
	    } while (actual != inicio && A.getP() != null);
	}
	static void listaInvertida(LD_CircularPer A) {
	    NodoPer actual = A.getP().getAnt();
	    NodoPer ultimo = actual;
	    
	    do {
	        System.out.println(actual.getNom() + " " + actual.getEdad());
	        actual = actual.getAnt();
	    } while (actual != ultimo);
	}
}
