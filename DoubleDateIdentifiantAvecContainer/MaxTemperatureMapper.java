// cc MaxTemperatureMapper Mapper for maximum temperature example
// vv MaxTemperatureMapper
import java.io.IOException;
import java.util.Locale;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class MaxTemperatureMapper
  extends Mapper<LongWritable, Text, Text, MeteoDataWritable> {

  @Override
  public void map(LongWritable key, Text value, Context context)
      throws IOException, InterruptedException {
    
    String[] tokens = value.toString().split(",");
    
    if (tokens.length >= 6 && tokens[2].equals("TMAX") && tokens[5].equals("")) {
        String stationID = tokens[0];
        int date = Integer.parseInt(tokens[1]);
        float temp = Integer.parseInt(tokens[3]) / 10.0f;

        context.write(new Text("TMAX"), new MeteoDataWritable(stationID, date, temp));
    }
  }
}
