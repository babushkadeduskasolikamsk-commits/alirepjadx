package p760xw;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.request.AbstractC8442a;
import com.fusion.AbstractC8777i;
import com.fusion.engine.image.glide.C8642a;
import com.fusion.engine.image.glide.C8643b;
import com.fusion.engine.image.glide.C8644c;
import com.fusion.engine.image.glide.C8645d;
import com.fusion.engine.utils.AbstractC8659c;
import com.fusion.engine.utils.C8673q;
import com.fusion.nodes.standard.ImageNode;
import java.io.IOException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p279hw.C15214d;
import p279hw.InterfaceC15213c;
import p375kv.C18787f;
import p613t2.AbstractC21672a;
import p760xw.InterfaceC23045c;
import p760xw.InterfaceC23046d;
import zw.AbstractC23452a;

/* renamed from: xw.a */
/* loaded from: classes.dex */
public final class C23043a implements InterfaceC23044b {

    /* renamed from: b */
    public static final C23043a f68405b = new C23043a();

    /* renamed from: c */
    public static final C18787f f68406c;

    /* renamed from: xw.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f68407a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f68407a = iArr;
        }
    }

    static {
        C18787f c18787fM60452o = C18787f.m60452o(C8642a.f26803a);
        Intrinsics.checkNotNullExpressionValue(c18787fM60452o, "with(...)");
        f68406c = c18787fM60452o;
    }

    @Override // p760xw.InterfaceC23044b
    /* renamed from: a */
    public boolean mo72965a(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        return Intrinsics.areEqual(imageView.getTag(AbstractC8777i.f27124b), Boolean.TRUE);
    }

    @Override // p760xw.InterfaceC23044b
    /* renamed from: b */
    public boolean mo72966b(String str, ImageView into, ColorStateList colorStateList, ImageNode.AbstractC8825b abstractC8825b, ColorStateList colorStateList2, ImageNode.AbstractC8825b abstractC8825b2, ColorStateList colorStateList3, ImageNode.AbstractC8824a animation, InterfaceC23045c imageWidth, InterfaceC23045c imageHeight, InterfaceC15213c interfaceC15213c, String moleculeName) throws IOException {
        Drawable drawable;
        Drawable drawable2;
        Double dValueOf;
        Double dValueOf2;
        Drawable drawable3;
        Intrinsics.checkNotNullParameter(into, "into");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(imageWidth, "imageWidth");
        Intrinsics.checkNotNullParameter(imageHeight, "imageHeight");
        Intrinsics.checkNotNullParameter(moleculeName, "moleculeName");
        Context context = into.getContext();
        Intrinsics.checkNotNull(context);
        InterfaceC23046d interfaceC23046dM73006d = new C23047e(context).m73006d(str);
        if (interfaceC23046dM73006d == null && abstractC8825b == null) {
            ComponentCallbacks2C8299c.m31212x(into).m31318m(into);
            into.setImageDrawable(null);
            into.setTag(AbstractC8777i.f27124b, Boolean.FALSE);
            return false;
        }
        Drawable drawableM74208a = abstractC8825b != null ? AbstractC23452a.m74208a(abstractC8825b, context) : null;
        Drawable drawableM74208a2 = abstractC8825b2 != null ? AbstractC23452a.m74208a(abstractC8825b2, context) : null;
        String strM73002f = interfaceC23046dM73006d instanceof InterfaceC23046d.d ? ((InterfaceC23046d.d) interfaceC23046dM73006d).m73002f() : null;
        if (strM73002f == null) {
            strM73002f = null;
        }
        InterfaceC23045c.b bVar = imageHeight instanceof InterfaceC23045c.b ? (InterfaceC23045c.b) imageHeight : null;
        if (bVar != null) {
            drawable = drawableM74208a;
            drawable2 = drawableM74208a2;
            double dM72978a = bVar.m72978a();
            C8673q c8673q = C8673q.f26830a;
            Context context2 = into.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dValueOf = Double.valueOf(dM72978a / c8673q.m32822a(context2));
        } else {
            drawable = drawableM74208a;
            drawable2 = drawableM74208a2;
            dValueOf = null;
        }
        InterfaceC23045c.b bVar2 = imageWidth instanceof InterfaceC23045c.b ? (InterfaceC23045c.b) imageWidth : null;
        if (bVar2 != null) {
            double dM72978a2 = bVar2.m72978a();
            C8673q c8673q2 = C8673q.f26830a;
            Context context3 = into.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            dValueOf2 = Double.valueOf(dM72978a2 / c8673q2.m32822a(context3));
        } else {
            dValueOf2 = null;
        }
        C15214d c15214d = new C15214d(moleculeName, strM73002f, dValueOf, dValueOf2);
        if (interfaceC15213c != null) {
            interfaceC15213c.m53051a(c15214d);
        }
        C8307i c8307iMo31317l = ComponentCallbacks2C8299c.m31212x(into).mo31317l();
        Intrinsics.checkNotNullExpressionValue(c8307iMo31317l, "asDrawable(...)");
        Drawable drawable4 = drawable;
        AbstractC8442a abstractC8442aMo31869f0 = m72973i(m72972h(m72967c(m72969e(m72971g(m72968d(c8307iMo31317l, interfaceC15213c, c15214d), interfaceC23046dM73006d), colorStateList), context, animation), drawable4, colorStateList2 == null ? colorStateList : colorStateList2), drawable2, colorStateList3 == null ? colorStateList : colorStateList3).mo31869f0(m72974j(imageWidth), m72974j(imageHeight));
        Intrinsics.checkNotNullExpressionValue(abstractC8442aMo31869f0, "override(...)");
        C8307i c8307iM72970f = m72970f((C8307i) abstractC8442aMo31869f0, into);
        if (interfaceC15213c == null) {
            c8307iM72970f.m31290N0(into);
        } else {
            c8307iM72970f.m31287K0(new C8643b(into, interfaceC15213c, c15214d));
        }
        if (colorStateList != null && !Intrinsics.areEqual(drawable4, into.getDrawable()) && (drawable3 = into.getDrawable()) != null) {
            drawable3.setTintList(colorStateList);
        }
        into.setTag(AbstractC8777i.f27124b, Boolean.TRUE);
        return true;
    }

