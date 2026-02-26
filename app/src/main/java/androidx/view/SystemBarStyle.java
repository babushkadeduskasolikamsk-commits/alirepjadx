package androidx.view;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class SystemBarStyle {

    /* renamed from: e */
    public static final Companion f1186e = new Companion(null);

    /* renamed from: a */
    public final int f1187a;

    /* renamed from: b */
    public final int f1188b;

    /* renamed from: c */
    public final int f1189c;

    /* renamed from: d */
    public final Function1 f1190d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ SystemBarStyle m1194b(Companion companion, int i11, int i12, Function1 function1, int i13, Object obj) {
            if ((i13 & 4) != 0) {
                function1 = new Function1<Resources, Boolean>() { // from class: androidx.activity.SystemBarStyle$Companion$auto$1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final Boolean invoke(@NotNull Resources resources) {
                        Intrinsics.checkNotNullParameter(resources, "resources");
                        return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
                    }
                };
            }
            return companion.m1195a(i11, i12, function1);
        }

        /* renamed from: a */
        public final SystemBarStyle m1195a(int i11, int i12, Function1 detectDarkMode) {
            Intrinsics.checkNotNullParameter(detectDarkMode, "detectDarkMode");
            return new SystemBarStyle(i11, i12, 0, detectDarkMode, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ SystemBarStyle(int i11, int i12, int i13, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, function1);
    }

    /* renamed from: a */
    public final int m1189a() {
        return this.f1188b;
    }

    /* renamed from: b */
    public final Function1 m1190b() {
        return this.f1190d;
    }

    /* renamed from: c */
    public final int m1191c() {
        return this.f1189c;
    }

    /* renamed from: d */
    public final int m1192d(boolean z11) {
        return z11 ? this.f1188b : this.f1187a;
    }

    /* renamed from: e */
    public final int m1193e(boolean z11) {
        if (this.f1189c == 0) {
            return 0;
        }
        return z11 ? this.f1188b : this.f1187a;
    }

    public SystemBarStyle(int i11, int i12, int i13, Function1 function1) {
        this.f1187a = i11;
        this.f1188b = i12;
        this.f1189c = i13;
        this.f1190d = function1;
    }
}
