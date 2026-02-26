package androidx.datastore.core.okio;

import androidx.datastore.core.InterfaceC1765n;
import androidx.datastore.core.InterfaceC1781w;
import androidx.datastore.core.InterfaceC1782x;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19801k;
import okio.C19778c0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class OkioStorage implements InterfaceC1781w {

    /* renamed from: f */
    public static final C1768a f6580f = new C1768a(null);

    /* renamed from: g */
    public static final Set f6581g = new LinkedHashSet();

    /* renamed from: h */
    public static final C1773d f6582h = new C1773d();

    /* renamed from: a */
    public final AbstractC19801k f6583a;

    /* renamed from: b */
    public final InterfaceC1771b f6584b;

    /* renamed from: c */
    public final Function2 f6585c;

    /* renamed from: d */
    public final Function0 f6586d;

    /* renamed from: e */
    public final Lazy f6587e;

    /* renamed from: androidx.datastore.core.okio.OkioStorage$a */
    public static final class C1768a {
        public /* synthetic */ C1768a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Set m8020a() {
            return OkioStorage.f6581g;
        }

        /* renamed from: b */
        public final C1773d m8021b() {
            return OkioStorage.f6582h;
        }

        public C1768a() {
        }
    }

    public OkioStorage(AbstractC19801k fileSystem, InterfaceC1771b serializer, Function2 coordinatorProducer, Function0 producePath) {
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinatorProducer, "coordinatorProducer");
        Intrinsics.checkNotNullParameter(producePath, "producePath");
        this.f6583a = fileSystem;
        this.f6584b = serializer;
        this.f6585c = coordinatorProducer;
        this.f6586d = producePath;
        this.f6587e = LazyKt.lazy(new Function0<C19778c0>() { // from class: androidx.datastore.core.okio.OkioStorage$canonicalPath$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C19778c0 invoke() {
                C19778c0 c19778c0 = (C19778c0) this.this$0.f6586d.invoke();
                boolean zIsAbsolute = c19778c0.isAbsolute();
                OkioStorage okioStorage = this.this$0;
                if (zIsAbsolute) {
                    return c19778c0.m63761k();
                }
                throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + okioStorage.f6586d + ", instead got " + c19778c0).toString());
            }
        });
    }

    @Override // androidx.datastore.core.InterfaceC1781w
    public InterfaceC1782x createConnection() {
        String string = m8019e().toString();
        synchronized (f6582h) {
            Set set = f6581g;
            if (set.contains(string)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + string + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            set.add(string);
        }
        return new OkioStorageConnection(this.f6583a, m8019e(), this.f6584b, (InterfaceC1765n) this.f6585c.invoke(m8019e(), this.f6583a), new Function0<Unit>() { // from class: androidx.datastore.core.okio.OkioStorage.createConnection.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C1768a c1768a = OkioStorage.f6580f;
                C1773d c1773dM8021b = c1768a.m8021b();
                OkioStorage okioStorage = OkioStorage.this;
                synchronized (c1773dM8021b) {
                    c1768a.m8020a().remove(okioStorage.m8019e().toString());
                    Unit unit = Unit.INSTANCE;
                }
            }
        });
    }

    /* renamed from: e */
    public final C19778c0 m8019e() {
        return (C19778c0) this.f6587e.getValue();
    }

    public /* synthetic */ OkioStorage(AbstractC19801k abstractC19801k, InterfaceC1771b interfaceC1771b, Function2 function2, Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC19801k, interfaceC1771b, (i11 & 4) != 0 ? new Function2<C19778c0, AbstractC19801k, InterfaceC1765n>() { // from class: androidx.datastore.core.okio.OkioStorage.1
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final InterfaceC1765n invoke(@NotNull C19778c0 path, @NotNull AbstractC19801k abstractC19801k2) {
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(abstractC19801k2, "<anonymous parameter 1>");
                return AbstractC1772c.m8030a(path);
            }
        } : function2, function0);
    }
}
