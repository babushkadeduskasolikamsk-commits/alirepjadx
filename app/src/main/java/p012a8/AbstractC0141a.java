package p012a8;

import android.content.Context;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import p197ev.InterfaceC14304h;

/* renamed from: a8.a */
/* loaded from: classes4.dex */
public abstract class AbstractC0141a {

    /* renamed from: a */
    public static AbstractC0141a f304a = C0149i.f321j;

    /* renamed from: b */
    public static AbstractC0141a f305b = C0148h.f320j;

    /* renamed from: c */
    public static AbstractC0141a f306c = C0147g.f319j;

    /* renamed from: d */
    public static AbstractC0141a f307d = C0145e.f317j;

    /* renamed from: e */
    public static AbstractC0141a f308e = C0146f.f318j;

    /* renamed from: f */
    public static AbstractC0141a f309f = C0142b.f314j;

    /* renamed from: g */
    public static AbstractC0141a f310g = C0143c.f315j;

    /* renamed from: h */
    public static AbstractC0141a f311h = C0144d.f316j;

    /* renamed from: i */
    public static AbstractC0141a f312i = C0150j.f322j;

    /* renamed from: a8.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f313a;

        static {
            int[] iArr = new int[PainterScaleType.values().length];
            f313a = iArr;
            try {
                iArr[PainterScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f313a[PainterScaleType.FIT_XY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f313a[PainterScaleType.FIT_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f313a[PainterScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f313a[PainterScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f313a[PainterScaleType.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f313a[PainterScaleType.CENTER_CROP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f313a[PainterScaleType.CENTER_INSIDE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f313a[PainterScaleType.TOP_CROP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: a */
    public static AbstractC0141a m481a(PainterScaleType painterScaleType) {
        AbstractC0141a abstractC0141a = f304a;
        if (painterScaleType != null) {
            switch (a.f313a[painterScaleType.ordinal()]) {
                case 2:
                    return f305b;
                case 3:
                    return f306c;
                case 4:
                    return f307d;
                case 5:
                    return f308e;
                case 6:
                    return f309f;
                case 7:
                    return f310g;
                case 8:
                    return f311h;
                case 9:
                    return f312i;
            }
        }
        return abstractC0141a;
    }

    /* renamed from: b */
    public abstract InterfaceC14304h mo482b(Context context);
}
