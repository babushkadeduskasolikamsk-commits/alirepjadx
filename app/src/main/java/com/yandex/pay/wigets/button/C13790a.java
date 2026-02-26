package com.yandex.pay.wigets.button;

import a90.C0155a;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Html;
import android.text.Spanned;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.core.content.res.AbstractC1576a;
import c90.C3635a;
import com.yandex.pay.wigets.button.C13790a;
import com.yandex.pay.wigets.button.YPayButton;
import com.yandex.pay.wigets.button.YPayButtonState;
import com.yandex.pay.wigets.button.models.ContentWidthLevel;
import com.yandex.pay.wigets.button.properties.YPayButtonColorScheme;
import d90.AbstractC13992a;
import e90.AbstractC14195b;
import e90.C14196c;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import z80.AbstractC23368a;
import z80.AbstractC23370c;
import z80.AbstractC23373f;

/* renamed from: com.yandex.pay.wigets.button.a */
/* loaded from: classes4.dex */
public class C13790a {

    /* renamed from: g */
    public static final a f41114g = new a(null);

    /* renamed from: h */
    public static final int f41115h = AbstractC13992a.m49550c(52);

    /* renamed from: a */
    public final C0155a f41116a;

    /* renamed from: b */
    public ContentWidthLevel f41117b;

    /* renamed from: c */
    public volatile YPayButtonState f41118c;

    /* renamed from: d */
    public final ObjectAnimator f41119d;

    /* renamed from: e */
    public final Map f41120e;

    /* renamed from: f */
    public final Map f41121f;

