package com.taobao.tao.log;

import com.taobao.accs.flowcontrol.FlowControl;

/* loaded from: classes.dex */
public enum LogLevel {
    ALL(FlowControl.SERVICE_ALL, 0),
    V("V", 0),
    D("D", 1),
    I("I", 2),
    W("W", 3),
    E("E", 4),
    F("F", 5),
    N("N", 6),
    L("L", 6);

    private int index;
    private String name;

    LogLevel(String str, int i11) {
        this.name = str;
        this.index = i11;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public static String getName(int i11) {
        for (LogLevel logLevel : values()) {
            if (logLevel.getIndex() == i11) {
                return logLevel.name;
            }
        }
        return null;
    }
}
