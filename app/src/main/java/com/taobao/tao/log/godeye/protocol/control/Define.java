package com.taobao.tao.log.godeye.protocol.control;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes5.dex */
public class Define<T> {
    List<Entry<T>> DEFINE = new CopyOnWriteArrayList();

    public static class Entry<T> {
        String opCode;
        T value;

        private Entry(String str, T t11) {
            this.opCode = str;
            this.value = t11;
        }

        public static <T> Entry<T> build(String str, T t11) {
            return new Entry<>(str, t11);
        }

        public String getOpCode() {
            return this.opCode;
        }

        public T getValue() {
            return this.value;
        }
    }

    public Entry<T> getDefine(T t11) {
        for (Entry<T> entry : this.DEFINE) {
            if (entry.getValue().equals(t11)) {
                return entry;
            }
        }
        return null;
    }

    public T getValue(String str) {
        for (Entry<T> entry : this.DEFINE) {
            if (entry.getOpCode().equals(str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public void register(Entry<T> entry) {
        if (entry == null) {
            throw new NullPointerException("entry");
        }
        if (entry.getValue() == null) {
            throw new NullPointerException("value");
        }
        for (Entry<T> entry2 : this.DEFINE) {
            if (entry2.getOpCode().equals(entry.getOpCode())) {
                throw new IllegalArgumentException(String.format("same command exist. OpCode:%s vlaue class:%s", entry.getOpCode(), entry.getValue().getClass()));
            }
            if (entry2.getValue().equals(entry.getValue())) {
                throw new IllegalArgumentException(String.format("same value exist. OpCode:%s vlaue class:%s", entry.getOpCode(), entry.getValue().getClass()));
            }
        }
        this.DEFINE.add(entry);
    }

    public void unRegister(Entry<T> entry) {
        if (entry == null) {
            throw new NullPointerException("entry");
        }
        for (Entry<T> entry2 : this.DEFINE) {
            if (entry == entry2 || entry2.getOpCode().equals(entry.getOpCode())) {
                this.DEFINE.remove(entry2);
            }
        }
    }
}
