package androidx.datastore.preferences.protobuf;

import android.support.v4.media.AbstractC0272a;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.util.Collections;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.o */
/* loaded from: classes3.dex */
public class C1917o {

    /* renamed from: b */
    public static volatile C1917o f6841b;

    /* renamed from: c */
    public static final C1917o f6842c = new C1917o(true);

    /* renamed from: a */
    public final Map f6843a = Collections.EMPTY_MAP;

    /* renamed from: androidx.datastore.preferences.protobuf.o$a */
    public static final class a {

        /* renamed from: a */
        public final Object f6844a;

        /* renamed from: b */
        public final int f6845b;

        public a(Object obj, int i11) {
            this.f6844a = obj;
            this.f6845b = i11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6844a == aVar.f6844a && this.f6845b == aVar.f6845b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f6844a) * 65535) + this.f6845b;
        }
    }

    public C1917o(boolean z11) {
    }

    /* renamed from: b */
    public static C1917o m8951b() {
        C1917o c1917oM8948a;
        if (C1934w0.f6889d) {
            return f6842c;
        }
        C1917o c1917o = f6841b;
        if (c1917o != null) {
            return c1917o;
        }
        synchronized (C1917o.class) {
            try {
                c1917oM8948a = f6841b;
                if (c1917oM8948a == null) {
                    c1917oM8948a = AbstractC1915n.m8948a();
                    f6841b = c1917oM8948a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1917oM8948a;
    }

    /* renamed from: a */
    public GeneratedMessageLite.C1856c m8952a(InterfaceC1914m0 interfaceC1914m0, int i11) {
        AbstractC0272a.m854a(this.f6843a.get(new a(interfaceC1914m0, i11)));
        return null;
    }
}
