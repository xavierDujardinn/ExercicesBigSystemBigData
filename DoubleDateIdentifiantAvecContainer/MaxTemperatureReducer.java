// cc MaxTemperatureReducer Reducer for maximum temperature example
// vv MaxTemperatureReducer
import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.FloatWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class MaxTemperatureReducer
  extends Reducer<Text, MeteoDataWritable, Text, Text> {
  
  @Override
  public void reduce(Text key, Iterable<MeteoDataWritable> values, Context context)
      throws IOException, InterruptedException {
    
    float maxValue = Float.MIN_VALUE;
    int maxDate = 0;
    String maxStationId = "";
    
    for (MeteoDataWritable val : values) {
        if (val.getTemperature() > maxValue) {
            maxValue = val.getTemperature();
            maxDate = val.getDate();
            maxStationId = val.getStationID();
        }
    }
    
    context.write(new Text(maxStationId), new Text(maxDate + " " + maxValue));
  }
}
