/*
 * OverHam; An object-orientated ham radio math and tool library
 * Copyright (c) 2015-2017, Duncan Ross Palmer (2E0EOL),
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *     * Redistributions of source code must retain the above copyright notice,
 *       this list of conditions and the following disclaimer.
 *
 *     * Redistributions in binary form must reproduce the above copyright
 *       notice, this list of conditions and the following disclaimer in the
 *       documentation and/or other materials provided with the distribution.
 *
 *     * Neither the name of the Daybo Logic nor the names of its contributors
 *       may be used to endorse or promote products derived from this software
 *       without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 */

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
