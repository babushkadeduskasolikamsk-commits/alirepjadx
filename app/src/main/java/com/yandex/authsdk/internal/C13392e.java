package com.yandex.authsdk.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.yandex.authsdk.YandexAuthOptions;
import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import k60.C17692d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* renamed from: com.yandex.authsdk.internal.e */
/* loaded from: classes5.dex */
public final class C13392e {

    /* renamed from: d */
    public static final a f40076d = new a(null);

    /* renamed from: e */
    public static final String f40077e = C13392e.class.getSimpleName();

    /* renamed from: f */
    public static final List f40078f = CollectionsKt.listOf((Object[]) new String[]{"com.yandex.browser", "ru.yandex.searchplugin", "com.yandex.searchapp", "ru.yandex.taxi", "ru.yandex.mail", "ru.yandex.disk", "com.yandex.bank", "ru.yandex.key", "ru.yandex.auth.client"});

    /* renamed from: a */
    public final String f40079a;

    /* renamed from: b */
    public final PackageManager f40080b;

    /* renamed from: c */
    public final YandexAuthOptions f40081c;

    /* renamed from: com.yandex.authsdk.internal.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final String m47844b(byte[] bArr) {
            BigInteger bigInteger = new BigInteger(1, bArr);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%0" + (bArr.length << 1) + 'X', Arrays.copyOf(new Object[]{bigInteger}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            return str;
        }

        public a() {
        }
    }

    /* renamed from: com.yandex.authsdk.internal.e$b */
    public static final class b {

        /* renamed from: a */
        public final String f40082a;

        /* renamed from: b */
        public final int f40083b;

        /* renamed from: c */
        public final float f40084c;

        /* renamed from: d */
        public final float f40085d;

        public b(String packageName, int i11, float f11, int i12) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.f40082a = packageName;
            this.f40083b = i11;
            this.f40084c = f11;
            this.f40085d = i12;
        }

        /* renamed from: a */
        public final float m47845a() {
            return this.f40085d;
        }

        /* renamed from: b */
        public final float m47846b() {
            return this.f40084c;
        }

        /* renamed from: c */
        public final String m47847c() {
            return this.f40082a;
        }
    }

    public C13392e(String myPackageName, PackageManager packageManager, YandexAuthOptions options) {
        Intrinsics.checkNotNullParameter(myPackageName, "myPackageName");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f40079a = myPackageName;
        this.f40080b = packageManager;
        this.f40081c = options;
    }

    /* renamed from: a */
    public final List m47839a(String str) {
        try {
            List listM47822b = AbstractC13388a.m47822b(this.f40080b, str);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM47822b, 10));
            Iterator it = listM47822b.iterator();
            while (it.hasNext()) {
                arrayList.add(f40076d.m47844b((byte[]) it.next()));
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e11) {
            C13391d c13391d = C13391d.f40075a;
            YandexAuthOptions yandexAuthOptions = this.f40081c;
            String TAG = f40077e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            c13391d.m47838b(yandexAuthOptions, TAG, "Error getting fingerprint", e11);
            return null;
        } catch (NoSuchAlgorithmException e12) {
            C13391d c13391d2 = C13391d.f40075a;
            YandexAuthOptions yandexAuthOptions2 = this.f40081c;
            String TAG2 = f40077e;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            c13391d2.m47838b(yandexAuthOptions2, TAG2, "Error getting fingerprint", e12);
            return null;
        }
    }

    /* renamed from: b */
    public final b m47840b() {
        b bVar = null;
        for (b bVar2 : m47841c()) {
            if (bVar == null || bVar2.m47846b() > bVar.m47846b() || bVar2.m47845a() > bVar.m47845a()) {
                bVar = bVar2;
            }
        }
        return bVar;
    }

    /* renamed from: c */
    public final List m47841c() {
        ArrayList arrayList = new ArrayList();
        for (ApplicationInfo applicationInfo : AbstractC13388a.m47823c(this.f40080b, 128L)) {
            if (!TextUtils.equals(applicationInfo.packageName, this.f40079a) && f40078f.contains(applicationInfo.packageName) && applicationInfo.enabled) {
                Bundle bundle = applicationInfo.metaData;
                String packageName = applicationInfo.packageName;
                if (bundle != null && bundle.containsKey("com.yandex.auth.LOGIN_SDK_VERSION") && bundle.containsKey("com.yandex.auth.VERSION")) {
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    List listM47839a = m47839a(packageName);
                    if (listM47839a != null && listM47839a.contains("5D224274D9377C35DA777AD934C65C8CCA6E7A20")) {
                        PackageManager packageManager = this.f40080b;
                        String str = applicationInfo.packageName;
                        Intrinsics.checkNotNullExpressionValue(str, "applicationInfo.packageName");
                        if (m47842d(packageManager, str)) {
                            arrayList.add(new b(packageName, bundle.getInt("com.yandex.auth.LOGIN_SDK_VERSION"), bundle.getFloat("com.yandex.auth.VERSION"), bundle.getInt("com.yandex.auth.INTERNAL_VERSION", -1)));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public final boolean m47842d(PackageManager packageManager, String str) {
        return !AbstractC13388a.m47828h(packageManager, C17692d.f52520e.m57631a(str), 0L, 2, null).isEmpty();
    }
}
