package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* renamed from: io.appmetrica.analytics.impl.o4 */
/* loaded from: classes6.dex */
public final class C16472o4 {

    /* renamed from: a */
    public final C16447n4 f48256a;

    /* renamed from: b */
    public volatile C16677w9 f48257b;

    /* renamed from: c */
    public volatile C16677w9 f48258c;

    /* renamed from: d */
    public volatile C16677w9 f48259d;

    /* renamed from: e */
    public volatile Handler f48260e;

    public C16472o4() {
        this(new C16447n4());
    }

    /* renamed from: a */
    public final ICommonExecutor m55175a() {
        if (this.f48258c == null) {
            synchronized (this) {
                try {
                    if (this.f48258c == null) {
                        this.f48256a.getClass();
                        HandlerThreadC15959Ta handlerThreadC15959TaM55542a = C16677w9.m55542a("IAA-CAPT");
                        this.f48258c = new C16677w9(handlerThreadC15959TaM55542a, handlerThreadC15959TaM55542a.getLooper(), new Handler(handlerThreadC15959TaM55542a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f48258c;
    }

    /* renamed from: b */
    public final IHandlerExecutor m55176b() {
        if (this.f48257b == null) {
            synchronized (this) {
                try {
                    if (this.f48257b == null) {
                        this.f48256a.getClass();
                        HandlerThreadC15959Ta handlerThreadC15959TaM55542a = C16677w9.m55542a("IAA-CDE");
                        this.f48257b = new C16677w9(handlerThreadC15959TaM55542a, handlerThreadC15959TaM55542a.getLooper(), new Handler(handlerThreadC15959TaM55542a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f48257b;
    }

    /* renamed from: c */
    public final ICommonExecutor m55177c() {
        if (this.f48259d == null) {
            synchronized (this) {
                try {
                    if (this.f48259d == null) {
                        this.f48256a.getClass();
                        HandlerThreadC15959Ta handlerThreadC15959TaM55542a = C16677w9.m55542a("IAA-CRS");
                        this.f48259d = new C16677w9(handlerThreadC15959TaM55542a, handlerThreadC15959TaM55542a.getLooper(), new Handler(handlerThreadC15959TaM55542a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.f48259d;
    }

    public C16472o4(C16447n4 c16447n4) {
        this.f48256a = c16447n4;
    }
}
