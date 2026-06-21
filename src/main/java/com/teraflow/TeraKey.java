package com.teraflow;

import org.apache.hadoop.io.WritableComparable;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/**
 * TeraSort专用Key：10字节随机字符串
 */
public class TeraKey implements WritableComparable<TeraKey> {

    private String key;

    public TeraKey() {
        this.key = "";
    }

    public TeraKey(String key) {
        this.key = key;
    }

    // ✅ 新增 set 方法（Mapper 中会用到）
    public void set(String key) {
        this.key = key;
    }

    public String get() {
        return key;
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeUTF(key);
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        this.key = in.readUTF();
    }

    @Override
    public int compareTo(TeraKey o) {
        return this.key.compareTo(o.key);
    }

    @Override
    public String toString() {
        return key;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof TeraKey) {
            return this.key.equals(((TeraKey) obj).key);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return key.hashCode();
    }
}
