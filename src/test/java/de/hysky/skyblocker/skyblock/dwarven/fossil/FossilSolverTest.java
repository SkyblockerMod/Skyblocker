package de.hysky.skyblocker.skyblock.dwarven.fossil;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import de.hysky.skyblocker.skyblock.dwarven.fossil.Structures.TileGrid;
import de.hysky.skyblocker.skyblock.dwarven.fossil.Structures.TileState;

import static de.hysky.skyblocker.skyblock.dwarven.fossil.FossilCalculations.POSSIBLE_STATES;
import static de.hysky.skyblocker.skyblock.dwarven.fossil.FossilCalculations.flipGrid;
import static de.hysky.skyblocker.skyblock.dwarven.fossil.FossilCalculations.getFossilChance;
import static de.hysky.skyblocker.skyblock.dwarven.fossil.FossilCalculations.rotateGrid;

public class FossilSolverTest {

	TileGrid dummyContainer() {
		TileState[][] tileStates = new TileState[6][9];
		for (int x = 0; x < 6; x++) {
			for (int y = 0; y < 9; y++) {
				tileStates[x][y] = TileState.UNKNOWN;
			}
		}
		return new TileGrid(tileStates);
	}
	@Test
	public void testPossibleFossils() {
		Assertions.assertEquals(204, POSSIBLE_STATES.size());
	}

	@Test
	void testPartlyFoundFossil() {
		//partial Spine fossil
		TileGrid tileGrid = dummyContainer();
		tileGrid.updateSlot(0, 0, TileState.FOSSIL);
		tileGrid.updateSlot(1, 0, TileState.FOSSIL);
		tileGrid.updateSlot(2, 0, TileState.FOSSIL);
		tileGrid.updateSlot(3, 0, TileState.FOSSIL);
		Assertions.assertEquals(1, getFossilChance(tileGrid, null)[5]);
	}

	@Test
	void testPartlyFoundFossilWithPercentage() {
		//partial Footprint fossil
		TileGrid tileGrid = dummyContainer();
		tileGrid.updateSlot(0, 0, TileState.FOSSIL);
		tileGrid.updateSlot(2, 0, TileState.FOSSIL);
		tileGrid.updateSlot(4, 0, TileState.FOSSIL);
		Assertions.assertEquals(1, getFossilChance(tileGrid, "7.7")[29]);
	}

	@Test
	void testPartlyNoFossilFound() {
		TileGrid tileGrid = dummyContainer();
		tileGrid.updateSlot(6, 1, TileState.EMPTY);
		tileGrid.updateSlot(1, 2, TileState.EMPTY);
		tileGrid.updateSlot(3, 2, TileState.EMPTY);
		tileGrid.updateSlot(4, 2, TileState.EMPTY);
		tileGrid.updateSlot(7, 2, TileState.EMPTY);
		tileGrid.updateSlot(1, 3, TileState.EMPTY);
		tileGrid.updateSlot(2, 3, TileState.EMPTY);
		tileGrid.updateSlot(5, 3, TileState.EMPTY);
		tileGrid.updateSlot(5, 4, TileState.EMPTY);
		Assertions.assertTrue(Double.isNaN(getFossilChance(tileGrid, null)[0]));
	}

	@Test
	void testInvalid() {
		TileGrid tileGrid = dummyContainer();
		tileGrid.updateSlot(0, 0, TileState.FOSSIL);
		tileGrid.updateSlot(8, 0, TileState.FOSSIL);
		Assertions.assertTrue(Double.isNaN(getFossilChance(tileGrid, null)[1]));
	}

	TileGrid createTestRotationGrid(int height, int width) {
		TileState[][] tileStates = new TileState[height][width];
		for (int x = 0; x < height; x++) {
			for (int y = 0; y < width; y++) {
				tileStates[x][y] = TileState.UNKNOWN;
			}
		}
		return new TileGrid(tileStates);
	}

	@Test
	void testRotation90() {
		TileGrid originalGrid = createTestRotationGrid(6, 3);
		originalGrid.updateSlot(0, 0, TileState.FOSSIL);
		TileGrid targetGrid = createTestRotationGrid(3, 6);
		targetGrid.updateSlot(5, 0, TileState.FOSSIL);
		TileGrid rotatedGrid = rotateGrid(originalGrid, 90);
		Assertions.assertEquals(targetGrid, rotatedGrid);
	}

	@Test
	void testRotation180() {
		TileGrid originalGrid = createTestRotationGrid(6, 3);
		originalGrid.updateSlot(0, 0, TileState.FOSSIL);
		TileGrid targetGrid = createTestRotationGrid(6, 3);
		targetGrid.updateSlot(2, 5, TileState.FOSSIL);
		TileGrid rotatedGrid = rotateGrid(originalGrid, 180);
		Assertions.assertEquals(targetGrid, rotatedGrid);
	}

	@Test
	void testRotation270() {
		TileGrid originalGrid = createTestRotationGrid(6, 3);
		originalGrid.updateSlot(0, 0, TileState.FOSSIL);
		TileGrid targetGrid = createTestRotationGrid(3, 6);
		targetGrid.updateSlot(0, 2, TileState.FOSSIL);
		TileGrid rotatedGrid = rotateGrid(originalGrid, 270);
		Assertions.assertEquals(targetGrid, rotatedGrid);
	}

	@Test
	void testFlipped() {
		TileGrid originalGrid = createTestRotationGrid(6, 3);
		originalGrid.updateSlot(0, 0, TileState.FOSSIL);
		TileGrid targetGrid = createTestRotationGrid(6, 3);
		targetGrid.updateSlot(0, 5, TileState.FOSSIL);
		TileGrid flippedGrid = flipGrid(originalGrid);
		Assertions.assertEquals(targetGrid, flippedGrid);
	}
}
