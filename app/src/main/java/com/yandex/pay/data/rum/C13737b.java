package com.yandex.pay.data.rum;

import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r70.AbstractC20680a;

/* renamed from: com.yandex.pay.data.rum.b */
/* loaded from: classes4.dex */
public final class C13737b {

    /* renamed from: h */
    public static final a f40978h = new a(null);

    /* renamed from: a */
    public final String f40979a;

    /* renamed from: b */
    public final String f40980b;

    /* renamed from: c */
    public final String f40981c;

    /* renamed from: d */
    public final String f40982d;

    /* renamed from: e */
    public final String f40983e;

    /* renamed from: f */
    public final RumEnvironment f40984f;

    /* renamed from: g */
    public final String f40985g;

    /* renamed from: com.yandex.pay.data.rum.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C13737b m48859a() {
            return new C13737b("690.32", "pay", "payment", ConstantDeviceInfo.APP_PLATFORM, "ru.pay", AbstractC20680a.m66172c() ? RumEnvironment.PRODUCTION : RumEnvironment.DEVELOPMENT, null);
        }

        public a() {
        }
    }

    public C13737b(String path, String project, String page, String service, String rumId, RumEnvironment environment, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(project, "project");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(rumId, "rumId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.f40979a = path;
        this.f40980b = project;
        this.f40981c = page;
        this.f40982d = service;
        this.f40983e = rumId;
        this.f40984f = environment;
        this.f40985g = str;
    }

    /* renamed from: a */
    public final RumEnvironment m48852a() {
        return this.f40984f;
    }

    /* renamed from: b */
    public final String m48853b() {
        return this.f40981c;
    }

    /* renamed from: c */
    public final String m48854c() {
        return this.f40979a;
    }

    /* renamed from: d */
    public final String m48855d() {
        return this.f40980b;
    }

    /* renamed from: e */
    public final String m48856e() {
        return this.f40983e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13737b)) {
            return false;
        }
        C13737b c13737b = (C13737b) obj;
        return Intrinsics.areEqual(this.f40979a, c13737b.f40979a) && Intrinsics.areEqual(this.f40980b, c13737b.f40980b) && Intrinsics.areEqual(this.f40981c, c13737b.f40981c) && Intrinsics.areEqual(this.f40982d, c13737b.f40982d) && Intrinsics.areEqual(this.f40983e, c13737b.f40983e) && this.f40984f == c13737b.f40984f && Intrinsics.areEqual(this.f40985g, c13737b.f40985g);
    }

    /* renamed from: f */
    public final String m48857f() {
        return this.f40982d;
    }

    /* renamed from: g */
    public final String m48858g() {
        return this.f40985g;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f40979a.hashCode() * 31) + this.f40980b.hashCode()) * 31) + this.f40981c.hashCode()) * 31) + this.f40982d.hashCode()) * 31) + this.f40983e.hashCode()) * 31) + this.f40984f.hashCode()) * 31;
        String str = this.f40985g;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RumReporterConfig(path=" + this.f40979a + ", project=" + this.f40980b + ", page=" + this.f40981c + ", service=" + this.f40982d + ", rumId=" + this.f40983e + ", environment=" + this.f40984f + ", uid=" + this.f40985g + ")";
    }
}
