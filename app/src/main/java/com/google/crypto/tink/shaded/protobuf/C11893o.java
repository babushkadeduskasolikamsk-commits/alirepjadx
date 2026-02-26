package com.google.crypto.tink.shaded.protobuf;

import android.support.v4.media.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.crypto.tink.shaded.protobuf.o */
/* loaded from: classes.dex */
public class C11893o {

    /* renamed from: b */
    public static boolean f35993b = true;

    /* renamed from: c */
    public static volatile C11893o f35994c;

    /* renamed from: d */
    public static final C11893o f35995d = new C11893o(true);

    /* renamed from: a */
    public final Map f35996a = Collections.EMPTY_MAP;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.o$a */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a */
        public final Object f35997a;

        /* renamed from: b */
        public final int f35998b;

        public a(Object obj, int i11) {
            this.f35997a = obj;
            this.f35998b = i11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f35997a == aVar.f35997a && this.f35998b == aVar.f35998b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f35997a) * 65535) + this.f35998b;
        }
    }

    public C11893o(boolean z11) {
    }

    /* renamed from: b */
    public static C11893o m42790b() {
        C11893o c11893oM42782a;
        C11893o c11893o = f35994c;
        if (c11893o != null) {
            return c11893o;
        }
        synchronized (C11893o.class) {
            try {
                c11893oM42782a = f35994c;
                if (c11893oM42782a == null) {
                    c11893oM42782a = f35993b ? AbstractC11891n.m42782a() : f35995d;
                    f35994c = c11893oM42782a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c11893oM42782a;
    }

    /* renamed from: a */
    public GeneratedMessageLite.C11836c m42791a(InterfaceC11884j0 interfaceC11884j0, int i11) {
        AbstractC0272a.m854a(this.f35996a.get(new a(interfaceC11884j0, i11)));
        return null;
    }
}
