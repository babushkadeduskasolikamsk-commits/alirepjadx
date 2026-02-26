package ru.mail.libverify.p568c;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.util.Base64;
import hh0.AbstractC15131a;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import pf0.C20176a;
import ru.mail.libverify.ipc.IpcMessageService;

/* renamed from: ru.mail.libverify.c.a */
/* loaded from: classes6.dex */
public final class C21116a extends ContextWrapper {

    /* renamed from: a */
    public final Lazy f62757a;

    /* renamed from: b */
    public final Lazy f62758b;

    @SourceDebugExtension({"SMAP\nAppSignatureHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSignatureHelper.kt\nru/mail/libverify/api/AppSignatureHelper$allAppsSignatures$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,101:1\n1855#2:102\n1856#2:105\n13309#3,2:103\n*S KotlinDebug\n*F\n+ 1 AppSignatureHelper.kt\nru/mail/libverify/api/AppSignatureHelper$allAppsSignatures$2\n*L\n54#1:102\n54#1:105\n59#1:103,2\n*E\n"})
    /* renamed from: ru.mail.libverify.c.a$a */
    public static final class a extends Lambda implements Function0<ArrayList<C20176a>> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<C20176a> invoke() throws NoSuchAlgorithmException {
            Signature[] signatureArr;
            List<ResolveInfo> listQueryIntentServices = C21116a.this.getPackageManager().queryIntentServices(new Intent(IpcMessageService.class.getName()), 0);
            ArrayList<C20176a> arrayList = new ArrayList<>();
            C21116a c21116a = C21116a.this;
            Iterator<T> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ApplicationInfo applicationInfo = ((ResolveInfo) it.next()).serviceInfo.applicationInfo;
                String str = applicationInfo.packageName;
                if (!Intrinsics.areEqual(str, c21116a.getPackageName()) && (signatureArr = c21116a.getPackageManager().getPackageInfo(str, 64).signatures) != null) {
                    for (Signature signature : signatureArr) {
                        String string = c21116a.getPackageManager().getApplicationLabel(applicationInfo).toString();
                        String strM67758a = C21116a.m67758a(c21116a, str, signature.toCharsString());
                        if (strM67758a == null) {
                            strM67758a = "";
                        }
                        arrayList.add(new C20176a(string, strM67758a));
                    }
                }
            }
            return arrayList;
        }
    }

    @SourceDebugExtension({"SMAP\nAppSignatureHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSignatureHelper.kt\nru/mail/libverify/api/AppSignatureHelper$appSignatures$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,101:1\n13309#2,2:102\n*S KotlinDebug\n*F\n+ 1 AppSignatureHelper.kt\nru/mail/libverify/api/AppSignatureHelper$appSignatures$2\n*L\n35#1:102,2\n*E\n"})
    /* renamed from: ru.mail.libverify.c.a$b */
    public static final class b extends Lambda implements Function0<ArrayList<String>> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArrayList<String> invoke() throws NoSuchAlgorithmException {
            ArrayList<String> arrayList = new ArrayList<>();
            try {
                C21116a c21116a = C21116a.this;
                Signature[] signatureArr = c21116a.getPackageManager().getPackageInfo(c21116a.getPackageName(), 64).signatures;
                if (signatureArr != null) {
                    C21116a c21116a2 = C21116a.this;
                    for (Signature signature : signatureArr) {
                        String strM67758a = C21116a.m67758a(c21116a2, c21116a2.getPackageName(), signature.toCharsString());
                        if (strM67758a != null) {
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            arrayList.add(String.format("%s", Arrays.copyOf(new Object[]{strM67758a}, 1)));
                        }
                    }
                }
                return arrayList;
            } catch (PackageManager.NameNotFoundException e11) {
                AbstractC15131a.m52858g("AppSignatureHelper", "Unable to find package to obtain hash.", e11);
                return arrayList;
            }
        }
    }

    public C21116a(Context context) {
        super(context);
        this.f62757a = LazyKt.lazy(new b());
        this.f62758b = LazyKt.lazy(new a());
    }

    /* renamed from: a */
    public static final String m67758a(C21116a c21116a, String str, String str2) throws NoSuchAlgorithmException {
        c21116a.getClass();
        String str3 = str + ' ' + str2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str3.getBytes(StandardCharsets.UTF_8));
            String strSubstring = Base64.encodeToString(ArraysKt.copyOfRange(messageDigest.digest(), 0, 9), 3).substring(0, 11);
            AbstractC15131a.m52853b("AppSignatureHelper", "pkg: " + str + " -- hash: " + strSubstring);
            return strSubstring;
        } catch (NoSuchAlgorithmException e11) {
            AbstractC15131a.m52858g("AppSignatureHelper", "hash:NoSuchAlgorithm", e11);
            return null;
        }
    }

    /* renamed from: b */
    public final ArrayList m67759b() {
        return (ArrayList) this.f62758b.getValue();
    }
}
