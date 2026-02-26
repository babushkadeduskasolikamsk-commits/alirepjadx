package androidx.navigation;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;

/* renamed from: androidx.navigation.t */
/* loaded from: classes3.dex */
public abstract class AbstractC2265t {

    /* renamed from: a */
    public final ReentrantLock f8259a = new ReentrantLock(true);

    /* renamed from: b */
    public final InterfaceC18369w0 f8260b;

    /* renamed from: c */
    public final InterfaceC18369w0 f8261c;

    /* renamed from: d */
    public boolean f8262d;

    /* renamed from: e */
    public final InterfaceC18308h1 f8263e;

    /* renamed from: f */
    public final InterfaceC18308h1 f8264f;

    public AbstractC2265t() {
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(CollectionsKt.emptyList());
        this.f8260b = interfaceC18369w0M58842a;
        InterfaceC18369w0 interfaceC18369w0M58842a2 = AbstractC18311i1.m58842a(SetsKt.emptySet());
        this.f8261c = interfaceC18369w0M58842a2;
        this.f8263e = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        this.f8264f = AbstractC18300f.m58811e(interfaceC18369w0M58842a2);
    }

    /* renamed from: a */
    public abstract NavBackStackEntry mo10626a(NavDestination navDestination, Bundle bundle);

    /* renamed from: b */
    public final InterfaceC18308h1 m10916b() {
        return this.f8263e;
    }

    /* renamed from: c */
    public final InterfaceC18308h1 m10917c() {
        return this.f8264f;
    }

    /* renamed from: d */
    public final boolean m10918d() {
        return this.f8262d;
    }

    /* renamed from: e */
    public void mo10627e(NavBackStackEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        InterfaceC18369w0 interfaceC18369w0 = this.f8261c;
        interfaceC18369w0.setValue(SetsKt.minus((Set<? extends NavBackStackEntry>) interfaceC18369w0.getValue(), entry));
    }

    /* renamed from: f */
    public void m10919f(NavBackStackEntry backStackEntry) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.f8259a;
        reentrantLock.lock();
        try {
            List mutableList = CollectionsKt.toMutableList((Collection) this.f8263e.getValue());
            ListIterator listIterator = mutableList.listIterator(mutableList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                } else if (Intrinsics.areEqual(((NavBackStackEntry) listIterator.previous()).m10546f(), backStackEntry.m10546f())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            mutableList.set(iNextIndex, backStackEntry);
            this.f8260b.setValue(mutableList);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: g */
    public void m10920g(NavBackStackEntry backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        List list = (List) this.f8263e.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) listIterator.previous();
            if (Intrinsics.areEqual(navBackStackEntry.m10546f(), backStackEntry.m10546f())) {
                InterfaceC18369w0 interfaceC18369w0 = this.f8261c;
                interfaceC18369w0.setValue(SetsKt.plus((Set<? extends NavBackStackEntry>) SetsKt.plus((Set<? extends NavBackStackEntry>) interfaceC18369w0.getValue(), navBackStackEntry), backStackEntry));
                m10919f(backStackEntry);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    /* renamed from: h */
    public void mo10628h(NavBackStackEntry popUpTo, boolean z11) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        ReentrantLock reentrantLock = this.f8259a;
        reentrantLock.lock();
        try {
            InterfaceC18369w0 interfaceC18369w0 = this.f8260b;
            Iterable iterable = (Iterable) interfaceC18369w0.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (Intrinsics.areEqual((NavBackStackEntry) obj, popUpTo)) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            interfaceC18369w0.setValue(arrayList);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: i */
    public void mo10629i(NavBackStackEntry popUpTo, boolean z11) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Iterable iterable = (Iterable) this.f8261c.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((NavBackStackEntry) it.next()) == popUpTo) {
                    Iterable iterable2 = (Iterable) this.f8263e.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((NavBackStackEntry) it2.next()) == popUpTo) {
                        }
                    }
                    return;
                }
            }
        }
        InterfaceC18369w0 interfaceC18369w0 = this.f8261c;
        interfaceC18369w0.setValue(SetsKt.plus((Set<? extends NavBackStackEntry>) interfaceC18369w0.getValue(), popUpTo));
        List list = (List) this.f8263e.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
            if (!Intrinsics.areEqual(navBackStackEntry, popUpTo) && ((List) this.f8263e.getValue()).lastIndexOf(navBackStackEntry) < ((List) this.f8263e.getValue()).lastIndexOf(popUpTo)) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) objPrevious;
        if (navBackStackEntry2 != null) {
            InterfaceC18369w0 interfaceC18369w02 = this.f8261c;
            interfaceC18369w02.setValue(SetsKt.plus((Set<? extends NavBackStackEntry>) interfaceC18369w02.getValue(), navBackStackEntry2));
        }
        mo10628h(popUpTo, z11);
    }

    /* renamed from: j */
    public void mo10630j(NavBackStackEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        InterfaceC18369w0 interfaceC18369w0 = this.f8261c;
        interfaceC18369w0.setValue(SetsKt.plus((Set<? extends NavBackStackEntry>) interfaceC18369w0.getValue(), entry));
    }

    /* renamed from: k */
    public void mo10631k(NavBackStackEntry backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.f8259a;
        reentrantLock.lock();
        try {
            InterfaceC18369w0 interfaceC18369w0 = this.f8260b;
            interfaceC18369w0.setValue(CollectionsKt.plus((Collection<? extends NavBackStackEntry>) interfaceC18369w0.getValue(), backStackEntry));
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: l */
    public void m10921l(NavBackStackEntry backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        Iterable iterable = (Iterable) this.f8261c.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((NavBackStackEntry) it.next()) == backStackEntry) {
                    Iterable iterable2 = (Iterable) this.f8263e.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((NavBackStackEntry) it2.next()) == backStackEntry) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.lastOrNull((List) this.f8263e.getValue());
        if (navBackStackEntry != null) {
            InterfaceC18369w0 interfaceC18369w0 = this.f8261c;
            interfaceC18369w0.setValue(SetsKt.plus((Set<? extends NavBackStackEntry>) interfaceC18369w0.getValue(), navBackStackEntry));
        }
        InterfaceC18369w0 interfaceC18369w02 = this.f8261c;
        interfaceC18369w02.setValue(SetsKt.plus((Set<? extends NavBackStackEntry>) interfaceC18369w02.getValue(), backStackEntry));
        mo10631k(backStackEntry);
    }

    /* renamed from: m */
    public final void m10922m(boolean z11) {
        this.f8262d = z11;
    }
}
