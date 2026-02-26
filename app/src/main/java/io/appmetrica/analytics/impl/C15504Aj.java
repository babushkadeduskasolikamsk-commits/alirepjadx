package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* renamed from: io.appmetrica.analytics.impl.Aj */
/* loaded from: classes6.dex */
public final class C15504Aj {

    /* renamed from: a */
    public final C16762zj f45885a;

    /* renamed from: b */
    public volatile C16677w9 f45886b;

    /* renamed from: c */
    public volatile C16677w9 f45887c;

    /* renamed from: d */
    public volatile C16677w9 f45888d;

    /* renamed from: e */
    public volatile C16677w9 f45889e;

    /* renamed from: f */
    public volatile C16677w9 f45890f;

    /* renamed from: g */
    public volatile C16677w9 f45891g;

    /* renamed from: h */
    public volatile ExecutorC16737yj f45892h;

    public C15504Aj() {
        this(new C16762zj());
    }

    /* renamed from: a */
    public final IHandlerExecutor m53641a() {
        if (this.f45891g == null) {
            synchronized (this) {
                try {
                    if (this.f45891g == null) {
                        this.f45885a.getClass();
                        HandlerThreadC15959Ta handlerThreadC15959TaM55542a = C16677w9.m55542a("IAA-SDE");
                        this.f45891g = new C16677w9(handlerThreadC15959TaM55542a, handlerThreadC15959TaM55542a.getLooper(), new Handler(handlerThreadC15959TaM55542a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f45891g;
    }

    /* renamed from: b */
    public final IHandlerExecutor m53642b() {
        if (this.f45886b == null) {
            synchronized (this) {
                try {
                    if (this.f45886b == null) {
                        this.f45885a.getClass();
                        HandlerThreadC15959Ta handlerThreadC15959TaM55542a = C16677w9.m55542a("IAA-SC");
                        this.f45886b = new C16677w9(handlerThreadC15959TaM55542a, handlerThreadC15959TaM55542a.getLooper(), new Handler(handlerThreadC15959TaM55542a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f45886b;
    }

    /* renamed from: c */
    public final IHandlerExecutor m53643c() {
        if (this.f45888d == null) {
            synchronized (this) {
                try {
                    if (this.f45888d == null) {
                        this.f45885a.getClass();
                        HandlerThreadC15959Ta handlerThreadC15959TaM55542a = C16677w9.m55542a("IAA-SMH-1");
                        this.f45888d = new C16677w9(handlerThreadC15959TaM55542a, handlerThreadC15959TaM55542a.getLooper(), new Handler(handlerThreadC15959TaM55542a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f45888d;
    }

    /* renamed from: d */
    public final IHandlerExecutor m53644d() {
        if (this.f45889e == null) {
            synchronized (this) {
                try {
                    if (this.f45889e == null) {
                        this.f45885a.getClass();
                        HandlerThreadC15959Ta handlerThreadC15959TaM55542a = C16677w9.m55542a("IAA-SNTPE");
                        this.f45889e = new C16677w9(handlerThreadC15959TaM55542a, handlerThreadC15959TaM55542a.getLooper(), new Handler(handlerThreadC15959TaM55542a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f45889e;
    }

    /* renamed from: e */
    public final IHandlerExecutor m53645e() {
        if (this.f45887c == null) {
            synchronized (this) {
                try {
                    if (this.f45887c == null) {
                        this.f45885a.getClass();
                        HandlerThreadC15959Ta handlerThreadC15959TaM55542a = C16677w9.m55542a("IAA-STE");
                        this.f45887c = new C16677w9(handlerThreadC15959TaM55542a, handlerThreadC15959TaM55542a.getLooper(), new Handler(handlerThreadC15959TaM55542a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f45887c;
    }

    /* renamed from: f */
    public final Executor m53646f() {
        if (this.f45892h == null) {
            synchronized (this) {
                try {
                    if (this.f45892h == null) {
                        this.f45885a.getClass();
                        this.f45892h = new ExecutorC16737yj(new Handler(Looper.getMainLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f45892h;
    }

    public C15504Aj(C16762zj c16762zj) {
        new HashMap();
        this.f45885a = c16762zj;
    }
}