    /* renamed from: com.yandex.pay.wigets.button.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.yandex.pay.wigets.button.a$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41122a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f41123b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f41124c;

        static {
            int[] iArr = new int[YPayButtonState.ContentState.values().length];
            try {
                iArr[YPayButtonState.ContentState.CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[YPayButtonState.ContentState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[YPayButtonState.ContentState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41122a = iArr;
            int[] iArr2 = new int[ContentWidthLevel.values().length];
            try {
                iArr2[ContentWidthLevel.MAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ContentWidthLevel.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ContentWidthLevel.MIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f41123b = iArr2;
            int[] iArr3 = new int[YPayButtonColorScheme.values().length];
            try {
                iArr3[YPayButtonColorScheme.SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[YPayButtonColorScheme.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[YPayButtonColorScheme.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f41124c = iArr3;
        }
    }

    public C13790a(C0155a binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f41116a = binding;
        this.f41117b = ContentWidthLevel.MAX;
        this.f41118c = YPayButtonState.f41106d.m49026a();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(binding.f337f, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f41119d = objectAnimatorOfFloat;
        Boolean bool = Boolean.FALSE;
        Pair pairM57998to = TuplesKt.m57998to(new Pair("ru", bool), Integer.valueOf(AbstractC23370c.f69607q));
        Pair pairM57998to2 = TuplesKt.m57998to(new Pair("en", bool), Integer.valueOf(AbstractC23370c.f69606p));
        Boolean bool2 = Boolean.TRUE;
        this.f41120e = MapsKt.mapOf(pairM57998to, pairM57998to2, TuplesKt.m57998to(new Pair("ru", bool2), Integer.valueOf(AbstractC23370c.f69605o)), TuplesKt.m57998to(new Pair("en", bool2), Integer.valueOf(AbstractC23370c.f69604n)));
        this.f41121f = MapsKt.mapOf(TuplesKt.m57998to(new Pair("ru", bool), Integer.valueOf(AbstractC23370c.f69613w)), TuplesKt.m57998to(new Pair("en", bool), Integer.valueOf(AbstractC23370c.f69612v)), TuplesKt.m57998to(new Pair("ru", bool2), Integer.valueOf(AbstractC23370c.f69611u)), TuplesKt.m57998to(new Pair("en", bool2), Integer.valueOf(AbstractC23370c.f69610t)));
    }

    /* renamed from: d */
    private final Context m49032d() {
        Context context = this.f41116a.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.graphics.drawable.Drawable m49033h(com.yandex.pay.wigets.button.C13790a r2, com.yandex.pay.wigets.button.properties.YPayButtonColorScheme r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "$colorScheme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 == 0) goto L70
            int r0 = r4.hashCode()
            switch(r0) {
                case -1777043658: goto L59;
                case 1204366282: goto L42;
                case 1204366692: goto L2b;
                case 1810468094: goto L14;
                default: goto L13;
            }
        L13:
            goto L70
        L14:
            java.lang.String r0 = "image_cashback"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L1d
            goto L70
        L1d:
            android.content.Context r4 = r2.m49032d()
            int r0 = z80.AbstractC23370c.f69591a
            android.graphics.drawable.Drawable r4 = d90.AbstractC13992a.m49548a(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L7d
        L2b:
            java.lang.String r0 = "image_yandex_pay_ru"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L34
            goto L70
        L34:
            android.content.Context r4 = r2.m49032d()
            int r0 = z80.AbstractC23370c.f69609s
            android.graphics.drawable.Drawable r4 = d90.AbstractC13992a.m49548a(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L7d
        L42:
            java.lang.String r0 = "image_yandex_pay_en"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L4b
            goto L70
        L4b:
            android.content.Context r4 = r2.m49032d()
            int r0 = z80.AbstractC23370c.f69608r
            android.graphics.drawable.Drawable r4 = d90.AbstractC13992a.m49548a(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L7d
        L59:
            java.lang.String r0 = "image_split"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L62
            goto L70
        L62:
            android.content.Context r4 = r2.m49032d()
            int r0 = z80.AbstractC23370c.f69592b
            android.graphics.drawable.Drawable r4 = d90.AbstractC13992a.m49548a(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L7d
        L70:
            android.content.Context r4 = r2.m49032d()
            int r0 = z80.AbstractC23370c.f69591a
            android.graphics.drawable.Drawable r4 = d90.AbstractC13992a.m49548a(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
        L7d:
            a90.a r0 = r2.f41116a
            android.widget.TextView r0 = r0.f339h
            float r0 = r0.getTextSize()
            android.content.Context r1 = r2.m49032d()
            int r2 = r2.m49039i(r3)
            int r2 = r1.getColor(r2)
            r4.setTint(r2)
            int r2 = r4.getIntrinsicHeight()
            float r2 = (float) r2
            float r2 = r0 / r2
            int r3 = r4.getIntrinsicWidth()
            float r3 = (float) r3
            float r3 = r3 * r2
            int r2 = (int) r3
            int r3 = (int) r0
            r0 = 0
            r4.setBounds(r0, r0, r2, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.wigets.button.C13790a.m49033h(com.yandex.pay.wigets.button.a, com.yandex.pay.wigets.button.properties.YPayButtonColorScheme, java.lang.String):android.graphics.drawable.Drawable");
    }

    /* renamed from: b */
    public final int m49034b() {
        return this.f41116a.getRoot().getHeight();
    }

    /* renamed from: c */
    public final int m49035c() {
        return this.f41116a.getRoot().getWidth();
    }

    /* renamed from: e */
    public final int m49036e(YPayButtonState.C13789b c13789b) {
        Integer num = (Integer) this.f41120e.get(new Pair(AbstractC14195b.m50210a(c13789b.m49030d()), Boolean.valueOf(m49041k(c13789b.m49027a()))));
        if (num != null) {
            return num.intValue();
        }
        Resources resources = m49032d().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return AbstractC13992a.m49552e(resources) ? AbstractC23370c.f69604n : AbstractC23370c.f69606p;
    }

    /* renamed from: f */
    public final int m49037f(YPayButtonState.C13789b c13789b) {
        Integer num = (Integer) this.f41121f.get(new Pair(AbstractC14195b.m50210a(c13789b.m49030d()), Boolean.valueOf(m49041k(c13789b.m49027a()))));
        if (num != null) {
            return num.intValue();
        }
        Resources resources = m49032d().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return AbstractC13992a.m49552e(resources) ? AbstractC23370c.f69610t : AbstractC23370c.f69612v;
    }

    /* renamed from: g */
    public final Html.ImageGetter m49038g(final YPayButtonColorScheme yPayButtonColorScheme) {
        return new Html.ImageGetter() { // from class: b90.a
            @Override // android.text.Html.ImageGetter
            public final Drawable getDrawable(String str) {
                return C13790a.m49033h(this.f11845a, yPayButtonColorScheme, str);
            }
        };
    }

    /* renamed from: i */
    public final int m49039i(YPayButtonColorScheme yPayButtonColorScheme) {
        if (m49041k(yPayButtonColorScheme)) {
            Resources resources = m49032d().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            return AbstractC13992a.m49552e(resources) ? AbstractC23368a.f69587c : AbstractC23368a.f69586b;
        }
        Resources resources2 = m49032d().getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        return AbstractC13992a.m49552e(resources2) ? AbstractC23368a.f69586b : AbstractC23368a.f69587c;
    }

    /* renamed from: j */
    public final int m49040j(YPayButtonState yPayButtonState) {
        if (m49041k(yPayButtonState.m49021d().m49027a())) {
            Resources resources = m49032d().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            return !AbstractC13992a.m49552e(resources) ? AbstractC23368a.f69585a : AbstractC23368a.f69588d;
        }
        Resources resources2 = m49032d().getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        return !AbstractC13992a.m49552e(resources2) ? AbstractC23368a.f69588d : AbstractC23368a.f69585a;
    }

    /* renamed from: k */
    public final boolean m49041k(YPayButtonColorScheme yPayButtonColorScheme) {
        int i11 = b.f41124c[yPayButtonColorScheme.ordinal()];
        if (i11 == 1) {
            Resources resources = m49032d().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            return !AbstractC13992a.m49552e(resources);
        }
        if (i11 == 2) {
            return false;
        }
        if (i11 == 3) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: l */
    public final void m49042l(YPayButtonState yPayButtonState) {
        YPayButtonState.C13789b c13789bM49021d = yPayButtonState.m49021d();
        C3635a c3635a = new C3635a(yPayButtonState.m49022e().m50212b() && yPayButtonState.m49022e().m50211a() == null, m49041k(c13789bM49021d.m49027a()), c13789bM49021d.m49029c(), m49032d());
        c3635a.m15814a(c13789bM49021d.m49028b());
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(AbstractC1576a.m7002d(m49032d().getResources(), AbstractC23368a.f69589e, m49032d().getTheme()));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        this.f41116a.getRoot().setBackground(new RippleDrawable(colorStateListValueOf, c3635a, null));
    }

    /* renamed from: m */
    public void mo47946m(C14196c personalization, ContentWidthLevel level, YPayButtonColorScheme colorScheme) {
        Intrinsics.checkNotNullParameter(personalization, "personalization");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(colorScheme, "colorScheme");
        C0155a c0155a = this.f41116a;
        c0155a.f334c.setVisibility(0);
        c0155a.f337f.setVisibility(4);
        c0155a.f338g.setVisibility(4);
        this.f41119d.cancel();
        Pair pairM57998to = (!personalization.m50212b() || personalization.m50211a() == null) ? (personalization.m50212b() && personalization.m50211a() == null) ? TuplesKt.m57998to(level.getSplitOnlySubtitle(), level.getSplitOnlyTitle()) : (personalization.m50212b() || personalization.m50211a() == null) ? TuplesKt.m57998to(null, level.getCashbackAndSplitTitle()) : TuplesKt.m57998to(level.getCashbackOnlySubtitle(), level.getCashbackOnlyTitle()) : TuplesKt.m57998to(level.getCashbackAndSplitSubtitle(), level.getCashbackAndSplitTitle());
        Integer num = (Integer) pairM57998to.component1();
        Integer num2 = (Integer) pairM57998to.component2();
        if (num != null) {
            TextView textView = c0155a.f339h;
            Context contextM49032d = m49032d();
            int iIntValue = num.intValue();
            String strM50211a = personalization.m50211a();
            if (strM50211a == null) {
                strM50211a = "";
            }
            String string = contextM49032d.getString(iIntValue, strM50211a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(m49049t(string, colorScheme));
            c0155a.f339h.setVisibility(0);
        } else {
            c0155a.f339h.setVisibility(8);
        }
        if (num2 == null) {
            c0155a.f340i.setVisibility(8);
        } else {
            c0155a.f340i.setText(m49032d().getString(num2.intValue()));
            c0155a.f340i.setVisibility(0);
        }
    }

    /* renamed from: n */
    public final void m49043n(YPayButtonState.ContentState contentState) {
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        this.f41118c.m49023f(contentState);
        m49047r(this.f41118c);
    }

    /* renamed from: o */
    public final void m49044o(YPayButtonState yPayButtonState, ContentWidthLevel contentWidthLevel) {
        C0155a c0155a = this.f41116a;
        c0155a.f337f.setVisibility(4);
        c0155a.f334c.setVisibility(4);
        c0155a.f338g.setVisibility(0);
        c0155a.f338g.setTextColor(m49032d().getColor(m49040j(yPayButtonState)));
        this.f41119d.cancel();
        int i11 = b.f41123b[contentWidthLevel.ordinal()];
        if (i11 == 1) {
            c0155a.f338g.setText(m49032d().getString(AbstractC23373f.f69630h));
        } else if (i11 == 2) {
            c0155a.f338g.setText(m49032d().getString(AbstractC23373f.f69631i));
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            c0155a.f338g.setText(m49032d().getString(AbstractC23373f.f69625c));
        }
    }

    /* renamed from: p */
    public final void m49045p(YPayButtonState.C13789b hostConfig) {
        Intrinsics.checkNotNullParameter(hostConfig, "hostConfig");
        this.f41118c.m49024g(hostConfig);
        m49042l(this.f41118c);
        m49047r(this.f41118c);
    }

    /* renamed from: q */
    public final void m49046q(YPayButtonState yPayButtonState) {
        C0155a c0155a = this.f41116a;
        c0155a.f337f.setVisibility(0);
        c0155a.f334c.setVisibility(4);
        c0155a.f338g.setVisibility(4);
        Drawable drawableM49548a = AbstractC13992a.m49548a(m49032d(), AbstractC23370c.f69603m);
        if (drawableM49548a != null) {
            drawableM49548a.setTint(m49032d().getColor(m49040j(yPayButtonState)));
        }
        c0155a.f337f.setImageDrawable(drawableM49548a);
        this.f41119d.start();
    }

    /* renamed from: r */
    public final void m49047r(YPayButtonState yPayButtonState) {
        float fM49034b;
        ContentWidthLevel contentWidthLevel;
        C0155a c0155a = this.f41116a;
        c0155a.f340i.setTextColor(m49032d().getColor(m49040j(yPayButtonState)));
        c0155a.f339h.setTextColor(m49032d().getColor(m49039i(yPayButtonState.m49021d().m49027a())));
        c0155a.f336e.setImageDrawable(AbstractC13992a.m49548a(m49032d(), (yPayButtonState.m49022e().m50212b() && yPayButtonState.m49022e().m50211a() == null) ? m49037f(yPayButtonState.m49021d()) : m49036e(yPayButtonState.m49021d())));
        if (c0155a.f333b.getHeight() != 0) {
            fM49034b = m49034b() / f41115h;
            if (fM49034b <= 0.75f) {
                this.f41116a.f339h.setVisibility(8);
                fM49034b += 0.1f;
            }
            if (fM49034b <= 1.3f) {
                c0155a.f333b.setScaleX(fM49034b);
                c0155a.f333b.setScaleY(fM49034b);
            }
        } else {
            fM49034b = 1.0f;
        }
        if (c0155a.f333b.getWidth() != 0) {
            YPayButton.Companion c13786a = YPayButton.INSTANCE;
            int iM49016a = (int) (c13786a.m49016a() * fM49034b);
            int iM49017b = (int) (c13786a.m49017b() * fM49034b);
            int iM49035c = m49035c();
            if (iM49016a <= iM49035c && iM49035c <= Integer.MAX_VALUE) {
                c0155a.f340i.setTextSize(18.0f);
                c0155a.f339h.setTextSize(14.0f);
                contentWidthLevel = ContentWidthLevel.MAX;
            } else if (iM49017b > iM49035c || iM49035c > iM49016a) {
                contentWidthLevel = (iM49035c < 0 || iM49035c <= iM49017b) ? ContentWidthLevel.MIN : ContentWidthLevel.MIN;
            } else {
                c0155a.f340i.setTextSize(16.0f);
                c0155a.f339h.setTextSize(12.0f);
                contentWidthLevel = ContentWidthLevel.MEDIUM;
            }
            this.f41117b = contentWidthLevel;
            int i11 = b.f41122a[yPayButtonState.m49020c().ordinal()];
            if (i11 == 1) {
                mo47946m(yPayButtonState.m49022e(), this.f41117b, yPayButtonState.m49021d().m49027a());
            } else if (i11 == 2) {
                m49046q(yPayButtonState);
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                m49044o(yPayButtonState, this.f41117b);
            }
        }
    }

    /* renamed from: s */
    public final void m49048s(C14196c personalizationConfig) {
        Intrinsics.checkNotNullParameter(personalizationConfig, "personalizationConfig");
        this.f41118c.m49025h(personalizationConfig);
        m49042l(this.f41118c);
        m49047r(this.f41118c);
    }

    /* renamed from: t */
    public final Spanned m49049t(String str, YPayButtonColorScheme colorScheme) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(colorScheme, "colorScheme");
        Spanned spannedFromHtml = Html.fromHtml(str, 63, m49038g(colorScheme), null);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }
}
