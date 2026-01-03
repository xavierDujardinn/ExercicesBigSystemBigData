import org.apache.hadoop.io.Writable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class MeteoDataWritable implements Writable {
    private String stationID;
    private int date;
    private float temperature;

    public MeteoDataWritable() {}

    public MeteoDataWritable(String stationID, int date, float temperature) {
        this.stationID = stationID;
        this.date = date;
        this.temperature = temperature;
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeUTF(stationID);
        out.writeInt(date);
        out.writeFloat(temperature);
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        stationID = in.readUTF();
        date = in.readInt();
        temperature = in.readFloat();
    }

    public String getStationID() { return stationID; }
    public int getDate() { return date; }
    public float getTemperature() { return temperature; }

    @Override
    public String toString() {
        return String.format("%d %.1f", date, temperature);
    }
}