package p808z8;

import p773y8.C23156d;
import p808z8.C23353d;

/* renamed from: z8.b */
/* loaded from: classes4.dex */
public class C23351b implements C23353d.a {
    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        boolean z11;
        if ("sw_plugin".equalsIgnoreCase(str)) {
            try {
                z11 = Boolean.parseBoolean(str2);
            } catch (Exception e11) {
                e11.printStackTrace();
                z11 = false;
            }
            if (z11) {
                C23156d.m73331o().m73376l0();
            }
        }
    }
}
