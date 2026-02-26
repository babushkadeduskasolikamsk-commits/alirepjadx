package com.aliexpress.service.eventcenter;

import java.io.Serializable;

/* loaded from: classes.dex */
public class EventType implements Serializable {

    /* renamed from: id */
    public int f25160id;
    public String name;
    public ThreadMode type = ThreadMode.MainThread;

    public enum ThreadMode {
        MainThread,
        Async
    }

    public static EventType build(String str, int i11, ThreadMode threadMode) {
        EventType eventType = new EventType();
        eventType.name = str;
        eventType.f25160id = i11;
        eventType.type = threadMode;
        return eventType;
    }

    public String asKey() {
        return "Name:" + this.name + " Id:" + this.f25160id;
    }

    public boolean equals(Object obj) {
        EventType eventType;
        String str;
        return obj != null && (obj instanceof EventType) && (str = (eventType = (EventType) obj).name) != null && str.equals(this.name) && eventType.f25160id == this.f25160id;
    }

    public String toString() {
        return "Name:" + this.name + " Id:" + this.f25160id + " Type:" + this.type;
    }

    public static EventType build(String str, int i11) {
        EventType eventType = new EventType();
        eventType.name = str;
        eventType.f25160id = i11;
        eventType.type = ThreadMode.MainThread;
        return eventType;
    }
}
