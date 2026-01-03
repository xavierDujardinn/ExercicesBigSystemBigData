// cc MaxTemperatureReducer Reducer for maximum temperature example
// vv MaxTemperatureReducer
import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.FloatWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class MaxTemperatureReducer
  extends Reducer<Text, Text, Text, Text> {
  
  @Override
  public void reduce(Text key, Iterable<Text> values,
      Context context)
      throws IOException, InterruptedException {
    
    float maxValue = Float.MIN_VALUE;
    int maxDate = Integer.MIN_VALUE;
    
    for (Text value : values) {
      String[] tokens = value.toString().split(" ");

      int date = Integer.parseInt(tokens[0]);
      float temperature = Float.parseFloat(tokens[1]);
	  
      if(temperature > maxValue) {
        maxValue = temperature;
        maxDate = date;
      }
    }
    String msgToOutput = String.format("%d %f", maxDate, maxValue); 
    context.write(key, new Text(msgToOutput));
  }
}
// ^^ MaxTemperatureReducer
