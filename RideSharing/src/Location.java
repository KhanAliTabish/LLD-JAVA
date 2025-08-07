public class Location {
    private int lat;
    private int longi;

    public Location(int lat , int longi){
        this.lat = lat;
        this.longi = longi;
    }

    public int getLat() {
      return this.lat;
    }
    public void setLat(int value) {
      this.lat = value;
    }

    public int getLongi() {
      return this.longi;
    }
    public void setLongi(int value) {
      this.longi = value;
    }

    public double getDistance(Location loc){
        return Math.sqrt((Math.pow(this.lat - loc.lat,2)+Math.pow(this.longi - loc.longi,2)));
    }
}
