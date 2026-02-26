package p322j5;

import android.support.v4.media.AbstractC0272a;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j5.a */
/* loaded from: classes3.dex */
public class C17432a {

    /* renamed from: c */
    public static volatile C17432a f50415c;

    /* renamed from: a */
    public Map f50416a = new ConcurrentHashMap();

    /* renamed from: b */
    public C17435d f50417b = new C17435d();

    /* renamed from: a */
    public static C17432a m56961a() {
        if (f50415c == null) {
            synchronized (C17432a.class) {
                try {
                    if (f50415c == null) {
                        f50415c = new C17432a();
                    }
                } finally {
                }
            }
        }
        return f50415c;
    }

    /* renamed from: b */
    public void m56962b(double d11) {
        for (Map.Entry entry : this.f50416a.entrySet()) {
            AbstractC0272a.m854a(entry.getKey());
        }
    }
}
