/**
 * 
 */
package org.overchat.overham.modules.resistor;

import java.util.ArrayList;
import java.util.List;

/**
 * @author duncan.palmer
 *
 */
public class ColorCode {

	private List<Color> colors;

	private void initGrid(final int gridSize) {
		this.colors = new ArrayList<Color>();
		for (int i = 0; i < gridSize; i++) {
			this.colors.add(Color.BLACK);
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
		for (int i = 0; i < this.colors.size(); i++) {
			String colorWord = this.colors.get(i).toString();
			String colorChar = colorWord.substring(0, 1);
			result.append(colorChar);
		}
		return result.toString();
	}

	public void setColor(final int gridPos, final Color color) {
		if (this.colors.size() > gridPos) {
			this.colors.set(gridPos, color);
		} else {
			throw new ArrayIndexOutOfBoundsException(gridPos);
		}
	}

	public Integer bandCount() {
		return new Integer(this.colors.size());
	}

	public Color getColor(final int gridPos) {
		if (this.colors.size() > gridPos) {
			return this.colors.get(gridPos);
		} else {
			throw new ArrayIndexOutOfBoundsException(gridPos);
		}
	}

	@Override
	public boolean equals(final Object other) {
		if (other == this) return true;
		if (!(other instanceof ColorCode)) {
			return false;
		}

		final ColorCode that = (ColorCode) other;
		return that.colors.equals(this.colors);
	}

	@Override
	public int hashCode() {
		return this.colors.hashCode();
	}
}
