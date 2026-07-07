package Consumer;

import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Consumer;

/*class movie {
	String name;
	String review;
	String collection;

	@Override
	public String toString() {
		return "movie [name=" + name + ", review=" + review + ", collection=" + collection + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(collection, name, review);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		movie other = (movie) obj;
		return Objects.equals(collection, other.collection) && Objects.equals(name, other.name)
				&& Objects.equals(review, other.review);
	}

	public String getName() {
		return name;
	}

	public String getReview() {
		return review;
	}

	public String getCollection() {
		return collection;
	}

	public movie(String name, String review, String collection) {
		super();
		this.name = name;
		this.review = review;
		this.collection = collection;
	}
}*/
record movie(String name,String review,String collection) {
	
}

public class MyConsumer {
	public static void main(String[] args) {
		ArrayList<movie> m = new ArrayList<>();
		m.add(new movie("Dangal", "hit", "2500"));
		m.add(new movie("Geeta Govinda", "hit", "3500"));
		m.add(new movie("Surya Singham", "hit", "4500"));
		m.add(new movie("The god father", "hit", "1500"));
		m.add(new movie("fight club", "flop", "5500"));
		m.add(new movie("Babubali", "hit", "6500"));
		Consumer<movie> c = (u) -> {
//         if (u.review.equals("hit")) {
	         if (u.review().equals("hit")) {
//				System.out.println(u.getName());
				System.out.println(u.name());

			}

		};
		for (movie v : m) {
			c.accept(v);
		}
	}

}
