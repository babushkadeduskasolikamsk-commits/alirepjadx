package androidx.datastore.core;

import android.os.FileObserver;
import androidx.datastore.core.MulticastFileObserver;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18193b1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes.dex */
public final class MulticastFileObserver extends FileObserver {

    /* renamed from: c */
    public static final Companion f6552c = new Companion(null);

    /* renamed from: d */
    public static final Object f6553d = new Object();

    /* renamed from: e */
    public static final Map f6554e = new LinkedHashMap();

    /* renamed from: a */
    public final String f6555a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f6556b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: f */
        public static final void m7979f(String str, Function1 observer) {
            Intrinsics.checkNotNullParameter(observer, "$observer");
            synchronized (MulticastFileObserver.f6553d) {
                try {
                    Companion companion = MulticastFileObserver.f6552c;
                    MulticastFileObserver multicastFileObserver = (MulticastFileObserver) companion.m7980c().get(str);
                    if (multicastFileObserver != null) {
                        multicastFileObserver.f6556b.remove(observer);
                        if (multicastFileObserver.f6556b.isEmpty()) {
                            companion.m7980c().remove(str);
                            multicastFileObserver.stopWatching();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: c */
        public final Map m7980c() {
            return MulticastFileObserver.f6554e;
        }

        /* renamed from: d */
        public final InterfaceC18193b1 m7981d(File file, final Function1 function1) {
            final String key = file.getCanonicalFile().getPath();
            synchronized (MulticastFileObserver.f6553d) {
                try {
                    Map mapM7980c = MulticastFileObserver.f6552c.m7980c();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    Object multicastFileObserver = mapM7980c.get(key);
                    if (multicastFileObserver == null) {
                        multicastFileObserver = new MulticastFileObserver(key, null);
                        mapM7980c.put(key, multicastFileObserver);
                    }
                    MulticastFileObserver multicastFileObserver2 = (MulticastFileObserver) multicastFileObserver;
                    multicastFileObserver2.f6556b.add(function1);
                    if (multicastFileObserver2.f6556b.size() == 1) {
                        multicastFileObserver2.startWatching();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return new InterfaceC18193b1() { // from class: androidx.datastore.core.r
                @Override // kotlinx.coroutines.InterfaceC18193b1
                /* renamed from: a */
                public final void mo8036a() {
                    MulticastFileObserver.Companion.m7979f(key, function1);
                }
            };
        }

        /* renamed from: e */
        public final InterfaceC18294d m7982e(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return AbstractC18300f.m58825l(new MulticastFileObserver$Companion$observe$1(file, null));
        }

        public Companion() {
        }
    }

    public /* synthetic */ MulticastFileObserver(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // android.os.FileObserver
    public void onEvent(int i11, String str) {
        Iterator it = this.f6556b.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(str);
        }
    }

    public MulticastFileObserver(String str) {
        super(str, 128);
        this.f6555a = str;
        this.f6556b = new CopyOnWriteArrayList();
    }
}
