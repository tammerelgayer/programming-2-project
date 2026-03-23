package game.engine.cells;
//5.6
import game.engine.monsters.Monster;
public class Cell {
	
	private final String name;
	private Monster monster;
	
	public Cell(String name) {
		this.name=name;
		this.monster=null;
	}
	
	public String getName() {
		return name;
	}
	
	public Monster getMonster() {
		return monster;
	}
	
	public void setMonster(Monster monster) {
		this.monster=monster;
	}

}
