// cc MaxTemperature Application to find the maximum temperature in the weather dataset
// vv MaxTemperature
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class MaxTemperature {

  public static void main(String[] args) throws Exception {
    if (args.length != 3) {
      System.err.println("Usage: MaxTemperature <input path> <first stage output path> <second stage output path>");
      System.exit(-1);
    }
    
    Job job1 = new Job();
    job1.setJarByClass(MaxTemperature.class);
    job1.setJobName("Max temperature - 1er étage");

    FileInputFormat.addInputPath(job1, new Path(args[0]));
    FileOutputFormat.setOutputPath(job1, new Path(args[1]));
    
    job1.setMapperClass(MaxTemperatureMapper.class);
    job1.setReducerClass(MaxTemperatureReducer.class);

    job1.setOutputKeyClass(Text.class);
    job1.setOutputValueClass(Text.class);

    job1.waitForCompletion(true);

    Job job2 = new Job();
    job2.setJarByClass(MaxTemperature.class);
    job2.setJobName("Max temperature - 2nd étage");

    FileInputFormat.addInputPath(job2, new Path(args[1]));
    FileOutputFormat.setOutputPath(job2, new Path(args[2]));
    
    job2.setMapperClass(MaxTemperatureMapper2.class);
    job2.setReducerClass(MaxTemperatureReducer2.class);

    job2.setOutputKeyClass(Text.class);
    job2.setOutputValueClass(Text.class);
    
    job2.waitForCompletion(true);

    System.exit(job2.waitForCompletion(true) ? 0 : 1);
  }
}
// ^^ MaxTemperature