    /* renamed from: c */
    public final C8307i m72967c(C8307i c8307i, Context context, ImageNode.AbstractC8824a abstractC8824a) {
        if (Intrinsics.areEqual(abstractC8824a, ImageNode.AbstractC8824a.b.f27383b)) {
            if (AbstractC8659c.m32797d(context)) {
                C8307i c8307iMo31306e1 = c8307i.mo31306e1(f68406c);
                Intrinsics.checkNotNull(c8307iMo31306e1);
                return c8307iMo31306e1;
            }
        } else if (!Intrinsics.areEqual(abstractC8824a, ImageNode.AbstractC8824a.c.f27384b)) {
            throw new NoWhenBranchMatchedException();
        }
        return c8307i;
    }

    /* renamed from: d */
    public final C8307i m72968d(C8307i c8307i, InterfaceC15213c interfaceC15213c, C15214d c15214d) {
        if (interfaceC15213c == null) {
            return c8307i;
        }
        C8307i c8307iMo31308z0 = c8307i.mo31308z0(new C8644c(interfaceC15213c, c15214d));
        Intrinsics.checkNotNullExpressionValue(c8307iMo31308z0, "addListener(...)");
        return c8307iMo31308z0;
    }

    /* renamed from: e */
    public final C8307i m72969e(C8307i c8307i, ColorStateList colorStateList) {
        C8307i c8307iMo31308z0 = c8307i.mo31308z0(new C8645d(colorStateList));
        Intrinsics.checkNotNullExpressionValue(c8307iMo31308z0, "addListener(...)");
        return c8307iMo31308z0;
    }

