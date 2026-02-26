package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Ze */
/* loaded from: classes6.dex */
public final class C16107Ze implements Converter {

    /* renamed from: a */
    public final C15843Od f47249a;

    /* renamed from: b */
    public final C15939Se f47250b;

    /* renamed from: c */
    public final C15761L3 f47251c;

    /* renamed from: d */
    public final C16208df f47252d;

    /* renamed from: e */
    public final C16403la f47253e;

    /* renamed from: f */
    public final C16403la f47254f;

    public C16107Ze() {
        this(new C15843Od(), new C15939Se(), new C15761L3(), new C16208df(), new C16403la(100), new C16403la(1000));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16135ai fromModel(@NonNull C16183cf c16183cf) {
        C16135ai c16135aiFromModel;
        C16135ai c16135aiFromModel2;
        C16135ai c16135aiM54234a;
        C16135ai c16135aiM54234a2;
        C16401l8 c16401l8 = new C16401l8();
        C15780Lm c15780LmMo54208a = this.f47253e.mo54208a(c16183cf.f47472a);
        c16401l8.f48085a = StringUtils.getUTF8Bytes((String) c15780LmMo54208a.f46474a);
        C15780Lm c15780LmMo54208a2 = this.f47254f.mo54208a(c16183cf.f47473b);
        c16401l8.f48086b = StringUtils.getUTF8Bytes((String) c15780LmMo54208a2.f46474a);
        List<String> list = c16183cf.f47474c;
        C16135ai c16135aiFromModel3 = null;
        if (list != null) {
            c16135aiFromModel = this.f47251c.fromModel(list);
            c16401l8.f48087c = (C16201d8) c16135aiFromModel.f47327a;
        } else {
            c16135aiFromModel = null;
        }
        Map<String, String> map = c16183cf.f47475d;
        if (map != null) {
            c16135aiFromModel2 = this.f47249a.fromModel(map);
            c16401l8.f48088d = (C16351j8) c16135aiFromModel2.f47327a;
        } else {
            c16135aiFromModel2 = null;
        }
        C15987Ue c15987Ue = c16183cf.f47476e;
        if (c15987Ue != null) {
            c16135aiM54234a = this.f47250b.fromModel(c15987Ue);
            c16401l8.f48089e = (C16376k8) c16135aiM54234a.f47327a;
        } else {
            c16135aiM54234a = null;
        }
        C15987Ue c15987Ue2 = c16183cf.f47477f;
        if (c15987Ue2 != null) {
            c16135aiM54234a2 = this.f47250b.fromModel(c15987Ue2);
            c16401l8.f48090f = (C16376k8) c16135aiM54234a2.f47327a;
        } else {
            c16135aiM54234a2 = null;
        }
        List<String> list2 = c16183cf.f47478g;
        if (list2 != null) {
            c16135aiFromModel3 = this.f47252d.fromModel(list2);
            c16401l8.f48091g = (C16426m8[]) c16135aiFromModel3.f47327a;
        }
        return new C16135ai(c16401l8, new C15488A3(C15488A3.m53622b(c15780LmMo54208a, c15780LmMo54208a2, c16135aiFromModel, c16135aiFromModel2, c16135aiM54234a, c16135aiM54234a2, c16135aiFromModel3)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16107Ze(C15843Od c15843Od, C15939Se c15939Se, C15761L3 c15761l3, C16208df c16208df, C16403la c16403la, C16403la c16403la2) {
        this.f47249a = c15843Od;
        this.f47250b = c15939Se;
        this.f47251c = c15761l3;
        this.f47252d = c16208df;
        this.f47253e = c16403la;
        this.f47254f = c16403la2;
    }

    @NonNull
    /* renamed from: a */
    public final C16183cf m54532a(@NonNull C16135ai c16135ai) {
        throw new UnsupportedOperationException();
    }
}
