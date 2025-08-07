public class Cell {
    private boolean isSnake;
    private boolean isLadder;
    private int finalPosition;

    public Cell(){
        this.finalPosition = 0;
        this.isSnake = false;
        this.isLadder = false;
    }
    

    public boolean IsSnake() {
      return this.isSnake;
    }
    public void setIsSnake(boolean value) {
      this.isSnake = value;
    }

    public boolean IsLadder() {
      return this.isLadder;
    }
    public void setIsLadder(boolean value) {
      this.isLadder = value;
    }

    public int getFinalPosition() {
      return this.finalPosition;
    }
    public void setFinalPosition(int value) {
      this.finalPosition = value;
    }
}