    /* renamed from: f */
    public final C8307i m72970f(C8307i c8307i, ImageView imageView) {
        ImageView.ScaleType scaleType = imageView.getScaleType();
        switch (scaleType == null ? -1 : a.f68407a[scaleType.ordinal()]) {
            case -1:
            case 7:
            case 8:
                return c8307i;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                AbstractC8442a abstractC8442aMo31861Z = c8307i.mo31861Z();
                Intrinsics.checkNotNullExpressionValue(abstractC8442aMo31861Z, "optionalCenterCrop(...)");
                return (C8307i) abstractC8442aMo31861Z;
            case 2:
                AbstractC8442a abstractC8442aMo31862a0 = c8307i.mo31862a0();
                Intrinsics.checkNotNullExpressionValue(abstractC8442aMo31862a0, "optionalCenterInside(...)");
                return (C8307i) abstractC8442aMo31862a0;
            case 3:
            case 4:
            case 5:
                AbstractC8442a abstractC8442aMo31862a02 = c8307i.mo31862a0();
                Intrinsics.checkNotNullExpressionValue(abstractC8442aMo31862a02, "optionalCenterInside(...)");
                return (C8307i) abstractC8442aMo31862a02;
            case 6:
                AbstractC8442a abstractC8442aMo31862a03 = c8307i.mo31862a0();
                Intrinsics.checkNotNullExpressionValue(abstractC8442aMo31862a03, "optionalCenterInside(...)");
                return (C8307i) abstractC8442aMo31862a03;
        }
    }

    /* renamed from: g */
    public final C8307i m72971g(C8307i c8307i, InterfaceC23046d interfaceC23046d) {
        C8307i c8307iMo31299X0 = interfaceC23046d instanceof InterfaceC23046d.a ? c8307i.mo31299X0(((InterfaceC23046d.a) interfaceC23046d).m72984f()) : interfaceC23046d instanceof InterfaceC23046d.d ? c8307i.mo31298W0(((InterfaceC23046d.d) interfaceC23046d).m73002f()) : interfaceC23046d instanceof InterfaceC23046d.c ? c8307i.mo31296U0(Integer.valueOf(((InterfaceC23046d.c) interfaceC23046d).m72996f())) : interfaceC23046d instanceof InterfaceC23046d.b ? c8307i.mo31298W0(((InterfaceC23046d.b) interfaceC23046d).m72990f()) : c8307i.mo31298W0(null);
        Intrinsics.checkNotNull(c8307iMo31299X0);
        return c8307iMo31299X0;
    }

    /* renamed from: h */
    public final C8307i m72972h(C8307i c8307i, Drawable drawable, ColorStateList colorStateList) {
        if (drawable == null) {
            return c8307i;
        }
        AbstractC21672a.m69444o(drawable, colorStateList);
        AbstractC8442a abstractC8442aMo31872h0 = c8307i.mo31872h0(drawable);
        Intrinsics.checkNotNullExpressionValue(abstractC8442aMo31872h0, "placeholder(...)");
        return (C8307i) abstractC8442aMo31872h0;
    }

    /* renamed from: i */
    public final C8307i m72973i(C8307i c8307i, Drawable drawable, ColorStateList colorStateList) {
        if (drawable == null) {
            return c8307i;
        }
        AbstractC21672a.m69444o(drawable, colorStateList);
        AbstractC8442a abstractC8442aMo31883o = c8307i.mo31883o(drawable);
        Intrinsics.checkNotNullExpressionValue(abstractC8442aMo31883o, "error(...)");
        return (C8307i) abstractC8442aMo31883o;
    }

    /* renamed from: j */
    public final int m72974j(InterfaceC23045c interfaceC23045c) {
        if (interfaceC23045c instanceof InterfaceC23045c.c) {
            return Integer.MIN_VALUE;
        }
        if (interfaceC23045c instanceof InterfaceC23045c.b) {
            return ((InterfaceC23045c.b) interfaceC23045c).m72978a();
        }
        if (interfaceC23045c instanceof InterfaceC23045c.a) {
            return -1;
        }
        throw new NoWhenBranchMatchedException();
    }
}
