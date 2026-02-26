package com.google.android.play.core.splitinstall.internal;

import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import t20.AbstractC21693h0;

/* renamed from: com.google.android.play.core.splitinstall.internal.v */
/* loaded from: classes5.dex */
public final class C11208v implements InterfaceC11184j {
    /* renamed from: c */
    public static void m40515c(ClassLoader classLoader, Set set, InterfaceC11206u interfaceC11206u) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((File) it.next()).getParentFile());
        }
        Object objM40493c = C11198q.m40493c(classLoader);
        C11179g0 c11179g0M40471b = AbstractC11181h0.m40471b(objM40493c, "nativeLibraryDirectories", List.class);
        synchronized (AbstractC21693h0.class) {
            ArrayList arrayList = new ArrayList((Collection) c11179g0M40471b.m40465a());
            hashSet.removeAll(arrayList);
            arrayList.addAll(hashSet);
            c11179g0M40471b.m40467c(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] objArrMo40497a = interfaceC11206u.mo40497a(objM40493c, new ArrayList(hashSet), null, arrayList2);
        if (arrayList2.isEmpty()) {
            synchronized (AbstractC21693h0.class) {
                AbstractC11181h0.m40470a(objM40493c, "nativeLibraryPathElements", Object.class).m40458e(Arrays.asList(objArrMo40497a));
            }
            return;
        }
        zzbh zzbhVar = new zzbh("Error in makePathElements");
        int size = arrayList2.size();
        for (int i11 = 0; i11 < size; i11++) {
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(zzbhVar, (IOException) arrayList2.get(i11));
            } catch (Exception unused) {
            }
        }
        throw zzbhVar;
    }

    /* renamed from: d */
    public static boolean m40516d(ClassLoader classLoader, File file, File file2, boolean z11, String str) {
        return C11198q.m40495e(classLoader, file, file2, z11, new C11202s(), AddressConverterKt.EXTRA_ZIP_CODE, new C11192n());
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: a */
    public final boolean mo40451a(ClassLoader classLoader, File file, File file2, boolean z11) {
        return m40516d(classLoader, file, file2, z11, AddressConverterKt.EXTRA_ZIP_CODE);
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: b */
    public final void mo40452b(ClassLoader classLoader, Set set) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m40515c(classLoader, set, new C11204t());
    }
}
