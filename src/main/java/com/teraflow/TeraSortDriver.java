package com.teraflow;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

/**
 * 作业驱动：配置全排序的三件套
 */
public class TeraSortDriver {

    public static void main(String[] args) throws Exception {

        Configuration conf = new Configuration();
        conf.set("fs.defaultFS", "hdfs://localhost:9000");

        Job job = Job.getInstance(conf, "TeraFlowSort");

        job.setJarByClass(TeraSortDriver.class);
        job.setMapperClass(FlowMapper.class);
        job.setReducerClass(FlowReducer.class);

        // 输出类型
        job.setOutputKeyClass(TeraKey.class);
        job.setOutputValueClass(Text.class);

        // 🔥 全排序三件套
        job.setPartitionerClass(TeraPartitioner.class);
        job.setGroupingComparatorClass(TeraGroupingComparator.class);

        // Reduce数量：根据数据量调整，此处设为3
        job.setNumReduceTasks(3);

        FileInputFormat.addInputPath(job, new Path("hdfs://localhost:9000" + args[0]));
        FileOutputFormat.setOutputPath(job, new Path("hdfs://localhost:9000" + args[1]));

        System.out.println("========== TeraFlowSort 作业已提交 ==========");
        System.out.println("输入: " + args[0]);
        System.out.println("输出: " + args[1]);
        System.out.println("Reduce数量: 3");
        System.out.println("==========================================");

        boolean success = job.waitForCompletion(true);
        System.exit(success ? 0 : 1);
    }
}
