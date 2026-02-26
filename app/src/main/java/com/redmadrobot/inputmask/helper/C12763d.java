package com.redmadrobot.inputmask.helper;

import com.redmadrobot.inputmask.helper.Mask;
import com.redmadrobot.inputmask.model.CaretString;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.redmadrobot.inputmask.helper.d */
/* loaded from: classes5.dex */
public final class C12763d extends Mask {

    /* renamed from: e */
    public static final a f38492e = new a(null);

    /* renamed from: f */
    public static final Map f38493f = new HashMap();

    /* renamed from: com.redmadrobot.inputmask.helper.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C12763d m46559a(String format, List customNotations) {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(customNotations, "customNotations");
            C12763d c12763d = (C12763d) C12763d.f38493f.get(AbstractC12764e.m46561b(format));
            if (c12763d != null) {
                return c12763d;
            }
            C12763d c12763d2 = new C12763d(format, customNotations);
            C12763d.f38493f.put(AbstractC12764e.m46561b(format), c12763d2);
            return c12763d2;
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12763d(String format, List customNotations) {
        super(AbstractC12764e.m46561b(format), customNotations);
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(customNotations, "customNotations");
    }

    @Override // com.redmadrobot.inputmask.helper.Mask
    /* renamed from: b */
    public Mask.C12759b mo46536b(CaretString text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return super.mo46536b(text.reversed()).m46547e();
    }

    @Override // com.redmadrobot.inputmask.helper.Mask
    /* renamed from: c */
    public C12760a mo46537c(CaretString text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new C12762c(text);
    }
}
