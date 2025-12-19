package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrioListe prioListe = new PrioListe();

		Patient A = new Patient("A", 1);
		Patient B = new Patient("B", 10);
		Patient C = new Patient("C", 5);
		Patient D = new Patient("D", 7);

		prioListe.addPatient(A);
		prioListe.addPatient(B);
		prioListe.addPatient(C);
		prioListe.addPatient(D);

		System.out.println(prioListe);

		Patient next = prioListe.getNextPatient();
		System.out.println("Nächster Patient: " + next);

		System.out.println(prioListe);

		System.out.println("D Position: " + prioListe.getPosition(D));
	}

}
