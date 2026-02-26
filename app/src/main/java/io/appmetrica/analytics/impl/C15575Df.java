package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: io.appmetrica.analytics.impl.Df */
/* loaded from: classes6.dex */
public final class C15575Df implements Converter {

    /* renamed from: a */
    public final C16661vi f46008a;

    /* renamed from: b */
    public final C16403la f46009b;

    /* renamed from: c */
    public final C16403la f46010c;

    public C15575Df() {
        this(new C16661vi(), new C16403la(100), new C16403la(2048));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16135ai fromModel(@NonNull C16036Wf c16036Wf) {
        C16135ai c16135aiFromModel;
        C16451n8 c16451n8 = new C16451n8();
        C15780Lm c15780LmMo54208a = this.f46009b.mo54208a(c16036Wf.f47025a);
        c16451n8.f48233a = StringUtils.getUTF8Bytes((String) c15780LmMo54208a.f46474a);
        C15780Lm c15780LmMo54208a2 = this.f46010c.mo54208a(c16036Wf.f47026b);
        c16451n8.f48234b = StringUtils.getUTF8Bytes((String) c15780LmMo54208a2.f46474a);
        C16761zi c16761zi = c16036Wf.f47027c;
        if (c16761zi != null) {
            c16135aiFromModel = this.f46008a.fromModel(c16761zi);
            c16451n8.f48235c = (C16476o8) c16135aiFromModel.f47327a;
        } else {
            c16135aiFromModel = null;
        }
        return new C16135ai(c16451n8, new C15488A3(C15488A3.m53622b(c15780LmMo54208a, c15780LmMo54208a2, c16135aiFromModel)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C15575Df(C16661vi c16661vi, C16403la c16403la, C16403la c16403la2) {
        this.f46008a = c16661vi;
        this.f46009b = c16403la;
        this.f46010c = c16403la2;
    }

    @NonNull
    /* renamed from: a */
    public final C16036Wf m53738a(@NonNull C16135ai c16135ai) {
        throw new UnsupportedOperationException();
    }
}
