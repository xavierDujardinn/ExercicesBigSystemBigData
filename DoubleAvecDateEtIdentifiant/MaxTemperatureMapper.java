// cc MaxTemperatureMapper Mapper for maximum temperature example
// vv MaxTemperatureMapper
import java.io.IOException;
import java.util.Locale;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class MaxTemperatureMapper
  extends Mapper<LongWritable, Text, Text, Text> {

  private static final int MISSING = 9999;
  
  @Override
  public void map(LongWritable key, Text value, Context context)
      throws IOException, InterruptedException {
    
    String line = value.toString();
    
    String[] tokens = line.split(",");
    
    if ((tokens[2].equals("TMAX")) && (tokens[5].equals(""))){
      String stationID = tokens[0];
      String date = tokens[1];
      int observation = Integer.parseInt(tokens[3]);
      float observationF = observation/10.0f;

      Locale aLocale  = new Locale("fr");
      String tmp = String.format(aLocale, "%s %s %f", stationID, date, observationF);
      String msgToReducer = tmp.replace(",", ".");

      context.write(new Text("TMAX"), new Text(msgToReducer));
    }
  }
}
// ^^ MaxTemperatureMapper
