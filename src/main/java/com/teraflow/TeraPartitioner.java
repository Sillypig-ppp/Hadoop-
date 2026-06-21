package com.teraflow;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Partitioner;

/**
 * 自定义分区器：按Key的首字符哈希分配到不同Reducer
 *
 * 生产环境应使用 TotalOrderPartitioner（基于抽样生成边界）
 * 此处为简化版，适合教学演示
 */
public class TeraPartitioner extends Partitioner<TeraKey, Text> {

    @Override
    public int getPartition(TeraKey key, Text value, int numPartitions) {
        // 取Key首字符，映射到0~numPartitions-1
        char firstChar = key.toString().charAt(0);
        return (firstChar % numPartitions + numPartitions) % numPartitions;
    }
}
