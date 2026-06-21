package com.teraflow;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

public class FlowMapper extends Mapper<LongWritable, Text, TeraKey, Text> {

    private TeraKey outKey = new TeraKey();
    private Text outVal = new Text();

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString();
        int tabIndex = line.indexOf('\t');
        if (tabIndex == -1) return;

        String keyPart = line.substring(0, tabIndex);       // 10字节Key
        String valPart = line.substring(tabIndex + 1);       // 90字节Value

        outKey.set(keyPart);
        outVal.set(valPart);

        context.write(outKey, outVal);
    }
}
