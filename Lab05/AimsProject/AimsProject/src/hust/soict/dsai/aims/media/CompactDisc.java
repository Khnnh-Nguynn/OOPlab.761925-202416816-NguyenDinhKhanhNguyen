package hust.soict.dsai.aims.media;

import java.util.ArrayList;

import hust.soict.dsai.aims.exception.PlayerException;

public class CompactDisc extends Media implements Playable {
	private String artist;
	private ArrayList<Track> tracks = new ArrayList<Track>();
	
	public CompactDisc(String title) {
		super(title);
	}
	
	public CompactDisc(String title, String category, float cost) {
		super(title, category, cost);
	}
	
	public CompactDisc(String title, String category, String artist, float cost) {
		super(title, category, cost);
		this.artist = artist;
	}
	
	public String getArtist() {
		return artist;
	}
	
	public void setArtist(String artist) {
		this.artist = artist;
	}
	
	public ArrayList<Track> getTracks() {
		return tracks;
	}
	
	public void addTrack(Track t) {
		if(!tracks.contains(t)) {
			tracks.add(t);
		}
	}
	
	public void removeTrack(Track t) {
		tracks.remove(t);
	}
	
	public int getLength() {
		int total = 0;
		for(Track t : tracks) {
			total += t.getLength();
		}
		return total;
	}
	
	@Override
	public void play() throws PlayerException {
		if(this.getLength() <= 0) {
			System.err.println("ERROR: CD length is non-positive!");
			throw new PlayerException("ERROR: CD length is non-positive!");
		}
		java.util.Iterator<Track> iter = tracks.iterator();
		Track nextTrack;
		while(iter.hasNext()) {
			nextTrack = (Track) iter.next();
			try {
				nextTrack.play();
			} catch(PlayerException e) {
				throw e;
			}
		}
	}
	
	@Override
	public String toString() {
		return "CD [id=" + getId() + ", title=" + getTitle() + ", category=" + getCategory()
				+ ", artist=" + artist + ", cost=" + getCost() + "]";
	}
}
