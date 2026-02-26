package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.vi */
/* loaded from: classes6.dex */
public final class C16661vi implements Converter {

    /* renamed from: a */
    public final C15843Od f48788a;

    /* renamed from: b */
    public final C15761L3 f48789b;

    /* renamed from: c */
    public final C16403la f48790c;

    /* renamed from: d */
    public final C16403la f48791d;

    public C16661vi() {
        this(new C15843Od(), new C15761L3(), new C16403la(100), new C16403la(1000));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16135ai fromModel(@NonNull C16761zi c16761zi) {
        C16135ai c16135aiFromModel;
        C16476o8 c16476o8 = new C16476o8();
        C15780Lm c15780LmMo54208a = this.f48790c.mo54208a(c16761zi.f48931a);
        c16476o8.f48286a = StringUtils.getUTF8Bytes((String) c15780LmMo54208a.f46474a);
        List<String> list = c16761zi.f48932b;
        C16135ai c16135aiFromModel2 = null;
        if (list != null) {
            c16135aiFromModel = this.f48789b.fromModel(list);
            c16476o8.f48287b = (C16201d8) c16135aiFromModel.f47327a;
        } else {
            c16135aiFromModel = null;
        }
        C15780Lm c15780LmMo54208a2 = this.f48791d.mo54208a(c16761zi.f48933c);
        c16476o8.f48288c = StringUtils.getUTF8Bytes((String) c15780LmMo54208a2.f46474a);
        Map<String, String> map = c16761zi.f48934d;
        if (map != null) {
            c16135aiFromModel2 = this.f48788a.fromModel(map);
            c16476o8.f48289d = (C16351j8) c16135aiFromModel2.f47327a;
        }
        return new C16135ai(c16476o8, new C15488A3(C15488A3.m53622b(c15780LmMo54208a, c16135aiFromModel, c15780LmMo54208a2, c16135aiFromModel2)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16661vi(C15843Od c15843Od, C15761L3 c15761l3, C16403la c16403la, C16403la c16403la2) {
        this.f48788a = c15843Od;
        this.f48789b = c15761l3;
        this.f48790c = c16403la;
        this.f48791d = c16403la2;
    }

    @NonNull
    /* renamed from: a */
    public final C16761zi m55528a(@NonNull C16135ai c16135ai) {
        throw new UnsupportedOperationException();
    }
}
