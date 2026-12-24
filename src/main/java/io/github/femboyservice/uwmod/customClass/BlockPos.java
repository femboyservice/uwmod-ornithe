package io.github.femboyservice.uwmod.customClass;

public class BlockPos {
	// vars
	private final double x;
	private final double y;
	private final double z;

	private final int blockX;
	private final int blockY;
	private final int blockZ;

	// methods
	public double getX() {return x;}
	public double getY() {return y;}
	public double getZ() {return z;}

	public int getBlockX() {return blockX;}
	public int getBlockY() {return blockY;}
	public int getBlockZ() {return blockZ;}

	// constructor
	public BlockPos(double x, double y, double z) {
		this.x = x;
		this.y = y;
		this.z = z;

		this.blockX = (int) Math.floor(x);
		this.blockY = (int) Math.floor(y);
		this.blockZ = (int) Math.floor(z);
	}
}
