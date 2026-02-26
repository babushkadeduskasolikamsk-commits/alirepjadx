package com.google.android.gms.internal.mlkit_common;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import androidx.core.content.ContextCompat;
import com.aliexpress.module.productdesc.service.pojo.Block;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.mlkit_common.s6 */
/* loaded from: classes5.dex */
public abstract class AbstractC9915s6 {

    /* renamed from: a */
    public static final String[] f30179a = {"com.android.", "com.google.", "com.chrome.", "com.nest.", "com.waymo.", "com.waze"};

    /* renamed from: b */
    public static final String[] f30180b;

    /* renamed from: c */
    public static final String[] f30181c;

    static {
        String str = Build.HARDWARE;
        f30180b = new String[]{Block.BLOCK_TYPE_MEDIA, (str.equals("goldfish") || str.equals("ranchu")) ? "androidx.test.services.storage.runfiles" : ""};
        int i11 = Build.VERSION.SDK_INT;
        f30181c = new String[]{i11 <= 25 ? "com.google.android.inputmethod.latin.inputcontent" : "", i11 <= 25 ? "com.google.android.inputmethod.latin.dev.inputcontent" : "", "com.google.android.apps.docs.storage.legacy"};
    }

    /* renamed from: a */
    public static AssetFileDescriptor m36386a(Context context, Uri uri, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C9900r5 c9900r5 = C9900r5.f30150d;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriM36388c = m36388c(uri);
        String scheme = uriM36388c.getScheme();
        if ("android.resource".equals(scheme)) {
            return contentResolver.openAssetFileDescriptor(uriM36388c, "r");
        }
        if ("content".equals(scheme)) {
            if (!m36394i(context, uriM36388c, 1, c9900r5)) {
                throw new FileNotFoundException("Can't open content uri.");
            }
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriM36388c, "r");
            m36389d(assetFileDescriptorOpenAssetFileDescriptor);
            return assetFileDescriptorOpenAssetFileDescriptor;
        }
        if (!"file".equals(scheme)) {
            throw new FileNotFoundException("Unsupported scheme");
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor2 = contentResolver.openAssetFileDescriptor(uriM36388c, "r");
        m36389d(assetFileDescriptorOpenAssetFileDescriptor2);
        try {
            m36393h(context, assetFileDescriptorOpenAssetFileDescriptor2.getParcelFileDescriptor(), uriM36388c, c9900r5);
            return assetFileDescriptorOpenAssetFileDescriptor2;
        } catch (FileNotFoundException e11) {
            m36391f(assetFileDescriptorOpenAssetFileDescriptor2, e11);
            throw e11;
        } catch (IOException e12) {
            FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
            fileNotFoundException.initCause(e12);
            m36391f(assetFileDescriptorOpenAssetFileDescriptor2, fileNotFoundException);
            throw fileNotFoundException;
        }
    }

