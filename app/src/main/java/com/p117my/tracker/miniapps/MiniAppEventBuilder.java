package com.p117my.tracker.miniapps;

import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes5.dex */
public abstract class MiniAppEventBuilder {

    /* renamed from: a */
    final int f37854a;

    /* renamed from: b */
    final String f37855b;

    /* renamed from: c */
    final String f37856c;

    /* renamed from: d */
    String f37857d;

    /* renamed from: e */
    String f37858e;

    /* renamed from: f */
    String f37859f;

    /* renamed from: g */
    Map<String, String> f37860g;

    public static final class CloseEventBuilder extends MiniAppEventBuilder {
        public CloseEventBuilder(String str, String str2) {
            super(21, str, str2);
        }
    }

    public static final class CustomEventBuilder extends MiniAppEventBuilder {
        public CustomEventBuilder(String str, String str2, String str3) {
            super(24, str, str2);
            this.f37859f = str3;
        }

        public CustomEventBuilder withCustomUserId(String str) {
            this.f37858e = str;
            return this;
        }

        public CustomEventBuilder withEventParams(Map<String, String> map) {
            this.f37860g = map;
            return this;
        }
    }

    public static final class EventBuilder {

        /* renamed from: a */
        final String f37861a;

        /* renamed from: b */
        final String f37862b;

        public EventBuilder(String str, String str2) {
            this.f37861a = str;
            this.f37862b = str2;
        }

        public CloseEventBuilder closeEvent() {
            return new CloseEventBuilder(this.f37861a, this.f37862b);
        }

        public CustomEventBuilder customEvent(String str) {
            return new CustomEventBuilder(this.f37861a, this.f37862b, str);
        }

        public UserEventBuilder loginEvent() {
            return new UserEventBuilder(22, this.f37861a, this.f37862b);
        }

        public OpenEventBuilder openEvent(String str) {
            return new OpenEventBuilder(this.f37861a, this.f37862b, str);
        }

        public UserEventBuilder registrationEvent() {
            return new UserEventBuilder(23, this.f37861a, this.f37862b);
        }
    }

    public static final class OpenEventBuilder extends MiniAppEventBuilder {
        public OpenEventBuilder(String str, String str2, String str3) {
            super(20, str, str2);
            this.f37857d = str3;
        }
    }

    public static final class UserEventBuilder extends MiniAppEventBuilder {
        public UserEventBuilder(int i11, String str, String str2) {
            super(i11, str, str2);
        }

        public UserEventBuilder withCustomUserId(String str) {
            this.f37858e = str;
            return this;
        }
    }

    public MiniAppEventBuilder(int i11, String str, String str2) {
        this.f37854a = i11;
        this.f37855b = str;
        this.f37856c = str2;
    }

    public static EventBuilder newEventBuilder(String str, String str2) {
        return new EventBuilder(str, str2);
    }

    public final MiniAppEvent build() {
        return new MiniAppEvent(this.f37854a, this.f37855b, this.f37856c, this.f37857d, this.f37858e, this.f37859f, this.f37860g == null ? null : new TreeMap(this.f37860g));
    }
}
