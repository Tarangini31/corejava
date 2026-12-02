package javafirstcode;

public class Stationary {
	int priceofpencil;
	int totalmoney;

	public static void main(String[] args) {
		Stationary t = new Stationary();
		t.numberofpencils(100, 7);
		t.moneyreceived(100,7);

	}

	 void numberofpencils(int totalmoney, int priceofpencil) {

		System.out.println("number of pencils purchaced" + totalmoney / priceofpencil);
	}

	 void moneyreceived(int totalmoney, int priceofpencil ) {

		System.out.println("amount of money received:" + totalmoney % priceofpencil);
	}
}