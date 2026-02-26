package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import t20.AbstractC21693h0;

/* renamed from: com.google.android.play.core.splitinstall.internal.q */
/* loaded from: classes5.dex */
public final class C11198q implements InterfaceC11184j {
    /* renamed from: c */
    public static Object m40493c(ClassLoader classLoader) {
        return AbstractC11181h0.m40471b(classLoader, "pathList", Object.class).m40465a();
    }

    /* renamed from: d */
    public static void m40494d(ClassLoader classLoader, Set set) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            "Adding native library parent directory: ".concat(String.valueOf(file.getParentFile().getAbsolutePath()));
            hashSet.add(file.getParentFile());
        }
        C11177f0 c11177f0M40470a = AbstractC11181h0.m40470a(m40493c(classLoader), "nativeLibraryDirectories", File.class);
        hashSet.removeAll(Arrays.asList((File[]) c11177f0M40470a.m40465a()));
        synchronized (AbstractC21693h0.class) {
            hashSet.size();
            c11177f0M40470a.m40458e(hashSet);
        }
    }

    /* renamed from: e */
    public static boolean m40495e(ClassLoader classLoader, File file, File file2, boolean z11, InterfaceC11196p interfaceC11196p, String str, InterfaceC11194o interfaceC11194o) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        Object objM40493c = m40493c(classLoader);
        C11177f0 c11177f0M40470a = AbstractC11181h0.m40470a(objM40493c, "dexElements", Object.class);
        List listAsList = Arrays.asList((Object[]) c11177f0M40470a.m40465a());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList2.add((File) AbstractC11181h0.m40471b(it.next(), str, File.class).m40465a());
        }
        if (arrayList2.contains(file2)) {
            return true;
        }
        if (!z11 && !interfaceC11194o.mo40443a(objM40493c, file2, file)) {
            "Should be optimized ".concat(String.valueOf(file2.getPath()));
            return false;
        }
        c11177f0M40470a.m40457d(Arrays.asList(interfaceC11196p.mo40489a(objM40493c, new ArrayList(Collections.singleton(file2)), file, arrayList)));
        if (arrayList.isEmpty()) {
            return true;
        }
        zzbh zzbhVar = new zzbh("DexPathList.makeDexElement failed");
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            IOException iOException = (IOException) arrayList.get(i11);
            Log.e("SplitCompat", "DexPathList.makeDexElement failed", iOException);
            try {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(zzbhVar, iOException);
            } catch (Exception unused) {
            }
        }
        AbstractC11181h0.m40470a(objM40493c, "dexElementsSuppressedExceptions", IOException.class).m40457d(arrayList);
        throw zzbhVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: a */
    public final boolean mo40451a(ClassLoader classLoader, File file, File file2, boolean z11) {
        return m40495e(classLoader, file, file2, z11, new C11190m(), AddressConverterKt.EXTRA_ZIP_CODE, new C11192n());
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11184j
    /* renamed from: b */
    public final void mo40452b(ClassLoader classLoader, Set set) {
        m40494d(classLoader, set);
    }
}
