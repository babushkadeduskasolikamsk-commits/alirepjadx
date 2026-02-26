package com.p125uc.sandboxExport;

import android.annotation.SuppressLint;
import android.os.ParcelFileDescriptor;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Field;

@Api
/* loaded from: classes5.dex */
public class DexFileClassLoader extends BaseDexClassLoader {

    /* renamed from: a */
    private DexFile f38724a;

    public DexFileClassLoader(String str, String str2, String str3, ClassLoader classLoader, ParcelFileDescriptor parcelFileDescriptor, String str4, DexFile dexFile) throws Exception {
        super(parcelFileDescriptor != null ? str4 : str, parcelFileDescriptor == null ? new File(str2) : null, str3, classLoader);
        if (parcelFileDescriptor != null) {
            dexFile = dexFile == null ? new DexFile(str4) : dexFile;
            Object objLoadDexByFd = DexFileResolver.loadDexByFd(parcelFileDescriptor.getFd());
            if (objLoadDexByFd == null) {
                throw new Exception("cannot load DexFile!");
            }
            Field declaredField = dexFile.getClass().getDeclaredField("mCookie");
            declaredField.setAccessible(true);
            declaredField.set(dexFile, objLoadDexByFd);
            this.f38724a = dexFile;
        }
    }

    /* renamed from: a */
    private Class<?> m46803a(String str) throws ClassNotFoundException {
        DexFile dexFile = this.f38724a;
        Class clsLoadClass = dexFile != null ? dexFile.loadClass(str, this) : null;
        try {
            clsLoadClass = super.findClass(str);
        } catch (ClassNotFoundException unused) {
        }
        if (clsLoadClass == null) {
            clsLoadClass = findLoadedClass(str);
        }
        return clsLoadClass == null ? getParent().loadClass(str) : clsLoadClass;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    @SuppressLint({"NewApi"})
    public Class<?> findClass(String str) throws ClassNotFoundException {
        try {
            return m46803a(str);
        } catch (ClassNotFoundException unused) {
            return m46803a(str);
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        String strFindLibrary = super.findLibrary(str);
        return (strFindLibrary == null && (getParent() instanceof BaseDexClassLoader)) ? ((BaseDexClassLoader) getParent()).findLibrary(str) : strFindLibrary;
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z11) throws ClassNotFoundException {
        if (!str.startsWith("com.uc.") && !str.startsWith("org.chromium.")) {
            return super.loadClass(str, z11);
        }
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        return clsFindLoadedClass == null ? findClass(str) : clsFindLoadedClass;
    }
}
