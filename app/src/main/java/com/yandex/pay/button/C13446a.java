package com.yandex.pay.button;

import a90.C0155a;
import android.content.Context;
import android.widget.TextView;
import com.yandex.pay.wigets.button.C13790a;
import com.yandex.pay.wigets.button.models.ContentWidthLevel;
import com.yandex.pay.wigets.button.properties.YPayButtonColorScheme;
import e90.C14196c;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.button.a */
/* loaded from: classes4.dex */
public final class C13446a extends C13790a {

    /* renamed from: i */
    public final C0155a f40156i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13446a(C0155a binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f40156i = binding;
    }

    /* renamed from: d */
    public final Context m47945d() {
        Context context = this.f40156i.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.yandex.pay.wigets.button.C13790a
    /* renamed from: m */
    public void mo47946m(C14196c personalization, ContentWidthLevel level, YPayButtonColorScheme colorScheme) {
        Intrinsics.checkNotNullParameter(personalization, "personalization");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(colorScheme, "colorScheme");
        C0155a c0155a = this.f40156i;
        super.mo47946m(personalization, level, colorScheme);
        Pair pairM57998to = (!personalization.m50212b() || personalization.m50211a() == null) ? (personalization.m50212b() && personalization.m50211a() == null) ? TuplesKt.m57998to(AbstractC13451f.m47967e(level), AbstractC13451f.m47968f(level)) : (personalization.m50212b() || personalization.m50211a() == null) ? TuplesKt.m57998to(null, AbstractC13451f.m47964b(level)) : TuplesKt.m57998to(AbstractC13451f.m47965c(level), AbstractC13451f.m47966d(level)) : TuplesKt.m57998to(AbstractC13451f.m47963a(level), AbstractC13451f.m47964b(level));
        Integer num = (Integer) pairM57998to.component1();
        Integer num2 = (Integer) pairM57998to.component2();
        if (num != null) {
            TextView textView = c0155a.f339h;
            Context contextM47945d = m47945d();
            int iIntValue = num.intValue();
            String strM50211a = personalization.m50211a();
            if (strM50211a == null) {
                strM50211a = "";
            }
            String string = contextM47945d.getString(iIntValue, strM50211a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(m49049t(string, colorScheme));
            c0155a.f339h.setVisibility(0);
        } else {
            c0155a.f339h.setVisibility(8);
        }
        if (num2 == null) {
            c0155a.f340i.setVisibility(8);
        } else {
            c0155a.f340i.setText(m47945d().getString(num2.intValue()));
            c0155a.f340i.setVisibility(0);
        }
    }
}
