package com.google.android.datatransport.runtime.backends;

/* loaded from: classes.dex */
public abstract class BackendResponse {

    public enum Status {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    /* renamed from: a */
    public static BackendResponse m33592a() {
        return new C8879a(Status.FATAL_ERROR, -1L);
    }

    /* renamed from: d */
    public static BackendResponse m33593d() {
        return new C8879a(Status.INVALID_PAYLOAD, -1L);
    }

    /* renamed from: e */
    public static BackendResponse m33594e(long j11) {
        return new C8879a(Status.OK, j11);
    }

    /* renamed from: f */
    public static BackendResponse m33595f() {
        return new C8879a(Status.TRANSIENT_ERROR, -1L);
    }

    /* renamed from: b */
    public abstract long mo33596b();

    /* renamed from: c */
    public abstract Status mo33597c();
}
