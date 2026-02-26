package com.aliexpress.aer.webview.domain.usecase;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p676vh.InterfaceC22501b;
import p676vh.InterfaceC22502c;
import p676vh.InterfaceC22504e;
import p676vh.InterfaceC22506g;
import p709wh.AbstractC22757b;
import p745xh.C22991a;
import ua0.C22101f;
import ua0.C22180v2;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.c */
/* loaded from: classes4.dex */
public final class C7546c {

    /* renamed from: b */
    public static final a f23412b = new a(null);

    /* renamed from: a */
    public final InterfaceC22502c f23413a = C22991a.f68269m.mo71811a(new InterfaceC22504e.a("edge_to_edge_url_blocklist", null, new b("edge_to_edge_url_blocklist")));

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.c$b */
    public static final class b implements InterfaceC22501b {

        /* renamed from: a */
        public final /* synthetic */ String f23414a;

        public b(String str) {
            this.f23414a = str;
        }

        @Override // p676vh.InterfaceC22501b
        /* renamed from: a */
        public final Object mo21435a(InterfaceC22506g DynamicConfigEntryRequest) {
            Intrinsics.checkNotNullParameter(DynamicConfigEntryRequest, "$this$DynamicConfigEntryRequest");
            return AbstractC22757b.m72411b(DynamicConfigEntryRequest, this.f23414a, new C22101f(C22180v2.f65818a));
        }
    }

    /* renamed from: a */
    public final boolean m28595a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        String str = uri.getHost() + uri.getPath();
        List list = (List) this.f23413a.getValue();
        if (list != null) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }
}
