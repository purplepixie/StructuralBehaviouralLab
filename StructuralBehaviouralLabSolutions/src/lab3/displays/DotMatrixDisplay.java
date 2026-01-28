package lab3.displays;

public class DotMatrixDisplay {
	
	public void printCharacters(char[][] toDisplay) {
		for(int y=0; y<toDisplay.length; ++y) {
			for (int x=0; x<toDisplay[y].length; ++x) {
				System.out.print(toDisplay[y][x]);
			}
			System.out.print("\n");
		}
	}
}
