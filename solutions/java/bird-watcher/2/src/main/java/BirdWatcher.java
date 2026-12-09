
class BirdWatcher {
    private final int[] birdsPerDay;
    
    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
	return new int[] {0, 2, 5, 3, 7, 8, 4};
     }

    public int getToday() {
	return birdsPerDay[birdsPerDay.length-1];
    }

    public void incrementTodaysCount() {
		birdsPerDay[birdsPerDay.length-1]++;
    }

    public boolean hasDayWithoutBirds() {
	//	boolean hasDayWithoutBirds = false;
		for(int bird: birdsPerDay) {
		  if(bird == 0) {
			  return true;
	//              hasDayWithoutBirds=true;
		  }
		}
		return false;
	//	return hasDayWithoutBirds;
    }

    public int getCountForFirstDays(int numberOfDays) {
		int getCountForFirstDays = 0;
	// 	int caculateDays = (numberOfDays >= birdsPerDay.length) ? (birdsPerDay.length) : (numberOfDays);
		int caculateDays = Math.min(numberOfDays, birdsPerDay.length);
		for(int i=0; i < caculateDays; i++) {
			getCountForFirstDays += birdsPerDay[i];
		}
		return getCountForFirstDays;
    }

    public int getBusyDays() {
		int i = 0;
		for(int bird: birdsPerDay) {
			if(bird > 4) { i++; }
			}
		return i;
		}
}
