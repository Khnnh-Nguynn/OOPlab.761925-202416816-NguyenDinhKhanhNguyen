package hust.soict.dsai.aims.media;

public abstract class Media implements Comparable<Media> {
	private static int nbMedia = 0;
	
	private int id;
	private String title;
	private String category;
	private float cost;
	
	public Media() {
		nbMedia++;
		this.id = nbMedia;
	}
	
	public Media(String title) {
		nbMedia++;
		this.id = nbMedia;
		this.title = title;
	}
	
	public Media(String title, String category, float cost) {
		nbMedia++;
		this.id = nbMedia;
		this.title = title;
		this.category = category;
		this.cost = cost;
	}
	
	public int getId() {
		return id;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public String getCategory() {
		return category;
	}
	
	public void setCategory(String category) {
		this.category = category;
	}
	
	public float getCost() {
		return cost;
	}
	
	public void setCost(float cost) {
		this.cost = cost;
	}

	@Override
	public boolean equals(Object obj) {
		if(obj == null) return false;
		if(!(obj instanceof Media)) return false;
		Media other = (Media) obj;
		if(this.title == null || other.title == null) return false;
		return this.title.equals(other.title) && this.cost == other.cost;
	}

	@Override
	public int compareTo(Media other) {
		int cmp = this.title.compareTo(other.title);
		if(cmp != 0) return cmp;
		return Float.compare(this.cost, other.cost);
	}
	
	@Override
	public String toString() {
		return "Media [id=" + id + ", title=" + title + ", category=" + category + ", cost=" + cost + "]";
	}
}
