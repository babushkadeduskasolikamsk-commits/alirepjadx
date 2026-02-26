package com.alibaba.aliexpress.masonry.track;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC2770e;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* renamed from: com.alibaba.aliexpress.masonry.track.e */
/* loaded from: classes.dex */
public class C4086e {

    /* renamed from: a */
    public final WeakReference f13905a;

    /* renamed from: b */
    public final String[] f13906b;

    public C4086e(InterfaceC4085d interfaceC4085d) {
        this.f13905a = new WeakReference(interfaceC4085d);
        String[] strArr = new String[4];
        this.f13906b = strArr;
        Arrays.fill(strArr, (Object) null);
    }

    /* renamed from: c */
    public static InterfaceC4085d m17157c(Activity activity) {
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        InterfaceC2770e lastValidFragment = TrackUtil.getLastValidFragment(((FragmentActivity) activity).m9661l1());
        if (!(lastValidFragment instanceof InterfaceC4085d)) {
            return null;
        }
        InterfaceC4085d interfaceC4085d = (InterfaceC4085d) lastValidFragment;
        if (interfaceC4085d.needTrack()) {
            return interfaceC4085d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static InterfaceC4085d m17158d(InterfaceC4085d interfaceC4085d) {
        if (interfaceC4085d != 0 && interfaceC4085d.needTrack()) {
            return interfaceC4085d;
        }
        if (interfaceC4085d instanceof FragmentActivity) {
            InterfaceC2770e lastValidFragment = TrackUtil.getLastValidFragment(((FragmentActivity) interfaceC4085d).m9661l1());
            if (!(lastValidFragment instanceof InterfaceC4085d)) {
                return null;
            }
            InterfaceC4085d interfaceC4085d2 = (InterfaceC4085d) lastValidFragment;
            if (interfaceC4085d2.needTrack()) {
                return interfaceC4085d2;
            }
            return null;
        }
        if (!(interfaceC4085d instanceof Fragment)) {
            return null;
        }
        LayoutInflater.Factory factoryM9576d2 = ((Fragment) interfaceC4085d).m9576d2();
        if (!(factoryM9576d2 instanceof InterfaceC4085d)) {
            return null;
        }
        InterfaceC4085d interfaceC4085d3 = (InterfaceC4085d) factoryM9576d2;
        if (interfaceC4085d3.needTrack()) {
            return interfaceC4085d3;
        }
        return null;
    }

    /* renamed from: k */
    public static void m17159k(InterfaceC4085d interfaceC4085d, String str, String str2) {
        InterfaceC4085d interfaceC4085dM17158d = m17158d(interfaceC4085d);
        if (interfaceC4085dM17158d == null || !interfaceC4085dM17158d.needTrack()) {
            return;
        }
        interfaceC4085dM17158d.mo17156r1().m17171o(str, str2);
    }

    /* renamed from: a */
    public final boolean m17160a() {
        return (TextUtils.isEmpty(this.f13906b[0]) || TextUtils.isEmpty(this.f13906b[1])) ? false : true;
    }

    /* renamed from: b */
    public void m17161b() {
        String[] strArr = this.f13906b;
        strArr[0] = null;
        strArr[1] = null;
        strArr[2] = null;
        strArr[3] = null;
    }

    /* renamed from: e */
    public String m17162e() {
        StringBuilder sb2 = new StringBuilder(20);
        if (!m17160a()) {
            m17170n();
        }
        sb2.append(m17168l(this.f13906b[0]));
        sb2.append(".");
        sb2.append(m17168l(this.f13906b[1]));
        sb2.append(".");
        sb2.append(m17168l(this.f13906b[2]));
        sb2.append(".");
        sb2.append(m17168l(this.f13906b[3]));
        return sb2.toString();
    }

    /* renamed from: f */
    public String m17163f() {
        StringBuilder sb2 = new StringBuilder(20);
        if (!m17160a()) {
            m17170n();
        }
        sb2.append(m17168l(this.f13906b[0]));
        sb2.append(".");
        sb2.append(m17168l(this.f13906b[1]));
        sb2.append(".");
        sb2.append(m17168l(this.f13906b[2]));
        sb2.append(".");
        sb2.append(m17168l(this.f13906b[3]));
        return sb2.toString();
    }

    /* renamed from: g */
    public String m17164g(String str, String str2, boolean z11) {
        StringBuilder sb2 = new StringBuilder(20);
        if (z11) {
            m17159k((InterfaceC4085d) this.f13905a.get(), str, str2);
        }
        sb2.append(m17168l(this.f13906b[0]));
        sb2.append(".");
        sb2.append(m17168l(this.f13906b[1]));
        sb2.append(".");
        sb2.append(m17168l(str));
        sb2.append(".");
        sb2.append(m17168l(str2));
        return sb2.toString();
    }

    /* renamed from: h */
    public final InterfaceC4085d m17165h() {
        WeakReference weakReference = this.f13905a;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return (InterfaceC4085d) this.f13905a.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007d A[ADDED_TO_REGION] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m17166i(com.alibaba.aliexpress.masonry.track.InterfaceC4085d r9) {
        /*
            r8 = this;
            java.lang.String r0 = "_"
            java.lang.String r1 = "?"
            java.lang.String r2 = "https://"
            java.lang.String r3 = "http://"
            if (r9 == 0) goto L88
            boolean r4 = r9.needTrack()
            if (r4 == 0) goto L88
            java.lang.String r4 = r9.getSPM_B()
            if (r4 == 0) goto L1b
            java.lang.String r9 = r9.getSPM_B()
            return r9
        L1b:
            java.lang.String r4 = r9.getPage()
            if (r4 == 0) goto L88
            r5 = 0
            boolean r6 = r4.contains(r3)     // Catch: java.lang.Exception -> L68
            r7 = 1
            if (r6 == 0) goto L37
            int r3 = r4.indexOf(r3)     // Catch: java.lang.Exception -> L35
            int r3 = r3 + 7
            java.lang.String r4 = r4.substring(r3)     // Catch: java.lang.Exception -> L35
            r3 = 1
            goto L38
        L35:
            r0 = move-exception
            goto L6a
        L37:
            r3 = 0
        L38:
            boolean r6 = r4.contains(r2)     // Catch: java.lang.Exception -> L65
            if (r6 == 0) goto L49
            int r2 = r4.indexOf(r2)     // Catch: java.lang.Exception -> L35
            int r2 = r2 + 7
            java.lang.String r4 = r4.substring(r2)     // Catch: java.lang.Exception -> L35
            goto L4a
        L49:
            r7 = r3
        L4a:
            boolean r2 = r4.contains(r1)     // Catch: java.lang.Exception -> L35
            if (r2 == 0) goto L58
            int r1 = r4.indexOf(r1)     // Catch: java.lang.Exception -> L35
            java.lang.String r4 = r4.substring(r5, r1)     // Catch: java.lang.Exception -> L35
        L58:
            java.lang.String r1 = "\\."
            java.lang.String r1 = r4.replaceAll(r1, r0)     // Catch: java.lang.Exception -> L35
            java.lang.String r2 = "/"
            java.lang.String r9 = r1.replaceAll(r2, r0)     // Catch: java.lang.Exception -> L35
            goto L75
        L65:
            r0 = move-exception
            r7 = r3
            goto L6a
        L68:
            r0 = move-exception
            r7 = 0
        L6a:
            java.lang.String r1 = ""
            java.lang.Object[] r2 = new java.lang.Object[r5]
            com.aliexpress.service.utils.AbstractC8190i.m30866d(r1, r0, r2)
            java.lang.String r9 = r9.getPage()
        L75:
            int r0 = r9.length()
            r1 = 19
            if (r0 <= r1) goto L83
            if (r7 != 0) goto L83
            java.lang.String r9 = r9.substring(r5, r1)
        L83:
            java.lang.String r9 = r9.toLowerCase()
            return r9
        L88:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpress.masonry.track.C4086e.m17166i(com.alibaba.aliexpress.masonry.track.d):java.lang.String");
    }

    /* renamed from: j */
    public void m17167j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length >= 4) {
            this.f13906b[0] = m17168l(strArrSplit[0]);
            this.f13906b[1] = m17168l(strArrSplit[1]);
            this.f13906b[2] = m17168l(strArrSplit[2]);
            this.f13906b[3] = m17168l(strArrSplit[3]);
        }
    }

    /* renamed from: l */
    public final String m17168l(String str) {
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    /* renamed from: m */
    public void m17169m(String str) {
        InterfaceC4085d interfaceC4085dM17165h = m17165h();
        if (interfaceC4085dM17165h == null) {
            return;
        }
        this.f13906b[0] = m17168l(interfaceC4085dM17165h.mo17154B0());
        this.f13906b[1] = m17168l(m17166i(interfaceC4085dM17165h));
        this.f13906b[2] = m17168l(str);
    }

    /* renamed from: n */
    public void m17170n() {
        String[] strArr = this.f13906b;
        String str = null;
        String str2 = (strArr == null || strArr.length != 4) ? null : strArr[2];
        if (strArr != null && strArr.length == 4) {
            str = strArr[3];
        }
        m17171o(str2, str);
    }

    /* renamed from: o */
    public void m17171o(String str, String str2) {
        InterfaceC4085d interfaceC4085dM17165h = m17165h();
        if (interfaceC4085dM17165h == null) {
            return;
        }
        this.f13906b[0] = m17168l(interfaceC4085dM17165h.mo17154B0());
        this.f13906b[1] = m17168l(m17166i(interfaceC4085dM17165h));
        this.f13906b[2] = m17168l(str);
        this.f13906b[3] = m17168l(str2);
    }

    /* renamed from: p */
    public void m17172p(String str) {
        InterfaceC4085d interfaceC4085dM17165h = m17165h();
        if (interfaceC4085dM17165h == null) {
            return;
        }
        this.f13906b[0] = m17168l(interfaceC4085dM17165h.mo17154B0());
        this.f13906b[1] = m17168l(m17166i(interfaceC4085dM17165h));
        this.f13906b[3] = m17168l(str);
    }
}
