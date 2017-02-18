/**
 * 
 */
package org.overchat.overham.modules.resistor;

/**
 * @author duncan.palmer
 *
 */
class ColorCode {

	private int gridSize;
	private Color[] colors;

	private void initGrid(final int gridSize) {
		this.gridSize = gridSize;
		for (int i = 0; i < gridSize; i++) {
			this.colors[i] = Color.BLACK;
		}
	}

	public ColorCode(final int gridSize) {
		this.initGrid(gridSize);
	}

	/**
	 * If the ColorCode current represents bands RED, GOLD, YELLOW
	 * at offsets 0, 1 and 2 in the grid, this method will return
	 * "RGY".
	 */
	public String toString() {
		StringBuilder result = new StringBuilder();
		for (int i = 0; i < this.gridSize; i++) {
			String colorWord = this.colors[i].toString();
			String colorChar = colorWord.substring(0, 1);
			result.append(colorChar);
		}
		return result.toString();
	}

	public void setColor(int gridPos, Color color) {
		if (gridSize > gridPos) {
			this.colors[gridPos] = color;
		} else {
			throw new ArrayIndexOutOfBoundsException(gridPos);
		}
	}

	public Integer bandCount() {
		return new Integer(this.gridSize);
	}
}
