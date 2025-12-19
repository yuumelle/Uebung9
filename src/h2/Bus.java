package h2;

import java.util.ArrayList;
import java.util.Arrays;

public class Bus {

	ArrayList<Passenger> passengers;

	public Bus() {
		passengers = new ArrayList<>();
	}

	public void enterBus(Passenger p) {
		passengers.add(p);
	}

	private void exitBus() {
		for (int i = passengers.size() - 1; i >= 0; i--) {
			if (passengers.get(i).visited == passengers.get(i).planned) {
				passengers.remove(i);
			}
		}
	}

	public void nextStop(Passenger[] boarding) {
		for (Passenger p : passengers) {
			p.visited++;
		}

		exitBus();

		if (boarding != null) {
			for (Passenger p : boarding) {
				passengers.add(p);
			}
		}
	}

	public void nextStop() {
		nextStop(null);
	}

	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> removed = new ArrayList<>();

		for (int i = passengers.size() - 1; i >= 0; i--) {
			if (!passengers.get(i).hasTicket()) {
				removed.add(0, passengers.remove(i));
			}
		}
		return removed;
	}

	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		ArrayList<String> names = new ArrayList<>(Arrays.asList(passengerNames));

		for (int i = passengers.size() - 1; i >= 0; i--) {
			Passenger p = passengers.get(i);
			if (names.contains(p.getName())) {
				otherBus.enterBus(p);
				passengers.remove(i);
			}
		}
	}


}
