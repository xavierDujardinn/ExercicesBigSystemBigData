// cc MaxTemperatureMapper Mapper for maximum temperature example
// vv MaxTemperatureMapper
import java.io.IOException;
import java.util.Locale;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class MaxTemperatureMapper2
  extends Mapper<LongWritable, Text, Text, Text> {

  private static final int MISSING = 9999;
  
  @Override
  public void map(LongWritable key, Text value, Context context)
      throws IOException, InterruptedException {
    
    String line = value.toString();
    
    String[] keys = line.split("\t");

    String[] tokens = keys[1].split(" ");
    
    // Pas vraiment de check possible à cause des valeurs qu'on peut avoir, 
    // faudrait-il peut être vérifier les types des valeurs dans les tokens

      String stationID = keys[0];
      String date = tokens[0];
      // On laisse en string
      String observation = tokens[1];

      Locale aLocale  = new Locale("fr");
      String msgToReducer = String.format(aLocale, "%s %s %s", stationID, date, observation);

      context.write(new Text("TMAX"), new Text(msgToReducer));

  }
}
// ^^ MaxTemperatureMapper
