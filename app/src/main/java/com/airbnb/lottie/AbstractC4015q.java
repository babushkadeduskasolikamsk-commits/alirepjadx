package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.support.v4.media.AbstractC0272a;
import android.util.Base64;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.AbstractC19818x;
import okio.InterfaceC19785g;
import okio.InterfaceC19802k0;
import p638u6.AbstractC22042w;
import p669v6.AbstractC22411d;
import p669v6.AbstractC22418k;

/* renamed from: com.airbnb.lottie.q */
/* loaded from: classes3.dex */
public abstract class AbstractC4015q {

    /* renamed from: a */
    public static final Map f13578a = new HashMap();

    /* renamed from: b */
    public static final Set f13579b = new HashSet();

    /* renamed from: c */
    public static final byte[] f13580c = {80, 75, 3, 4};

    /* renamed from: d */
    public static final byte[] f13581d = {31, -117, 8};

    /* renamed from: A */
    public static C4004p0 m16775A(final Context context, final String str, final String str2) {
        return m16792h(str2, new Callable() { // from class: com.airbnb.lottie.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC4015q.m16786b(context, str, str2);
            }
        }, null);
    }

    /* renamed from: B */
    public static C4000n0 m16776B(Context context, ZipInputStream zipInputStream, String str) {
        return m16777C(context, zipInputStream, str, true);
    }

    /* renamed from: C */
    public static C4000n0 m16777C(Context context, ZipInputStream zipInputStream, String str, boolean z11) throws IOException {
        try {
            return m16778D(context, zipInputStream, str);
        } finally {
            if (z11) {
                AbstractC22418k.m71522c(zipInputStream);
            }
        }
    }

    /* renamed from: D */
    public static C4000n0 m16778D(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        C3983i c3983i;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            c3983i = null;
        } else {
            try {
                c3983i = LottieCompositionCache.getInstance().get(str);
            } catch (IOException e11) {
                return new C4000n0((Throwable) e11);
            }
        }
        if (c3983i != null) {
            return new C4000n0(c3983i);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C3983i c3983i2 = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                c3983i2 = (C3983i) m16804t(JsonReader.m16732s(AbstractC19818x.m64009d(AbstractC19818x.m64016k(zipInputStream))), null, false).m16717b();
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new C4000n0((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i11 = zipInputStream.read(bArr);
                                if (i11 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i11);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } finally {
                    }
                } catch (Throwable th4) {
                    AbstractC22411d.m71479d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th4);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    AbstractC22411d.m71478c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c3983i2 == null) {
            return new C4000n0((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            C3984i0 c3984i0M16793i = m16793i(c3983i2, (String) entry.getKey());
            if (c3984i0M16793i != null) {
                c3984i0M16793i.m16712g(AbstractC22418k.m71532m((Bitmap) entry.getValue(), c3984i0M16793i.m16711f(), c3984i0M16793i.m16709d()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z11 = false;
            for (Font font : c3983i2.m16690g().values()) {
                if (font.getFamily().equals(entry2.getKey())) {
                    font.setTypeface((Typeface) entry2.getValue());
                    z11 = true;
                }
            }
            if (!z11) {
                AbstractC22411d.m71478c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it = c3983i2.m16693j().entrySet().iterator();
            while (it.hasNext()) {
                C3984i0 c3984i0 = (C3984i0) ((Map.Entry) it.next()).getValue();
                if (c3984i0 == null) {
                    return null;
                }
                String strM16708c = c3984i0.m16708c();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (strM16708c.startsWith("data:") && strM16708c.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strM16708c.substring(strM16708c.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            c3984i0.m16712g(AbstractC22418k.m71532m(bitmapDecodeByteArray, c3984i0.m16711f(), c3984i0.m16709d()));
                        }
                    } catch (IllegalArgumentException e12) {
                        AbstractC22411d.m71479d("data URL did not have correct base64 format.", e12);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            LottieCompositionCache.getInstance().put(str, c3983i2);
        }
        return new C4000n0(c3983i2);
    }

    /* renamed from: E */
    public static Boolean m16779E(InterfaceC19785g interfaceC19785g) {
        return m16782H(interfaceC19785g, f13581d);
    }

    /* renamed from: F */
    public static boolean m16780F(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* renamed from: G */
    public static Boolean m16781G(InterfaceC19785g interfaceC19785g) {
        return m16782H(interfaceC19785g, f13580c);
    }

    /* renamed from: H */
    public static Boolean m16782H(InterfaceC19785g interfaceC19785g, byte[] bArr) {
        try {
            InterfaceC19785g interfaceC19785gPeek = interfaceC19785g.peek();
            for (byte b11 : bArr) {
                if (interfaceC19785gPeek.readByte() != b11) {
                    return Boolean.FALSE;
                }
            }
            interfaceC19785gPeek.close();
            return Boolean.TRUE;
        } catch (Exception e11) {
            AbstractC22411d.m71477b("Failed to check zip file header", e11);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* renamed from: I */
    public static void m16783I(boolean z11) {
        ArrayList arrayList = new ArrayList(f13579b);
        if (arrayList.size() <= 0) {
            return;
        }
        AbstractC0272a.m854a(arrayList.get(0));
        throw null;
    }

    /* renamed from: J */
    public static String m16784J(Context context, int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(m16780F(context) ? "_night_" : "_day_");
        sb2.append(i11);
        return sb2.toString();
    }

    /* renamed from: a */
    public static /* synthetic */ void m16785a(String str, AtomicBoolean atomicBoolean, Throwable th2) {
        Map map = f13578a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m16783I(true);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ C4000n0 m16786b(Context context, String str, String str2) {
        C4000n0 c4000n0M69641c = AbstractC3973d.m16681j(context).m69641c(context, str, str2);
        if (str2 != null && c4000n0M69641c.m16717b() != null) {
            LottieCompositionCache.getInstance().put(str2, (C3983i) c4000n0M69641c.m16717b());
        }
        return c4000n0M69641c;
    }

    /* renamed from: c */
    public static /* synthetic */ C4000n0 m16787c(WeakReference weakReference, Context context, int i11, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m16809y(context, i11, str);
    }

    /* renamed from: g */
    public static /* synthetic */ void m16791g(String str, AtomicBoolean atomicBoolean, C3983i c3983i) {
        Map map = f13578a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m16783I(true);
        }
    }

    /* renamed from: h */
    public static C4004p0 m16792h(final String str, Callable callable, Runnable runnable) {
        C3983i c3983i = str == null ? null : LottieCompositionCache.getInstance().get(str);
        C4004p0 c4004p0 = c3983i != null ? new C4004p0(c3983i) : null;
        if (str != null) {
            Map map = f13578a;
            if (map.containsKey(str)) {
                c4004p0 = (C4004p0) map.get(str);
            }
        }
        if (c4004p0 != null) {
            if (runnable != null) {
                runnable.run();
            }
            return c4004p0;
        }
        C4004p0 c4004p02 = new C4004p0(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c4004p02.m16721d(new InterfaceC3986j0() { // from class: com.airbnb.lottie.n
                @Override // com.airbnb.lottie.InterfaceC3986j0
                public final void onResult(Object obj) {
                    AbstractC4015q.m16791g(str, atomicBoolean, (C3983i) obj);
                }
            });
            c4004p02.m16720c(new InterfaceC3986j0() { // from class: com.airbnb.lottie.o
                @Override // com.airbnb.lottie.InterfaceC3986j0
                public final void onResult(Object obj) {
                    AbstractC4015q.m16785a(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map map2 = f13578a;
                map2.put(str, c4004p02);
                if (map2.size() == 1) {
                    m16783I(false);
                }
            }
        }
        return c4004p02;
    }

    /* renamed from: i */
    public static C3984i0 m16793i(C3983i c3983i, String str) {
        for (C3984i0 c3984i0 : c3983i.m16693j().values()) {
            if (c3984i0.m16708c().equals(str)) {
                return c3984i0;
            }
        }
        return null;
    }

    /* renamed from: j */
    public static C4004p0 m16794j(Context context, String str) {
        return m16795k(context, str, "asset_" + str);
    }

    /* renamed from: k */
    public static C4004p0 m16795k(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m16792h(str2, new Callable() { // from class: com.airbnb.lottie.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC4015q.m16797m(applicationContext, str, str2);
            }
        }, null);
    }

    /* renamed from: l */
    public static C4000n0 m16796l(Context context, String str) {
        return m16797m(context, str, "asset_" + str);
    }

    /* renamed from: m */
    public static C4000n0 m16797m(Context context, String str, String str2) {
        C3983i c3983i = str2 == null ? null : LottieCompositionCache.getInstance().get(str2);
        if (c3983i != null) {
            return new C4000n0(c3983i);
        }
        try {
            return m16798n(context, context.getAssets().open(str), str2);
        } catch (IOException e11) {
            return new C4000n0((Throwable) e11);
        }
    }

    /* renamed from: n */
    public static C4000n0 m16798n(Context context, InputStream inputStream, String str) {
        C3983i c3983i = str == null ? null : LottieCompositionCache.getInstance().get(str);
        if (c3983i != null) {
            return new C4000n0(c3983i);
        }
        try {
            InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(AbstractC19818x.m64016k(inputStream));
            return m16781G(interfaceC19785gM64009d).booleanValue() ? m16776B(context, new ZipInputStream(interfaceC19785gM64009d.mo63812c2()), str) : m16779E(interfaceC19785gM64009d).booleanValue() ? m16800p(new GZIPInputStream(interfaceC19785gM64009d.mo63812c2()), str) : m16802r(JsonReader.m16732s(interfaceC19785gM64009d), str);
        } catch (IOException e11) {
            return new C4000n0((Throwable) e11);
        }
    }

    /* renamed from: o */
    public static C4004p0 m16799o(final InputStream inputStream, final String str) {
        return m16792h(str, new Callable() { // from class: com.airbnb.lottie.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC4015q.m16800p(inputStream, str);
            }
        }, new Runnable() { // from class: com.airbnb.lottie.l
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                AbstractC22418k.m71522c(inputStream);
            }
        });
    }

    /* renamed from: p */
    public static C4000n0 m16800p(InputStream inputStream, String str) {
        return m16801q(inputStream, str, true);
    }

    /* renamed from: q */
    public static C4000n0 m16801q(InputStream inputStream, String str, boolean z11) {
        return m16805u(AbstractC19818x.m64016k(inputStream), str, z11);
    }

    /* renamed from: r */
    public static C4000n0 m16802r(JsonReader jsonReader, String str) {
        return m16803s(jsonReader, str, true);
    }

    /* renamed from: s */
    public static C4000n0 m16803s(JsonReader jsonReader, String str, boolean z11) {
        return m16804t(jsonReader, str, z11);
    }

    /* renamed from: t */
    public static C4000n0 m16804t(JsonReader jsonReader, String str, boolean z11) throws IOException {
        C3983i c3983i;
        try {
            if (str == null) {
                c3983i = null;
            } else {
                try {
                    c3983i = LottieCompositionCache.getInstance().get(str);
                } catch (Exception e11) {
                    C4000n0 c4000n0 = new C4000n0((Throwable) e11);
                    if (z11) {
                        AbstractC22418k.m71522c(jsonReader);
                    }
                    return c4000n0;
                }
            }
            if (c3983i != null) {
                C4000n0 c4000n02 = new C4000n0(c3983i);
                if (z11) {
                    AbstractC22418k.m71522c(jsonReader);
                }
                return c4000n02;
            }
            C3983i c3983iM70279a = AbstractC22042w.m70279a(jsonReader);
            if (str != null) {
                LottieCompositionCache.getInstance().put(str, c3983iM70279a);
            }
            C4000n0 c4000n03 = new C4000n0(c3983iM70279a);
            if (z11) {
                AbstractC22418k.m71522c(jsonReader);
            }
            return c4000n03;
        } catch (Throwable th2) {
            if (z11) {
                AbstractC22418k.m71522c(jsonReader);
            }
            throw th2;
        }
    }

    /* renamed from: u */
    public static C4000n0 m16805u(InterfaceC19802k0 interfaceC19802k0, String str, boolean z11) {
        return m16804t(JsonReader.m16732s(AbstractC19818x.m64009d(interfaceC19802k0)), str, z11);
    }

    /* renamed from: v */
    public static C4004p0 m16806v(Context context, int i11) {
        return m16807w(context, i11, m16784J(context, i11));
    }

    /* renamed from: w */
    public static C4004p0 m16807w(Context context, final int i11, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m16792h(str, new Callable() { // from class: com.airbnb.lottie.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC4015q.m16787c(weakReference, applicationContext, i11, str);
            }
        }, null);
    }

    /* renamed from: x */
    public static C4000n0 m16808x(Context context, int i11) {
        return m16809y(context, i11, m16784J(context, i11));
    }

    /* renamed from: y */
    public static C4000n0 m16809y(Context context, int i11, String str) {
        C3983i c3983i = str == null ? null : LottieCompositionCache.getInstance().get(str);
        if (c3983i != null) {
            return new C4000n0(c3983i);
        }
        try {
            InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(AbstractC19818x.m64016k(context.getResources().openRawResource(i11)));
            if (m16781G(interfaceC19785gM64009d).booleanValue()) {
                return m16776B(context, new ZipInputStream(interfaceC19785gM64009d.mo63812c2()), str);
            }
            if (!m16779E(interfaceC19785gM64009d).booleanValue()) {
                return m16802r(JsonReader.m16732s(interfaceC19785gM64009d), str);
            }
            try {
                return m16800p(new GZIPInputStream(interfaceC19785gM64009d.mo63812c2()), str);
            } catch (IOException e11) {
                return new C4000n0((Throwable) e11);
            }
        } catch (Resources.NotFoundException e12) {
            return new C4000n0((Throwable) e12);
        }
    }

    /* renamed from: z */
    public static C4004p0 m16810z(Context context, String str) {
        return m16775A(context, str, "url_" + str);
    }
}
