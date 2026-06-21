package com.teraflow;

import org.apache.hadoop.io.WritableComparable;
import org.apache.hadoop.io.WritableComparator;

/**
 * 分组比较器：决定哪些Key进入同一个Reduce
 * 必须与Key的compareTo逻辑一致，才能保证同一分区内有序
 */
public class TeraGroupingComparator extends WritableComparator {

    protected TeraGroupingComparator() {
        super(TeraKey.class, true);
    }

    @Override
    public int compare(WritableComparable w1, WritableComparable w2) {
        TeraKey k1 = (TeraKey) w1;
        TeraKey k2 = (TeraKey) w2;
        return k1.compareTo(k2);  // 与TeraKey.compareTo完全一致
    }
}
