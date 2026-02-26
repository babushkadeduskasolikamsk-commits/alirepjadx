package p179e6;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p616t5.InterfaceC21767m;

/* renamed from: e6.c */
/* loaded from: classes3.dex */
public class FutureC14166c implements Future {

    /* renamed from: a */
    public C14171h f41864a;

    /* renamed from: b */
    public boolean f41865b;

    public FutureC14166c(C14171h c14171h) {
        this.f41864a = c14171h;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC21767m get() {
        throw new RuntimeException("NOT SUPPORT!");
    }

    @Override // java.util.concurrent.Future
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC21767m get(long j11, TimeUnit timeUnit) {
        throw new RuntimeException("NOT SUPPORT!");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        if (!this.f41865b) {
            this.f41864a.m50122b();
            this.f41865b = true;
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f41865b;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        throw new RuntimeException("NOT SUPPORT!");
    }
}
