package ru.mail.libverify.api;

import java.util.ArrayList;
import ru.mail.libverify.InternalApi;

/* renamed from: ru.mail.libverify.api.j */
/* loaded from: classes6.dex */
public interface InterfaceC21073j {

    @InternalApi
    /* renamed from: ru.mail.libverify.api.j$a */
    public enum a {
        PACKAGE_UPDATED,
        PACKAGE_REMOVED,
        RESTART,
        TIMER,
        SMS_TEMPLATES_CHECK,
        NOTIFICATION_SETTINGS_CHANGE,
        UNKNOWN
    }

    /* renamed from: ru.mail.libverify.api.j$b */
    public static class b {

        /* renamed from: a */
        public final String f62494a;

        /* renamed from: b */
        public final String f62495b;

        /* renamed from: c */
        public final String f62496c;

        /* renamed from: d */
        public final Boolean f62497d;

        /* renamed from: e */
        public final String f62498e;

        /* renamed from: f */
        public final String f62499f;

        /* renamed from: g */
        public final String f62500g;

        /* renamed from: h */
        public final String f62501h;

        /* renamed from: i */
        public final boolean f62502i;

        /* renamed from: j */
        public final boolean f62503j;

        public b(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8, boolean z11, boolean z12) {
            this.f62494a = str2;
            this.f62495b = str4;
            this.f62496c = str6;
            this.f62497d = bool;
            this.f62498e = str3;
            this.f62499f = str;
            this.f62500g = str7;
            this.f62501h = str8;
            this.f62502i = z11;
            this.f62503j = z12;
        }
    }

    /* renamed from: ru.mail.libverify.api.j$c */
    public interface c {
        /* renamed from: b */
        void mo67498b(b bVar);
    }

    /* renamed from: c */
    ArrayList mo67497c();
}
