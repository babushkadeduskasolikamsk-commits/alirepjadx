package com.yandex.pay.core.widgets;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s60.AbstractC21448b;
import s60.AbstractC21449c;
import s70.AbstractC21459a;
import u60.AbstractC22049d;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0011B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u001a\u0010\r\u001a\u000e\u0012\n\b\u0001\u0012\u00060\fR\u00020\u00000\u000b\"\u00060\fR\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/SwitchToggle;", "Landroidx/appcompat/widget/SwitchCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "s", "()V", "", "Lcom/yandex/pay/core/widgets/SwitchToggle$a;", "colorStates", "Landroid/content/res/ColorStateList;", "r", "([Lcom/yandex/pay/core/widgets/SwitchToggle$a;)Landroid/content/res/ColorStateList;", "a", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSwitchToggle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwitchToggle.kt\ncom/yandex/pay/core/widgets/SwitchToggle\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,60:1\n13411#2,3:61\n*S KotlinDebug\n*F\n+ 1 SwitchToggle.kt\ncom/yandex/pay/core/widgets/SwitchToggle\n*L\n51#1:61,3\n*E\n"})
/* loaded from: classes4.dex */
public final class SwitchToggle extends SwitchCompat {

    /* renamed from: com.yandex.pay.core.widgets.SwitchToggle$a */
    public final class C13687a {

        /* renamed from: a */
        public final int f40792a;

        /* renamed from: b */
        public final int f40793b;

        /* renamed from: c */
        public final int f40794c;

        public C13687a(int i11, int i12, int i13) {
            this.f40792a = i11;
            this.f40793b = i12;
            this.f40794c = i13;
        }

        /* renamed from: a */
        public final int m48665a() {
            return this.f40793b;
        }

        /* renamed from: b */
        public final int m48666b() {
            return this.f40792a;
        }

        /* renamed from: c */
        public final int m48667c() {
            return this.f40794c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SwitchToggle(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setThumbResource(AbstractC21459a.f63567a);
        setTrackResource(AbstractC21459a.f63568b);
        setEnforceSwitchWidth(false);
        setThumbTextPadding(0);
        setSwitchPadding(0);
        setBackground(null);
        setSwitchMinWidth(getResources().getDimensionPixelSize(AbstractC21449c.f63520j));
        m48664s();
    }

    /* renamed from: r */
    public final ColorStateList m48663r(C13687a... colorStates) {
        int[][] iArr = new int[colorStates.length][];
        int[] iArr2 = new int[colorStates.length];
        int length = colorStates.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            C13687a c13687a = colorStates[i11];
            iArr[i12] = new int[]{c13687a.m48665a(), c13687a.m48667c()};
            iArr2[i12] = AbstractC22049d.m70294b(this, c13687a.m48666b());
            i11++;
            i12++;
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* renamed from: s */
    public final void m48664s() {
        setTrackTintList(m48663r(new C13687a(AbstractC21448b.f63494b, R.attr.state_checked, R.attr.state_enabled), new C13687a(AbstractC21448b.f63495c, R.attr.state_checked, -16842910), new C13687a(AbstractC21448b.f63496d, -16842912, R.attr.state_enabled), new C13687a(AbstractC21448b.f63497e, -16842912, -16842910)));
        setThumbTintList(m48663r(new C13687a(AbstractC21448b.f63498f, R.attr.state_checked, R.attr.state_enabled), new C13687a(AbstractC21448b.f63499g, R.attr.state_checked, -16842910), new C13687a(AbstractC21448b.f63498f, -16842912, R.attr.state_enabled), new C13687a(AbstractC21448b.f63499g, -16842912, -16842910)));
    }
}
