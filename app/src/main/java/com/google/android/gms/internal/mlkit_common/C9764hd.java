package com.google.android.gms.internal.mlkit_common;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.mlkit_common.hd */
/* loaded from: classes5.dex */
public final class C9764hd {

    /* renamed from: a */
    public final String f29842a;

    /* renamed from: b */
    public final C9749gd f29843b;

    /* renamed from: c */
    public C9749gd f29844c;

    public /* synthetic */ C9764hd(String str, AbstractC9719ed abstractC9719ed) {
        C9749gd c9749gd = new C9749gd(null);
        this.f29843b = c9749gd;
        this.f29844c = c9749gd;
        str.getClass();
        this.f29842a = str;
    }

    /* renamed from: a */
    public final C9764hd m36345a(String str, Object obj) {
        C9749gd c9749gd = new C9749gd(null);
        this.f29844c.f29734c = c9749gd;
        this.f29844c = c9749gd;
        c9749gd.f29733b = obj;
        c9749gd.f29732a = str;
        return this;
    }

    /* renamed from: b */
    public final C9764hd m36346b(String str, boolean z11) {
        String strValueOf = String.valueOf(z11);
        C9734fd c9734fd = new C9734fd(null);
        this.f29844c.f29734c = c9734fd;
        this.f29844c = c9734fd;
        c9734fd.f29733b = strValueOf;
        c9734fd.f29732a = "isManifestFile";
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f29842a);
        sb2.append('{');
        C9749gd c9749gd = this.f29843b.f29734c;
        String str = "";
        while (c9749gd != null) {
            Object obj = c9749gd.f29733b;
            sb2.append(str);
            String str2 = c9749gd.f29732a;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            }
            c9749gd = c9749gd.f29734c;
            str = AVFSCacheConstants.COMMA_SEP;
        }
        sb2.append('}');
        return sb2.toString();
    }
}
