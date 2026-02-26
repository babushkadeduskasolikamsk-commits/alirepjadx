package ru.mail.libverify.p567a;

import android.util.Log;
import androidx.view.C2149g0;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import hh0.AbstractC15131a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.TypeIntrinsics;
import p252h.AbstractC14982b;
import ru.mail.libverify.p567a.AbstractC21027a;

/* renamed from: ru.mail.libverify.a.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21027a {

    /* renamed from: a */
    public static InterfaceC2172s f62373a;

    /* renamed from: b */
    public static final ArrayList f62374b = new ArrayList();

    /* renamed from: c */
    public static final AtomicReference f62375c = new AtomicReference(b.UNTRACKED);

    /* renamed from: ru.mail.libverify.a.a$a */
    public interface a {
        /* renamed from: a */
        void mo67381a();

        void onResume();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: ru.mail.libverify.a.a$b */
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ACTIVE;
        public static final b INACTIVE;
        public static final b UNTRACKED;

        static {
            b bVar = new b("ACTIVE", 0);
            ACTIVE = bVar;
            b bVar2 = new b("INACTIVE", 1);
            INACTIVE = bVar2;
            b bVar3 = new b("UNTRACKED", 2);
            UNTRACKED = bVar3;
            b[] bVarArr = {bVar, bVar2, bVar3};
            $VALUES = bVarArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bVarArr);
        }

        private b(String str, int i11) {
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* renamed from: ru.mail.libverify.a.a$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62376a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f62376a = iArr;
        }
    }

    /* renamed from: b */
    public static Class m67374b(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static final void m67375c(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
        int i11 = c.f62376a[event.ordinal()];
        if (i11 == 1) {
            f62375c.set(b.ACTIVE);
            Iterator it = f62374b.iterator();
            while (it.hasNext()) {
                ((a) it.next()).onResume();
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f62375c.set(b.INACTIVE);
        Iterator it2 = f62374b.iterator();
        while (it2.hasNext()) {
            ((a) it2.next()).mo67381a();
        }
    }

    /* renamed from: d */
    public static final void m67376d(a aVar) {
        if (!m67377e()) {
            Log.e("AppStateListener", "androidx.lifecycle doesn't present in this app.");
            return;
        }
        try {
            if (!AbstractC14982b.m52392a(f62373a)) {
                InterfaceC2172s interfaceC2172s = new InterfaceC2172s() { // from class: hf0.a
                    @Override // androidx.view.InterfaceC2172s
                    /* renamed from: g */
                    public final void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                        AbstractC21027a.m67375c(interfaceC2178v, event);
                    }
                };
                C2149g0.f7810i.m10348a().mo1133U1().mo10257a(interfaceC2172s);
                f62373a = interfaceC2172s;
            }
            f62374b.add(aVar);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("AppStateListener", "Failed to execute AppStateModel#register", th2);
        }
    }

    /* renamed from: e */
    public static final boolean m67377e() {
        Class clsM67374b;
        Class clsM67374b2;
        Class clsM67374b3;
        Class clsM67374b4;
        Class clsM67374b5;
        Class<?> type;
        try {
            Class clsM67374b6 = m67374b("androidx.lifecycle.ProcessLifecycleOwner");
            if (clsM67374b6 == null || (clsM67374b = m67374b("androidx.lifecycle.LifecycleEventObserver")) == null || (clsM67374b2 = m67374b("androidx.lifecycle.Lifecycle")) == null || (clsM67374b3 = m67374b("androidx.lifecycle.Lifecycle$Event")) == null || (clsM67374b4 = m67374b("androidx.lifecycle.LifecycleObserver")) == null || (clsM67374b5 = m67374b("androidx.lifecycle.LifecycleOwner")) == null) {
                return false;
            }
            try {
                type = clsM67374b6.getDeclaredField("Companion").getType();
            } catch (NoSuchFieldException unused) {
                type = null;
            }
            if ((m67378f(clsM67374b6, "get", new Class[0]) || type == null || m67378f(type, "get", new Class[0])) && m67378f(clsM67374b5, "getLifecycle", new Class[0]) && m67378f(clsM67374b2, "removeObserver", clsM67374b4) && m67378f(clsM67374b2, "addObserver", clsM67374b4)) {
                return m67378f(clsM67374b, "onStateChanged", clsM67374b5, clsM67374b3);
            }
            return false;
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("AppStateListener", "Failed to invoke canUseLifecycle", th2);
            return false;
        }
    }

    /* renamed from: f */
    public static boolean m67378f(Class cls, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        try {
            cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static final b m67379g() {
        return (b) f62375c.get();
    }

    /* renamed from: h */
    public static final void m67380h(a aVar) {
        try {
            ArrayList arrayList = f62374b;
            TypeIntrinsics.asMutableCollection(arrayList).remove(aVar);
            if (arrayList.isEmpty()) {
                if (AbstractC14982b.m52392a(f62373a)) {
                    C2149g0.f7810i.m10348a().mo1133U1().mo10260d(f62373a);
                }
                f62373a = null;
                f62375c.set(b.UNTRACKED);
            }
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("AppStateListener", "Failed to execute AppStateModel#unregister", th2);
        }
    }
}