    /* renamed from: b */
    public static InputStream m36387b(Context context, Uri uri) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C9900r5 c9900r5 = C9900r5.f30150d;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriM36388c = m36388c(uri);
        String scheme = uriM36388c.getScheme();
        if ("android.resource".equals(scheme)) {
            return contentResolver.openInputStream(uriM36388c);
        }
        if ("content".equals(scheme)) {
            if (!m36394i(context, uriM36388c, 1, c9900r5)) {
                throw new FileNotFoundException("Can't open content uri.");
            }
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uriM36388c);
            m36389d(inputStreamOpenInputStream);
            return inputStreamOpenInputStream;
        }
        if (!"file".equals(scheme)) {
            throw new FileNotFoundException("Unsupported scheme");
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(Uri.fromFile(new File(uriM36388c.getPath()).getCanonicalFile()), "r");
            try {
                m36393h(context, parcelFileDescriptorOpenFileDescriptor, uriM36388c, c9900r5);
                return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpenFileDescriptor);
            } catch (FileNotFoundException e11) {
                m36392g(parcelFileDescriptorOpenFileDescriptor, e11);
                throw e11;
            } catch (IOException e12) {
                FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
                fileNotFoundException.initCause(e12);
                m36392g(parcelFileDescriptorOpenFileDescriptor, fileNotFoundException);
                throw fileNotFoundException;
            }
        } catch (IOException e13) {
            FileNotFoundException fileNotFoundException2 = new FileNotFoundException("Canonicalization failed.");
            fileNotFoundException2.initCause(e13);
            throw fileNotFoundException2;
        }
    }

    /* renamed from: c */
    public static Uri m36388c(Uri uri) {
        return Build.VERSION.SDK_INT < 30 ? Uri.parse(uri.toString()) : uri;
    }

    /* renamed from: d */
    public static Object m36389d(Object obj) throws FileNotFoundException {
        if (obj != null) {
            return obj;
        }
        throw new FileNotFoundException("Content resolver returned null value.");
    }

    /* renamed from: e */
    public static String m36390e(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        return !canonicalPath.endsWith("/") ? canonicalPath.concat("/") : canonicalPath;
    }

    /* renamed from: f */
    public static void m36391f(AssetFileDescriptor assetFileDescriptor, FileNotFoundException fileNotFoundException) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            assetFileDescriptor.close();
        } catch (IOException e11) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(fileNotFoundException, e11);
        }
    }

    /* renamed from: g */
    public static void m36392g(ParcelFileDescriptor parcelFileDescriptor, FileNotFoundException fileNotFoundException) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            parcelFileDescriptor.close();
        } catch (IOException e11) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(fileNotFoundException, e11);
        }
    }

    /* renamed from: h */
    public static void m36393h(final Context context, ParcelFileDescriptor parcelFileDescriptor, Uri uri, C9900r5 c9900r5) throws IOException {
        File fileM6902f;
        String canonicalPath = new File(uri.getPath()).getCanonicalPath();
        C9674bd c9674bdM36293a = C9674bd.m36293a(parcelFileDescriptor.getFileDescriptor());
        C9674bd c9674bdM36294b = C9674bd.m36294b(canonicalPath);
        if (c9674bdM36294b.f29592c) {
            throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(canonicalPath)));
        }
        if (c9674bdM36293a.f29590a != c9674bdM36294b.f29590a || c9674bdM36293a.f29591b != c9674bdM36294b.f29591b) {
            throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(canonicalPath)));
        }
        if (!canonicalPath.startsWith("/proc/") && !canonicalPath.startsWith("/data/misc/")) {
            C9900r5.m36383a(c9900r5);
            File fileM6902f2 = ContextCompat.m6902f(context);
            boolean z11 = true;
            if (fileM6902f2 == null ? !canonicalPath.startsWith(m36390e(Environment.getDataDirectory())) : !canonicalPath.startsWith(m36390e(fileM6902f2))) {
                Context contextM6898b = ContextCompat.m6898b(context);
                if (contextM6898b == null || (fileM6902f = ContextCompat.m6902f(contextM6898b)) == null || !canonicalPath.startsWith(m36390e(fileM6902f))) {
                    File[] fileArrM36395j = m36395j(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.m0
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Context context2 = context;
                            String[] strArr = AbstractC9915s6.f30179a;
                            return ContextCompat.m6905i(context2, null);
                        }
                    });
                    int length = fileArrM36395j.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            File file = fileArrM36395j[i11];
                            if (file != null && canonicalPath.startsWith(m36390e(file))) {
                                break;
                            } else {
                                i11++;
                            }
                        } else {
                            File[] fileArrM36395j2 = m36395j(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.n1
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    Context context2 = context;
                                    String[] strArr = AbstractC9915s6.f30179a;
                                    return ContextCompat.m6904h(context2);
                                }
                            });
                            int length2 = fileArrM36395j2.length;
                            int i12 = 0;
                            while (true) {
                                if (i12 < length2) {
                                    File file2 = fileArrM36395j2[i12];
                                    if (file2 != null && canonicalPath.startsWith(m36390e(file2))) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else {
                                    z11 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            if (z11 == c9900r5.f30152a) {
                return;
            }
        }
        throw new FileNotFoundException("Can't open file: ".concat(canonicalPath));
    }

    /* renamed from: i */
    public static boolean m36394i(Context context, Uri uri, int i11, C9900r5 c9900r5) {
        String authority = uri.getAuthority();
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
        if (providerInfoResolveContentProvider == null) {
            int iLastIndexOf = authority.lastIndexOf(64);
            if (iLastIndexOf >= 0) {
                authority = authority.substring(iLastIndexOf + 1);
                providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
            }
            if (providerInfoResolveContentProvider == null) {
                return !c9900r5.f30152a;
            }
        }
        int iM36385c = C9900r5.m36385c(c9900r5, context, new C9689cd(uri, providerInfoResolveContentProvider, authority)) - 1;
        if (iM36385c == 0) {
            return true;
        }
        if (iM36385c == 1) {
            return false;
        }
        if (context.getPackageName().equals(providerInfoResolveContentProvider.packageName)) {
            return c9900r5.f30152a;
        }
        if (c9900r5.f30152a) {
            return false;
        }
        if (context.checkUriPermission(uri, Process.myPid(), Process.myUid(), 1) != 0 && providerInfoResolveContentProvider.exported) {
            String[] strArr = f30180b;
            int length = strArr.length;
            for (int i12 = 0; i12 < 2; i12++) {
                if (strArr[i12].equals(authority)) {
                    return true;
                }
            }
            String[] strArr2 = f30181c;
            int length2 = strArr2.length;
            for (int i13 = 0; i13 < 3; i13++) {
                if (strArr2[i13].equals(authority)) {
                    return true;
                }
            }
            String[] strArr3 = f30179a;
            for (int i14 = 0; i14 < 6; i14++) {
                String str = strArr3[i14];
                if (str.charAt(str.length() - 1) == '.') {
                    if (providerInfoResolveContentProvider.packageName.startsWith(str)) {
                        return false;
                    }
                } else if (providerInfoResolveContentProvider.packageName.equals(str)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: j */
    public static File[] m36395j(Callable callable) {
        try {
            return (File[]) callable.call();
        } catch (NullPointerException e11) {
            if (Build.VERSION.SDK_INT < 22) {
                return new File[0];
            }
            throw e11;
        } catch (Exception e12) {
            throw new RuntimeException(e12);
        }
    }
}
