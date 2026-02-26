package com.google.gson.internal.sql;

import com.google.gson.InterfaceC12450p;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import java.sql.Date;
import java.sql.Timestamp;

/* renamed from: com.google.gson.internal.sql.a */
/* loaded from: classes.dex */
public abstract class AbstractC12443a {

    /* renamed from: a */
    public static final boolean f37403a;

    /* renamed from: b */
    public static final DefaultDateTypeAdapter.AbstractC12385b f37404b;

    /* renamed from: c */
    public static final DefaultDateTypeAdapter.AbstractC12385b f37405c;

    /* renamed from: d */
    public static final InterfaceC12450p f37406d;

    /* renamed from: e */
    public static final InterfaceC12450p f37407e;

    /* renamed from: f */
    public static final InterfaceC12450p f37408f;

    /* renamed from: com.google.gson.internal.sql.a$a */
    public class a extends DefaultDateTypeAdapter.AbstractC12385b {
        public a(Class cls) {
            super(cls);
        }

        @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.AbstractC12385b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Date mo44707d(java.util.Date date) {
            return new Date(date.getTime());
        }
    }

    /* renamed from: com.google.gson.internal.sql.a$b */
    public class b extends DefaultDateTypeAdapter.AbstractC12385b {
        public b(Class cls) {
            super(cls);
        }

        @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.AbstractC12385b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Timestamp mo44707d(java.util.Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z11;
        try {
            Class.forName("java.sql.Date");
            z11 = true;
        } catch (ClassNotFoundException unused) {
            z11 = false;
        }
        f37403a = z11;
        if (z11) {
            f37404b = new a(Date.class);
            f37405c = new b(Timestamp.class);
            f37406d = SqlDateTypeAdapter.f37397b;
            f37407e = SqlTimeTypeAdapter.f37399b;
            f37408f = SqlTimestampTypeAdapter.f37401b;
            return;
        }
        f37404b = null;
        f37405c = null;
        f37406d = null;
        f37407e = null;
        f37408f = null;
    }
}
