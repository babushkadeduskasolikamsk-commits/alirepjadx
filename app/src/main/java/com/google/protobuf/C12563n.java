package com.google.protobuf;

import android.support.v4.media.AbstractC0272a;
import com.google.protobuf.GeneratedMessageLite;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.protobuf.n */
/* loaded from: classes5.dex */
public class C12563n {

    /* renamed from: b */
    public static boolean f37668b = true;

    /* renamed from: c */
    public static volatile C12563n f37669c;

    /* renamed from: d */
    public static final C12563n f37670d = new C12563n(true);

    /* renamed from: a */
    public final Map f37671a = Collections.EMPTY_MAP;

    /* renamed from: com.google.protobuf.n$a */
    public static final class a {

        /* renamed from: a */
        public final Object f37672a;

        /* renamed from: b */
        public final int f37673b;

        public a(Object obj, int i11) {
            this.f37672a = obj;
            this.f37673b = i11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f37672a == aVar.f37672a && this.f37673b == aVar.f37673b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f37672a) * 65535) + this.f37673b;
        }
    }

    public C12563n(boolean z11) {
    }

    /* renamed from: b */
    public static C12563n m45576b() {
        C12563n c12563nM45573a;
        if (!f37668b) {
            return f37670d;
        }
        C12563n c12563n = f37669c;
        if (c12563n != null) {
            return c12563n;
        }
        synchronized (C12563n.class) {
            try {
                c12563nM45573a = f37669c;
                if (c12563nM45573a == null) {
                    c12563nM45573a = AbstractC12561m.m45573a();
                    f37669c = c12563nM45573a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c12563nM45573a;
    }

    /* renamed from: a */
    public GeneratedMessageLite.C12506c m45577a(InterfaceC12560l0 interfaceC12560l0, int i11) {
        AbstractC0272a.m854a(this.f37671a.get(new a(interfaceC12560l0, i11)));
        return null;
    }
}
