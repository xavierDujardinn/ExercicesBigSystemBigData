// cc MaxTemperatureMapper Mapper for maximum temperature example
// vv MaxTemperatureMapper
import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class MaxTemperatureMapper
  extends Mapper<LongWritable, Text, Text, IntWritable> {

  private static final int MISSING = 9999;
  
  @Override
  public void map(LongWritable key, Text value, Context context)
      throws IOException, InterruptedException {
    
    String line = value.toString();
    
    String[] tokens = line.split(",");
    
    if ((tokens[2].equals("TMAX")) && (tokens[5].equals(""))){
      int observation = Integer.parseInt(tokens[3]);
      context.write(new Text("TMAX"), new IntWritable(observation));
    }
  }
}
// ^^ MaxTemperatureMapper
