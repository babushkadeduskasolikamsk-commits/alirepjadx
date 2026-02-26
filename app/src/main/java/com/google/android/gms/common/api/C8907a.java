package com.google.android.gms.common.api;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import b00.InterfaceC3146e;
import b00.InterfaceC3178m;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.internal.InterfaceC8929b;
import d00.AbstractC13880c;
import d00.AbstractC13910m;
import d00.C13883d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: com.google.android.gms.common.api.a */
/* loaded from: classes.dex */
public final class C8907a {

    /* renamed from: a */
    public final a f28144a;

    /* renamed from: b */
    public final g f28145b;

    /* renamed from: c */
    public final String f28146c;

    /* renamed from: com.google.android.gms.common.api.a$a */
    public static abstract class a extends e {
        /* renamed from: c */
        public f mo34019c(Context context, Looper looper, C13883d c13883d, Object obj, InterfaceC3146e interfaceC3146e, InterfaceC3178m interfaceC3178m) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }

        /* renamed from: d */
        public f mo34020d(Context context, Looper looper, C13883d c13883d, Object obj, AbstractC8910d.b bVar, AbstractC8910d.c cVar) {
            return mo34019c(context, looper, c13883d, obj, bVar, cVar);
        }
    }

    /* renamed from: com.google.android.gms.common.api.a$b */
    public interface b {
    }

    /* renamed from: com.google.android.gms.common.api.a$c */
    public static class c {
    }

    /* renamed from: com.google.android.gms.common.api.a$d */
    public interface d {

        /* renamed from: T */
        public static final a f28147T = new a(null);

        /* renamed from: com.google.android.gms.common.api.a$d$a */
        public static final class a implements d {
            public /* synthetic */ a(byte[] bArr) {
            }
        }
    }

    /* renamed from: com.google.android.gms.common.api.a$e */
    public static abstract class e {
        /* renamed from: a */
        public List mo34021a(Object obj) {
            return Collections.EMPTY_LIST;
        }

        /* renamed from: b */
        public int m34022b() {
            return Integer.MAX_VALUE;
        }
    }

    /* renamed from: com.google.android.gms.common.api.a$f */
    public interface f extends b {
        /* renamed from: b */
        boolean m34023b();

        /* renamed from: c */
        boolean mo34024c();

        void disconnect();

        /* renamed from: e */
        void mo34025e(String str);

        /* renamed from: f */
        boolean m34026f();

        /* renamed from: g */
        String m34027g();

        /* renamed from: h */
        void m34028h(AbstractC13880c.e eVar);

        /* renamed from: j */
        boolean m34029j();

        /* renamed from: k */
        boolean mo34030k();

        /* renamed from: l */
        Set mo34031l();

        /* renamed from: m */
        void m34032m(InterfaceC8929b interfaceC8929b, Set set);

        /* renamed from: o */
        void m34033o(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

        /* renamed from: p */
        int mo34034p();

        /* renamed from: q */
        Feature[] m34035q();

        /* renamed from: r */
        String m34036r();

        /* renamed from: s */
        void m34037s(AbstractC13880c.c cVar);

        /* renamed from: t */
        Intent mo34038t();
    }

    /* renamed from: com.google.android.gms.common.api.a$g */
    public static final class g extends c {
    }

    public C8907a(String str, a aVar, g gVar) {
        AbstractC13910m.m49336m(aVar, "Cannot construct an Api with a null ClientBuilder");
        AbstractC13910m.m49336m(gVar, "Cannot construct an Api with a null ClientKey");
        this.f28146c = str;
        this.f28144a = aVar;
        this.f28145b = gVar;
    }

    /* renamed from: a */
    public final e m34015a() {
        return this.f28144a;
    }

    /* renamed from: b */
    public final a m34016b() {
        return this.f28144a;
    }

    /* renamed from: c */
    public final c m34017c() {
        return this.f28145b;
    }

    /* renamed from: d */
    public final String m34018d() {
        return this.f28146c;
    }
}
