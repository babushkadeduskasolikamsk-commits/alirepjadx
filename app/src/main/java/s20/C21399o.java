package s20;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: s20.o */
/* loaded from: classes.dex */
public final class C21399o {

    /* renamed from: b */
    public static final Pattern f63371b = Pattern.compile("lib/([^/]+)/(.*\\.so)$");

    /* renamed from: a */
    public final C21390f f63372a;

    public C21399o(C21390f c21390f) {
        this.f63372a = c21390f;
    }

    /* renamed from: a */
    public static /* bridge */ /* synthetic */ Set m68711a(C21399o c21399o, Set set, AbstractC21405u abstractC21405u, ZipFile zipFile) {
        HashSet hashSet = new HashSet();
        c21399o.m68716f(abstractC21405u, set, new C21395k(c21399o, hashSet, abstractC21405u, zipFile));
        return hashSet;
    }

    /* renamed from: e */
    public static void m68713e(AbstractC21405u abstractC21405u, InterfaceC21396l interfaceC21396l) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(abstractC21405u.mo68681a());
        } catch (IOException e11) {
            e = e11;
            zipFile = null;
        }
        try {
            String strMo68682b = abstractC21405u.mo68682b();
            HashMap map = new HashMap();
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                Matcher matcher = f63371b.matcher(zipEntryNextElement.getName());
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    String.format("NativeLibraryExtractor: split '%s' has native library '%s' for ABI '%s'", strMo68682b, strGroup2, strGroup);
                    Set hashSet = (Set) map.get(strGroup);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(strGroup, hashSet);
                    }
                    hashSet.add(new C21398n(zipEntryNextElement, strGroup2));
                }
            }
            HashMap map2 = new HashMap();
            for (String str : Build.SUPPORTED_ABIS) {
                if (map.containsKey(str)) {
                    String.format("NativeLibraryExtractor: there are native libraries for supported ABI %s; will use this ABI", str);
                    for (C21398n c21398n : (Set) map.get(str)) {
                        if (map2.containsKey(c21398n.f63369a)) {
                            String.format("NativeLibraryExtractor: skipping library %s for ABI %s; already present for a better ABI", c21398n.f63369a, str);
                        } else {
                            map2.put(c21398n.f63369a, c21398n);
                            String.format("NativeLibraryExtractor: using library %s for ABI %s", c21398n.f63369a, str);
                        }
                    }
                } else {
                    String.format("NativeLibraryExtractor: there are no native libraries for supported ABI %s", str);
                }
            }
            interfaceC21396l.mo68710a(zipFile, new HashSet(map2.values()));
            zipFile.close();
        } catch (IOException e12) {
            e = e12;
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException e13) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e13);
                }
            }
            throw e;
        }
    }

    /* renamed from: b */
    public final Set m68714b(AbstractC21405u abstractC21405u) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        HashSet hashSet = new HashSet();
        m68713e(abstractC21405u, new C21393i(this, abstractC21405u, hashSet, atomicBoolean));
        if (atomicBoolean.get()) {
            return hashSet;
        }
        return null;
    }

    /* renamed from: c */
    public final Set m68715c() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Set<AbstractC21405u> setM68699j = this.f63372a.m68699j();
        for (String str : this.f63372a.m68697h()) {
            Iterator it = setM68699j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    String.format("NativeLibraryExtractor: extracted split '%s' has no corresponding split; deleting", str);
                    this.f63372a.m68701n(str);
                    break;
                }
                if (((AbstractC21405u) it.next()).mo68682b().equals(str)) {
                    break;
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (AbstractC21405u abstractC21405u : setM68699j) {
            HashSet hashSet2 = new HashSet();
            m68713e(abstractC21405u, new C21394j(this, hashSet2, abstractC21405u));
            for (File file : this.f63372a.m68698i(abstractC21405u.mo68682b())) {
                if (!hashSet2.contains(file)) {
                    String.format("NativeLibraryExtractor: file '%s' found in split '%s' that is not in the split file '%s'; removing", file.getAbsolutePath(), abstractC21405u.mo68682b(), abstractC21405u.mo68681a().getAbsolutePath());
                    this.f63372a.m68702o(file);
                }
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }

    /* renamed from: f */
    public final void m68716f(AbstractC21405u abstractC21405u, Set set, InterfaceC21397m interfaceC21397m) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C21398n c21398n = (C21398n) it.next();
            File fileM68692c = this.f63372a.m68692c(abstractC21405u.mo68682b(), c21398n.f63369a);
            boolean z11 = false;
            if (fileM68692c.exists() && fileM68692c.length() == c21398n.f63370b.getSize() && C21390f.m68686p(fileM68692c)) {
                z11 = true;
            }
            interfaceC21397m.mo68709a(c21398n, fileM68692c, z11);
        }
    }
}
