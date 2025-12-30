package OopFundamentals;

public class MobVol {
	private int vol;
	void setVol(int vol) {
		if(vol >= 0 && vol <= 100) {
			this.vol = vol;
		}else {
			System.out.println("Invalid");
		}
	}
	int getVol() {
		return vol;
	}
}
