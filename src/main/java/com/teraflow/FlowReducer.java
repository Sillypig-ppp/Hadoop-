package com.teraflow;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

import java.io.IOException;

public class FlowReducer extends Reducer<TeraKey, Text, TeraKey, Text> {

    @Override
    protected void reduce(TeraKey key, Iterable<Text> values, Context context)
            throws IOException, InterruptedException {

        for (Text val : values) {
            context.write(key, val);
        }
    }
}
