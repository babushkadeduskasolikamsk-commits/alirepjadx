package com.alibaba.appmonitor.event;

import p326j9.AbstractC17461k;
import p489p9.AbstractC20108c;
import p489p9.AbstractC20109d;
import p489p9.AbstractC20110e;

/* loaded from: classes4.dex */
public enum EventType {
    ALARM(65501, 30, "alarmData", 1000, "ap_alarm", AbstractC20108c.class),
    COUNTER(65502, 30, "counterData", 1000, "ap_counter", AbstractC20109d.class),
    STAT(65503, 30, "statData", 1000, "ap_stat", AbstractC20110e.class);

    static String TAG = "EventType";
    private String aggregateEventArgsKey;
    private Class cls;
    private int defaultSampling;
    private int eventId;
    private String namespce;
    private int triggerCount;
    private int foregroundStatisticsInterval = 25;
    private int backgroundStatisticsInterval = 300;
    private boolean open = true;

    EventType(int i11, int i12, String str, int i13, String str2, Class cls) {
        this.eventId = i11;
        this.triggerCount = i12;
        this.aggregateEventArgsKey = str;
        this.defaultSampling = i13;
        this.namespce = str2;
        this.cls = cls;
    }

    public static EventType getEventType(int i11) {
        for (EventType eventType : values()) {
            if (eventType != null && eventType.getEventId() == i11) {
                return eventType;
            }
        }
        return null;
    }

    public static EventType getEventTypeByNameSpace(String str) {
        if (str == null) {
            return null;
        }
        for (EventType eventType : values()) {
            if (eventType != null && str.equalsIgnoreCase(eventType.getNameSpace())) {
                return eventType;
            }
        }
        return null;
    }

    private String getNameSpace() {
        return this.namespce;
    }

    public String getAggregateEventArgsKey() {
        return this.aggregateEventArgsKey;
    }

    public int getBackgroundStatisticsInterval() {
        return this.backgroundStatisticsInterval;
    }

    public Class getCls() {
        return this.cls;
    }

    public int getDefaultSampling() {
        return this.defaultSampling;
    }

    public int getEventId() {
        return this.eventId;
    }

    public int getForegroundStatisticsInterval() {
        return this.foregroundStatisticsInterval;
    }

    public int getTriggerCount() {
        return this.triggerCount;
    }

    public boolean isOpen() {
        return this.open;
    }

    public void setDefaultSampling(int i11) {
        this.defaultSampling = i11;
    }

    public void setOpen(boolean z11) {
        this.open = z11;
    }

    public void setStatisticsInterval(int i11) {
        this.foregroundStatisticsInterval = i11;
    }

    @Deprecated
    public void setTriggerCount(int i11) {
        AbstractC17461k.m57049f(TAG, "[setTriggerCount]", this.aggregateEventArgsKey, i11 + "");
        this.triggerCount = i11;
    }
}
