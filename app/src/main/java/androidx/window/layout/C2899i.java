package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.core.C2880b;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.C2901k;
import androidx.window.layout.InterfaceC2900j;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.layout.i */
/* loaded from: classes3.dex */
public final class C2899i {

    /* renamed from: a */
    public static final C2899i f10502a = new C2899i();

    /* renamed from: a */
    public final InterfaceC2900j m13658a(Activity activity, FoldingFeature oemFeature) {
        C2901k.b bVarM13667a;
        InterfaceC2900j.b bVar;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            bVarM13667a = C2901k.b.f10515b.m13667a();
        } else {
            if (type != 2) {
                return null;
            }
            bVarM13667a = C2901k.b.f10515b.m13668b();
        }
        int state = oemFeature.getState();
        if (state == 1) {
            bVar = InterfaceC2900j.b.f10508c;
        } else {
            if (state != 2) {
                return null;
            }
            bVar = InterfaceC2900j.b.f10509d;
        }
        Rect bounds = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "oemFeature.bounds");
        if (!m13660c(activity, new C2880b(bounds))) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds2, "oemFeature.bounds");
        return new C2901k(new C2880b(bounds2), bVarM13667a, bVar);
    }

    /* renamed from: b */
    public final C2909s m13659b(Activity activity, WindowLayoutInfo info) {
        InterfaceC2900j interfaceC2900jM13658a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        Intrinsics.checkNotNullExpressionValue(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                C2899i c2899i = f10502a;
                Intrinsics.checkNotNullExpressionValue(feature, "feature");
                interfaceC2900jM13658a = c2899i.m13658a(activity, feature);
            } else {
                interfaceC2900jM13658a = null;
            }
            if (interfaceC2900jM13658a != null) {
                arrayList.add(interfaceC2900jM13658a);
            }
        }
        return new C2909s(arrayList);
    }

    /* renamed from: c */
    public final boolean m13660c(Activity activity, C2880b c2880b) {
        Rect rectM13689a = C2914x.f10538a.m13692a(activity).m13689a();
        if (c2880b.m13589e()) {
            return false;
        }
        if (c2880b.m13588d() != rectM13689a.width() && c2880b.m13585a() != rectM13689a.height()) {
            return false;
        }
        if (c2880b.m13588d() >= rectM13689a.width() || c2880b.m13585a() >= rectM13689a.height()) {
            return (c2880b.m13588d() == rectM13689a.width() && c2880b.m13585a() == rectM13689a.height()) ? false : true;
        }
        return false;
    }
}
