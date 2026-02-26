package com.aliexpress.aer.core.mixer.experimental.view.functions.system;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC1691m0;
import androidx.core.view.C1707u0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public interface ColorSystemElementsChanger {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0004¢\u0006\u0004\b\u000f\u0010\u0010j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger$BarStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Landroidx/fragment/app/Fragment;", "fragment", "", "onColorSystemElementsChanged", "(Landroidx/fragment/app/Fragment;)V", "", "isLight", "setAppearanceLightStatusBars", "(Landroidx/fragment/app/Fragment;Z)V", "", "color", "isColorLight", "(I)Z", "Companion", "a", "Dark", "Light", "Default", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class BarStyle {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BarStyle[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final BarStyle Dark = new Dark("Dark", 0);
        public static final BarStyle Light = new Light("Light", 1);
        public static final BarStyle Default = new Default("Default", 2);

        @Metadata(m57990d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m57991d2 = {"com/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger.BarStyle.Dark", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger$BarStyle;", "onColorSystemElementsChanged", "", "fragment", "Landroidx/fragment/app/Fragment;", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Dark extends BarStyle {
            public Dark(String str, int i11) {
                super(str, i11, null);
            }

            @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger.BarStyle
            public void onColorSystemElementsChanged(@NotNull Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (Build.VERSION.SDK_INT < 23) {
                    return;
                }
                setAppearanceLightStatusBars(fragment, true);
            }
        }

        @Metadata(m57990d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m57991d2 = {"com/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger.BarStyle.Default", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger$BarStyle;", "onColorSystemElementsChanged", "", "fragment", "Landroidx/fragment/app/Fragment;", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        @SourceDebugExtension({"SMAP\nColorSystemElementsChanger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSystemElementsChanger.kt\ncom/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger$BarStyle$Default\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
        public static final class Default extends BarStyle {
            public Default(String str, int i11) {
                super(str, i11, null);
            }

            @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger.BarStyle
            public void onColorSystemElementsChanged(@NotNull Fragment fragment) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                FragmentActivity fragmentActivityM9576d2 = fragment.m9576d2();
                if (fragmentActivityM9576d2 == null) {
                    return;
                }
                Integer numValueOf = Integer.valueOf(fragmentActivityM9576d2.getWindow().getStatusBarColor());
                if (numValueOf.intValue() == 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    View viewM9549S2 = fragment.m9549S2();
                    Drawable background = viewM9549S2 != null ? viewM9549S2.getBackground() : null;
                    ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
                    Integer numValueOf2 = colorDrawable != null ? Integer.valueOf(colorDrawable.getColor()) : null;
                    iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
                }
                setAppearanceLightStatusBars(fragment, isColorLight(iIntValue));
            }
        }

        @Metadata(m57990d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m57991d2 = {"com/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger.BarStyle.Light", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/ColorSystemElementsChanger$BarStyle;", "onColorSystemElementsChanged", "", "fragment", "Landroidx/fragment/app/Fragment;", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Light extends BarStyle {
            public Light(String str, int i11) {
                super(str, i11, null);
            }

            @Override // com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger.BarStyle
            public void onColorSystemElementsChanged(@NotNull Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                setAppearanceLightStatusBars(fragment, false);
            }
        }

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.system.ColorSystemElementsChanger$BarStyle$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final BarStyle m20892a(String value) {
                BarStyle next;
                Intrinsics.checkNotNullParameter(value, "value");
                Iterator<BarStyle> it = BarStyle.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (StringsKt.equals(next.name(), value, true)) {
                        break;
                    }
                }
                BarStyle barStyle = next;
                return barStyle == null ? BarStyle.Default : barStyle;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ BarStyle[] $values() {
            return new BarStyle[]{Dark, Light, Default};
        }

        static {
            BarStyle[] barStyleArr$values = $values();
            $VALUES = barStyleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(barStyleArr$values);
            INSTANCE = new Companion(null);
        }

        public /* synthetic */ BarStyle(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i11);
        }

        @NotNull
        public static EnumEntries<BarStyle> getEntries() {
            return $ENTRIES;
        }

        public static BarStyle valueOf(String str) {
            return (BarStyle) Enum.valueOf(BarStyle.class, str);
        }

        public static BarStyle[] values() {
            return (BarStyle[]) $VALUES.clone();
        }

        public final boolean isColorLight(int color) {
            return ((double) 1) - ((((((double) Color.red(color)) * 0.299d) + (((double) Color.green(color)) * 0.587d)) + (((double) Color.blue(color)) * 0.114d)) / ((double) KotlinVersion.MAX_COMPONENT_VALUE)) < 0.5d;
        }

        public abstract void onColorSystemElementsChanged(@NotNull Fragment fragment);

        public final void setAppearanceLightStatusBars(@NotNull Fragment fragment, boolean z11) {
            Window window;
            View viewM9549S2;
            Intrinsics.checkNotNullParameter(fragment, "<this>");
            FragmentActivity fragmentActivityM9576d2 = fragment.m9576d2();
            if (fragmentActivityM9576d2 == null || (window = fragmentActivityM9576d2.getWindow()) == null || (viewM9549S2 = fragment.m9549S2()) == null) {
                return;
            }
            C1707u0 c1707u0M7660a = AbstractC1691m0.m7660a(window, viewM9549S2);
            Intrinsics.checkNotNullExpressionValue(c1707u0M7660a, "getInsetsController(...)");
            c1707u0M7660a.m7710e(z11);
        }

        private BarStyle(String str, int i11) {
        }
    }

    /* renamed from: b */
    void mo20891b(BarStyle barStyle);
}
