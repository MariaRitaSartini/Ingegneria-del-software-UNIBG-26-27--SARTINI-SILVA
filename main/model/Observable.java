package model;

public interface Observable {
	
	public void addObserver(Observer o);
	
	public void removeObserver(Observer o);
	
	public void notify(EventoProdotto e);
	
}
