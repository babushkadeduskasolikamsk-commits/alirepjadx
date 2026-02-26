package androidx.room.coroutines;

import java.util.Iterator;
import kotlin.ExceptionsKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;

/* renamed from: androidx.room.coroutines.h */
/* loaded from: classes3.dex */
public final class C2661h implements InterfaceC3283b, InterfaceC18492a {

    /* renamed from: a */
    public final InterfaceC3283b f9746a;

    /* renamed from: b */
    public final InterfaceC18492a f9747b;

    /* renamed from: c */
    public CoroutineContext f9748c;

    /* renamed from: d */
    public Throwable f9749d;

    public C2661h(InterfaceC3283b delegate, InterfaceC18492a lock) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.f9746a = delegate;
        this.f9747b = lock;
    }

    /* renamed from: a */
    public final void m12820a(StringBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.f9748c == null && this.f9749d == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
            return;
        }
        builder.append("\t\tStatus: Acquired connection");
        builder.append('\n');
        CoroutineContext coroutineContext = this.f9748c;
        if (coroutineContext != null) {
            builder.append("\t\tCoroutine: " + coroutineContext);
            builder.append('\n');
        }
        Throwable th2 = this.f9749d;
        if (th2 != null) {
            builder.append("\t\tAcquired:");
            builder.append('\n');
            Iterator it = CollectionsKt.drop(StringsKt.lines(ExceptionsKt.stackTraceToString(th2)), 1).iterator();
            while (it.hasNext()) {
                builder.append("\t\t" + ((String) it.next()));
                builder.append('\n');
            }
        }
    }

    /* renamed from: b */
    public final C2661h m12821b(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9748c = context;
        this.f9749d = new Throwable();
        return this;
    }

    @Override // p032b4.InterfaceC3283b
    /* renamed from: b2 */
    public InterfaceC3286e mo12822b2(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        return this.f9746a.mo12822b2(sql);
    }

    @Override // kotlinx.coroutines.sync.InterfaceC18492a
    /* renamed from: c */
    public boolean mo12823c(Object obj) {
        return this.f9747b.mo12823c(obj);
    }

    @Override // p032b4.InterfaceC3283b, java.lang.AutoCloseable
    public void close() {
        this.f9746a.close();
    }

    @Override // kotlinx.coroutines.sync.InterfaceC18492a
    /* renamed from: e */
    public boolean mo12824e() {
        return this.f9747b.mo12824e();
    }

    @Override // kotlinx.coroutines.sync.InterfaceC18492a
    /* renamed from: g */
    public Object mo12825g(Object obj, Continuation continuation) {
        return this.f9747b.mo12825g(obj, continuation);
    }

    @Override // kotlinx.coroutines.sync.InterfaceC18492a
    /* renamed from: h */
    public void mo12826h(Object obj) {
        this.f9747b.mo12826h(obj);
    }

    /* renamed from: i */
    public final C2661h m12827i() {
        this.f9748c = null;
        this.f9749d = null;
        return this;
    }

    public String toString() {
        return this.f9746a.toString();
    }

    public /* synthetic */ C2661h(InterfaceC3283b interfaceC3283b, InterfaceC18492a interfaceC18492a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3283b, (i11 & 2) != 0 ? MutexKt.m59323b(false, 1, null) : interfaceC18492a);
    }
}
