package androidx.core.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.AbstractC1602b;
import androidx.core.provider.FontsContractCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p767y2.C23109c;

/* renamed from: androidx.core.provider.b */
/* loaded from: classes.dex */
public abstract class AbstractC1602b {

    /* renamed from: a */
    public static final Comparator f6255a = new Comparator() { // from class: y2.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC1602b.m7121a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* renamed from: androidx.core.provider.b$a */
    public static class a {
        /* renamed from: a */
        public static Cursor m7128a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, Object obj) {
            return contentResolver.query(uri, strArr, str, strArr2, str2, (CancellationSignal) obj);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m7121a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            byte b12 = bArr2[i11];
            if (b11 != b12) {
                return b11 - b12;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static List m7122b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* renamed from: c */
    public static boolean m7123c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!Arrays.equals((byte[]) list.get(i11), (byte[]) list2.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static List m7124d(C23109c c23109c, Resources resources) {
        return c23109c.m73103b() != null ? c23109c.m73103b() : FontResourcesParserCompat.m6981c(resources, c23109c.m73104c());
    }

    /* renamed from: e */
    public static FontsContractCompat.C1599a m7125e(Context context, C23109c c23109c, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        ProviderInfo providerInfoM7126f = m7126f(context.getPackageManager(), c23109c, context.getResources());
        return providerInfoM7126f == null ? FontsContractCompat.C1599a.m7109a(1, null) : FontsContractCompat.C1599a.m7109a(0, m7127g(context, c23109c, providerInfoM7126f.authority, cancellationSignal));
    }

    /* renamed from: f */
    public static ProviderInfo m7126f(PackageManager packageManager, C23109c c23109c, Resources resources) throws PackageManager.NameNotFoundException {
        String strM73106e = c23109c.m73106e();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM73106e, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + strM73106e);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(c23109c.m73107f())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + strM73106e + ", but package was not " + c23109c.m73107f());
        }
        List listM7122b = m7122b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
        Collections.sort(listM7122b, f6255a);
        List listM7124d = m7124d(c23109c, resources);
        for (int i11 = 0; i11 < listM7124d.size(); i11++) {
            ArrayList arrayList = new ArrayList((Collection) listM7124d.get(i11));
            Collections.sort(arrayList, f6255a);
            if (m7123c(listM7122b, arrayList)) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.core.provider.FontsContractCompat.C1600b[] m7127g(android.content.Context r16, p767y2.C23109c r17, java.lang.String r18, android.os.CancellationSignal r19) {
        /*
            r0 = r18
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.net.Uri$Builder r2 = new android.net.Uri$Builder
            r2.<init>()
            java.lang.String r3 = "content"
            android.net.Uri$Builder r2 = r2.scheme(r3)
            android.net.Uri$Builder r2 = r2.authority(r0)
            android.net.Uri r5 = r2.build()
            android.net.Uri$Builder r2 = new android.net.Uri$Builder
            r2.<init>()
            android.net.Uri$Builder r2 = r2.scheme(r3)
            android.net.Uri$Builder r0 = r2.authority(r0)
            java.lang.String r2 = "file"
            android.net.Uri$Builder r0 = r0.appendPath(r2)
            android.net.Uri r0 = r0.build()
            r2 = 0
            java.lang.String r6 = "_id"
            java.lang.String r7 = "file_id"
            java.lang.String r8 = "font_ttc_index"
            java.lang.String r9 = "font_variation_settings"
            java.lang.String r10 = "font_weight"
            java.lang.String r11 = "font_italic"
            java.lang.String r12 = "result_code"
            java.lang.String[] r6 = new java.lang.String[]{r6, r7, r8, r9, r10, r11, r12}     // Catch: java.lang.Throwable -> L98
            android.content.ContentResolver r4 = r16.getContentResolver()     // Catch: java.lang.Throwable -> L98
            java.lang.String r7 = "query = ?"
            java.lang.String r3 = r17.m73108g()     // Catch: java.lang.Throwable -> L98
            java.lang.String[] r8 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L98
            r9 = 0
            r10 = r19
            android.database.Cursor r2 = androidx.core.provider.AbstractC1602b.a.m7128a(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L98
            if (r2 == 0) goto Ld3
            int r4 = r2.getCount()     // Catch: java.lang.Throwable -> L98
            if (r4 <= 0) goto Ld3
            java.lang.String r1 = "result_code"
            int r1 = r2.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L98
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L98
            r4.<init>()     // Catch: java.lang.Throwable -> L98
            java.lang.String r6 = "_id"
            int r6 = r2.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L98
            java.lang.String r7 = "file_id"
            int r7 = r2.getColumnIndex(r7)     // Catch: java.lang.Throwable -> L98
            java.lang.String r8 = "font_ttc_index"
            int r8 = r2.getColumnIndex(r8)     // Catch: java.lang.Throwable -> L98
            java.lang.String r9 = "font_weight"
            int r9 = r2.getColumnIndex(r9)     // Catch: java.lang.Throwable -> L98
            java.lang.String r10 = "font_italic"
            int r10 = r2.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L98
        L8a:
            boolean r11 = r2.moveToNext()     // Catch: java.lang.Throwable -> L98
            if (r11 == 0) goto Ld2
            r11 = -1
            if (r1 == r11) goto L9a
            int r12 = r2.getInt(r1)     // Catch: java.lang.Throwable -> L98
            goto L9b
        L98:
            r0 = move-exception
            goto Le2
        L9a:
            r12 = 0
        L9b:
            if (r8 == r11) goto La2
            int r13 = r2.getInt(r8)     // Catch: java.lang.Throwable -> L98
            goto La3
        La2:
            r13 = 0
        La3:
            if (r7 != r11) goto Lae
            long r14 = r2.getLong(r6)     // Catch: java.lang.Throwable -> L98
            android.net.Uri r14 = android.content.ContentUris.withAppendedId(r5, r14)     // Catch: java.lang.Throwable -> L98
            goto Lb6
        Lae:
            long r14 = r2.getLong(r7)     // Catch: java.lang.Throwable -> L98
            android.net.Uri r14 = android.content.ContentUris.withAppendedId(r0, r14)     // Catch: java.lang.Throwable -> L98
        Lb6:
            if (r9 == r11) goto Lbd
            int r15 = r2.getInt(r9)     // Catch: java.lang.Throwable -> L98
            goto Lbf
        Lbd:
            r15 = 400(0x190, float:5.6E-43)
        Lbf:
            if (r10 == r11) goto Lc9
            int r11 = r2.getInt(r10)     // Catch: java.lang.Throwable -> L98
            r3 = 1
            if (r11 != r3) goto Lc9
            goto Lca
        Lc9:
            r3 = 0
        Lca:
            androidx.core.provider.FontsContractCompat$b r3 = androidx.core.provider.FontsContractCompat.C1600b.m7112a(r14, r13, r15, r3, r12)     // Catch: java.lang.Throwable -> L98
            r4.add(r3)     // Catch: java.lang.Throwable -> L98
            goto L8a
        Ld2:
            r1 = r4
        Ld3:
            if (r2 == 0) goto Ld8
            r2.close()
        Ld8:
            r0 = 0
            androidx.core.provider.FontsContractCompat$b[] r0 = new androidx.core.provider.FontsContractCompat.C1600b[r0]
            java.lang.Object[] r0 = r1.toArray(r0)
            androidx.core.provider.FontsContractCompat$b[] r0 = (androidx.core.provider.FontsContractCompat.C1600b[]) r0
            return r0
        Le2:
            if (r2 == 0) goto Le7
            r2.close()
        Le7:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.AbstractC1602b.m7127g(android.content.Context, y2.c, java.lang.String, android.os.CancellationSignal):androidx.core.provider.FontsContractCompat$b[]");
    }
}
