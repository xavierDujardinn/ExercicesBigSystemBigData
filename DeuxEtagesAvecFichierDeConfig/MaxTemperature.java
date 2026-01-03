// cc MaxTemperature Application to find the maximum temperature in the weather dataset
// vv MaxTemperature
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.conf.Configured;
import org.apache.hadoop.util.Tool;
import org.apache.hadoop.util.ToolRunner;

public class MaxTemperature extends Configured implements Tool {

  @Override
  public int run(String[] args) throws Exception {
    if (args.length != 3) {
      System.err.printf("Usage: MaxTemperature <input path> <temporary path> <output path>",
                         getClass().getSimpleName());
      ToolRunner.printGenericCommandUsage(System.err);
      return -1;
    }
    
    getConf().set("mapreduce.output.textoutputformat.separator",";");

    Job job1 = new Job(getConf());
    job1.setJarByClass(getClass());
    job1.setJobName("Max temperature - 1er étage");

    FileInputFormat.addInputPath(job1, new Path(args[0]));
    FileOutputFormat.setOutputPath(job1, new Path(args[1]));
    
    job1.setMapperClass(MaxTemperatureMapper.class);
    job1.setReducerClass(MaxTemperatureReducer.class);

    job1.setOutputKeyClass(Text.class);
    job1.setOutputValueClass(Text.class);

    job1.waitForCompletion(true);

    Job job2 = new Job(getConf());
    job2.setJarByClass(getClass());
    job2.setJobName("Max temperature - 2nd étage");

    FileInputFormat.addInputPath(job2, new Path(args[1]));
    FileOutputFormat.setOutputPath(job2, new Path(args[2]));
    
    job2.setMapperClass(MaxTemperatureMapper2.class);
    job2.setReducerClass(MaxTemperatureReducer2.class);

    job2.setOutputKeyClass(Text.class);
    job2.setOutputValueClass(Text.class);

    return job2.waitForCompletion(true) ? 0:1;
  }

  public static void main(String[] args) throws Exception {
    int exitCode = ToolRunner.run(new MaxTemperature(), args);
    System.exit(exitCode);
  }
}
// ^^ MaxTemperature
