
import java.util.ArrayList;

public class FilmProgram {
	private ArrayList<Film> list; //αρχικοποίηση λίστας
	
	public FilmProgram() {
		list = new ArrayList<Film>(); //δημιουργείται νέα λίστα και δέχεται μόνο ταινίες
		}
	
	public void storeFilm(Film f) { //βάζει ταινία σε λίστα
		list.add(f); //πρόσθεσε το f το τέλος της λίστας
	}
	
	public ArrayList<Film> getList() { //επιστρέφει ολόκληρη τη λίστα
		return list;
	}

	public ArrayList<Film> candidateFilms() {
		ArrayList<Film> results = new ArrayList<Film>();

		for (Film f : list) {
			if (f.isCandidacy() == true) {
				results.add(f);
			}
		}
		return results;
	}

	
	public ArrayList<Film> monthFilms(int month) {
		ArrayList<Film> results = new ArrayList<Film>();

		for (Film f : list) {
			String date = f.getShowDate();
			String m = date.substring(3, 5);
			int filMonth = Integer.parseInt(m);

			if (filMonth == month) {
				results.add(f);
			}
		}
		return results;
	}
	

	public double filmsMeanTime() {
		int sum = 0; // μέσος όρος = άθροισμα όλων των τιμών / πλήθος τιμών
		int count = list.size();

		for (Film f : list) {
			sum += f.getPlayingTime(); 
		}
		if (count == 0) {
			return 0;}
		else {
			return (double) sum / count;
		}	
	}
	
	public void findFilm(String title) {
		boolean found = false; // true ή false;
		for (Film f : list) {
			if (f.getTitle().equals(title)) {
				f.print();
				found = true;
			}
		}
		if (found == false) {
			System.out.println("The film " + title + " does not belong to the collection");
			
		}
	}
	
	public void showFilms(ArrayList<Film> alist) {
		for (Film f : alist) {
			f.print();
		}
	}
}


