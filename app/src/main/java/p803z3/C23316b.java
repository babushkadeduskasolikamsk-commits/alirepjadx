package p803z3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: z3.b */
/* loaded from: classes3.dex */
public final class C23316b {

    /* renamed from: c */
    public static final a f69395c = new a(null);

    /* renamed from: d */
    public static final Map f69396d = new LinkedHashMap();

    /* renamed from: a */
    public final ReentrantLock f69397a;

    /* renamed from: b */
    public final C23317c f69398b;

    /* renamed from: z3.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final C23317c m73772c(String str) {
            return new C23317c(str);
        }

        /* renamed from: d */
        public final ReentrantLock m73773d(String str) {
            ReentrantLock reentrantLock;
            synchronized (this) {
                try {
                    Map map = C23316b.f69396d;
                    Object reentrantLock2 = map.get(str);
                    if (reentrantLock2 == null) {
                        reentrantLock2 = new ReentrantLock();
                        map.put(str, reentrantLock2);
                    }
                    reentrantLock = (ReentrantLock) reentrantLock2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return reentrantLock;
        }

        public a() {
        }
    }

    public C23316b(String filename, boolean z11) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        a aVar = f69395c;
        this.f69397a = aVar.m73773d(filename);
        this.f69398b = z11 ? aVar.m73772c(filename) : null;
    }

    /* renamed from: b */
    public final Object m73769b(Function0 onLocked, Function1 onLockError) {
        Intrinsics.checkNotNullParameter(onLocked, "onLocked");
        Intrinsics.checkNotNullParameter(onLockError, "onLockError");
        this.f69397a.lock();
        boolean z11 = false;
        try {
            C23317c c23317c = this.f69398b;
            if (c23317c != null) {
                c23317c.m73774a();
            }
            z11 = true;
            try {
                Object objInvoke = onLocked.invoke();
                this.f69397a.unlock();
                return objInvoke;
            } finally {
                C23317c c23317c2 = this.f69398b;
                if (c23317c2 != null) {
                    c23317c2.m73775b();
                }
            }
        } catch (Throwable th2) {
            try {
                if (z11) {
                    throw th2;
                }
                onLockError.invoke(th2);
                throw new KotlinNothingValueException();
            } catch (Throwable th3) {
                this.f69397a.unlock();
                throw th3;
            }
        }
    }
}
