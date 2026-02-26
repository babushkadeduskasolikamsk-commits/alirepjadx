package androidx.datastore.core;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.core.z */
/* loaded from: classes.dex */
public final class C1784z implements CoroutineContext.Element {

    /* renamed from: c */
    public static final a f6608c = new a(null);

    /* renamed from: d */
    public static final String f6609d = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* renamed from: a */
    public final C1784z f6610a;

    /* renamed from: b */
    public final DataStoreImpl f6611b;

    /* renamed from: androidx.datastore.core.z$a */
    public static final class a {

        /* renamed from: androidx.datastore.core.z$a$a, reason: collision with other inner class name */
        public static final class C23496a implements CoroutineContext.Key {

            /* renamed from: a */
            public static final C23496a f6612a = new C23496a();
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C1784z(C1784z c1784z, DataStoreImpl instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.f6610a = c1784z;
        this.f6611b = instance;
    }

    /* renamed from: c */
    public final void m8046c(InterfaceC1757f candidate) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        if (this.f6611b == candidate) {
            throw new IllegalStateException(f6609d.toString());
        }
        C1784z c1784z = this.f6610a;
        if (c1784z != null) {
            c1784z.m8046c(candidate);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return CoroutineContext.Element.DefaultImpls.fold(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return a.C23496a.f6612a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return CoroutineContext.Element.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.plus(this, coroutineContext);
    }
}
