package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;

public class DigitalVideoDisc extends Media implements Playable {
	private String director;
	private int length;
	
	public DigitalVideoDisc(String title) {
		super(title);
	}
	
	public DigitalVideoDisc(String title, String category, float cost) {
		super(title, category, cost);
	}
	
	public DigitalVideoDisc(String title, String category, String director, float cost) {
		super(title, category, cost);
		this.director = director;
	}
	
	public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		super(title, category, cost);
		this.director = director;
		this.length = length;
	}
	
	public String getDirector() {
		return director;
	}
	
	public void setDirector(String director) {
		this.director = director;
	}
	
	public int getLength() {
		return length;
	}
	
	public void setLength(int length) {
		this.length = length;
	}
	
	@Override
	public void play() throws PlayerException {
		if(this.length <= 0) {
			System.err.println("ERROR: DVD Length is non-positive!");
			throw new PlayerException("ERROR: DVD Length is non-positive!");
		}
		System.out.println("Playing DVD: " + this.getTitle());
		System.out.println("DVD length: " + this.length + " minutes");
	}
	
	@Override
	public String toString() {
		return "DVD [id=" + getId() + ", title=" + getTitle() + ", category=" + getCategory()
				+ ", director=" + director + ", length=" + length + ", cost=" + getCost() + "]";
	}
}
