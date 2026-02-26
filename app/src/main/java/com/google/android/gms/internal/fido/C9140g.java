package com.google.android.gms.internal.fido;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.fido.g */
/* loaded from: classes5.dex */
public final class C9140g {

    /* renamed from: a */
    public final String f28833a;

    /* renamed from: b */
    public final C9138e f28834b;

    /* renamed from: c */
    public C9138e f28835c;

    public /* synthetic */ C9140g(String str, AbstractC9139f abstractC9139f) {
        C9138e c9138e = new C9138e(null);
        this.f28834b = c9138e;
        this.f28835c = c9138e;
        str.getClass();
        this.f28833a = str;
    }

    /* renamed from: a */
    public final C9140g m34641a(String str, int i11) {
        String strValueOf = String.valueOf(i11);
        C9136c c9136c = new C9136c(null);
        this.f28835c.f28832c = c9136c;
        this.f28835c = c9136c;
        c9136c.f28831b = strValueOf;
        c9136c.f28830a = "errorCode";
        return this;
    }

    /* renamed from: b */
    public final C9140g m34642b(String str, Object obj) {
        C9138e c9138e = new C9138e(null);
        this.f28835c.f28832c = c9138e;
        this.f28835c = c9138e;
        c9138e.f28831b = obj;
        c9138e.f28830a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f28833a);
        sb2.append('{');
        C9138e c9138e = this.f28834b.f28832c;
        String str = "";
        while (c9138e != null) {
            Object obj = c9138e.f28831b;
            sb2.append(str);
            String str2 = c9138e.f28830a;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            }
            c9138e = c9138e.f28832c;
            str = AVFSCacheConstants.COMMA_SEP;
        }
        sb2.append('}');
        return sb2.toString();
    }
}
