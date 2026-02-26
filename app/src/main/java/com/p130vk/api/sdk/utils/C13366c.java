package com.p130vk.api.sdk.utils;

import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.vk.api.sdk.utils.c */
/* loaded from: classes5.dex */
public class C13366c {

    /* renamed from: i */
    public static final a f39808i = new a(null);

    /* renamed from: a */
    public final long f39809a;

    /* renamed from: b */
    public final long f39810b;

    /* renamed from: c */
    public final float f39811c;

    /* renamed from: d */
    public final float f39812d;

    /* renamed from: e */
    public final float f39813e;

    /* renamed from: f */
    public final Random f39814f;

    /* renamed from: g */
    public volatile long f39815g;

    /* renamed from: h */
    public volatile int f39816h;

    /* renamed from: com.vk.api.sdk.utils.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C13366c(long j11, long j12, float f11, float f12, float f13) {
        this.f39809a = j11;
        this.f39810b = j12;
        this.f39811c = f11;
        this.f39812d = f12;
        this.f39813e = f13;
        this.f39814f = new Random(System.currentTimeMillis());
        this.f39815g = j11;
    }

    /* renamed from: a */
    public final long m47781a() {
        return this.f39815g;
    }

    /* renamed from: b */
    public final int m47782b() {
        return this.f39816h;
    }

    /* renamed from: c */
    public final void m47783c(float f11) {
        this.f39815g = (long) Math.min(this.f39815g * f11, this.f39810b);
        this.f39815g += m47787g(this.f39815g * this.f39813e);
        this.f39816h++;
    }

    /* renamed from: d */
    public final void m47784d() {
        m47783c(this.f39811c);
    }

    /* renamed from: e */
    public final void m47785e() {
        this.f39815g = this.f39809a;
        this.f39816h = 0;
    }

    /* renamed from: f */
    public final boolean m47786f() {
        return this.f39816h > 0;
    }

    /* renamed from: g */
    public final long m47787g(float f11) {
        return (long) (this.f39814f.nextGaussian() * f11);
    }

    /* renamed from: h */
    public final void m47788h() throws InterruptedException {
        if (m47786f()) {
            Thread.sleep(this.f39815g);
        }
    }

    public /* synthetic */ C13366c(long j11, long j12, float f11, float f12, float f13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? TimeUnit.MILLISECONDS.toMillis(100L) : j11, (i11 & 2) != 0 ? TimeUnit.MINUTES.toMillis(5L) : j12, (i11 & 4) != 0 ? 2.0f : f11, (i11 & 8) != 0 ? 5.0f : f12, (i11 & 16) != 0 ? 0.1f : f13);
    }
}
