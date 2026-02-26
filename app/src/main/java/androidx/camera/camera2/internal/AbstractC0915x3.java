package androidx.camera.camera2.internal;

import androidx.camera.core.impl.C1074q2;
import androidx.camera.core.impl.SurfaceConfig;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.camera.camera2.internal.x3 */
/* loaded from: classes3.dex */
public abstract class AbstractC0915x3 {
    /* renamed from: a */
    public static List m3412a(int i11, boolean z11, boolean z12) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(m3417f());
        if (i11 == 0 || i11 == 1 || i11 == 3) {
            arrayList.addAll(m3419h());
        }
        if (i11 == 1 || i11 == 3) {
            arrayList.addAll(m3416e());
        }
        if (z11) {
            arrayList.addAll(m3421j());
        }
        if (z12 && i11 == 0) {
            arrayList.addAll(m3414c());
        }
        if (i11 == 3) {
            arrayList.addAll(m3418g());
        }
        return arrayList;
    }

    /* renamed from: b */
    public static List m3413b() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q23.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        c1074q23.m4238a(SurfaceConfig.m4028a(configType3, configSize));
        arrayList.add(c1074q23);
        C1074q2 c1074q24 = new C1074q2();
        c1074q24.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q24.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q24);
        C1074q2 c1074q25 = new C1074q2();
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q25);
        C1074q2 c1074q26 = new C1074q2();
        c1074q26.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.RECORD;
        c1074q26.m4238a(SurfaceConfig.m4028a(configType, configSize3));
        arrayList.add(c1074q26);
        C1074q2 c1074q27 = new C1074q2();
        c1074q27.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q27.m4238a(SurfaceConfig.m4028a(configType, configSize3));
        c1074q27.m4238a(SurfaceConfig.m4028a(configType2, configSize3));
        arrayList.add(c1074q27);
        C1074q2 c1074q28 = new C1074q2();
        c1074q28.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType, configSize3));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType3, configSize3));
        arrayList.add(c1074q28);
        return arrayList;
    }

    /* renamed from: c */
    public static List m3414c() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        c1074q22.m4238a(SurfaceConfig.m4028a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        c1074q23.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        c1074q23.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q23);
        return arrayList;
    }

    /* renamed from: d */
    public static List m3415d() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.s1440p;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        c1074q23.m4238a(SurfaceConfig.m4028a(configType3, configSize));
        arrayList.add(c1074q23);
        C1074q2 c1074q24 = new C1074q2();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.s720p;
        c1074q24.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q24.m4238a(SurfaceConfig.m4028a(configType3, configSize));
        arrayList.add(c1074q24);
        C1074q2 c1074q25 = new C1074q2();
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType3, configSize));
        arrayList.add(c1074q25);
        C1074q2 c1074q26 = new C1074q2();
        c1074q26.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q26);
        C1074q2 c1074q27 = new C1074q2();
        c1074q27.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q27.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q27);
        C1074q2 c1074q28 = new C1074q2();
        c1074q28.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q28);
        C1074q2 c1074q29 = new C1074q2();
        c1074q29.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q29.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q29);
        return arrayList;
    }

    /* renamed from: e */
    public static List m3416e() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        c1074q22.m4238a(SurfaceConfig.m4028a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        c1074q23.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        c1074q23.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q23);
        C1074q2 c1074q24 = new C1074q2();
        c1074q24.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q24.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q24.m4238a(SurfaceConfig.m4028a(SurfaceConfig.ConfigType.JPEG, configSize2));
        arrayList.add(c1074q24);
        C1074q2 c1074q25 = new C1074q2();
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.VGA;
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize3));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q25);
        C1074q2 c1074q26 = new C1074q2();
        c1074q26.m4238a(SurfaceConfig.m4028a(configType2, configSize3));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q26);
        return arrayList;
    }

    /* renamed from: f */
    public static List m3417f() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.JPEG;
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.YUV;
        c1074q23.m4238a(SurfaceConfig.m4028a(configType3, configSize));
        arrayList.add(c1074q23);
        C1074q2 c1074q24 = new C1074q2();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q24.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q24.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q24);
        C1074q2 c1074q25 = new C1074q2();
        c1074q25.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q25);
        C1074q2 c1074q26 = new C1074q2();
        c1074q26.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        arrayList.add(c1074q26);
        C1074q2 c1074q27 = new C1074q2();
        c1074q27.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q27.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        arrayList.add(c1074q27);
        C1074q2 c1074q28 = new C1074q2();
        c1074q28.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q28);
        return arrayList;
    }

    /* renamed from: g */
    public static List m3418g() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.VGA;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType2, configSize3));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.RAW;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType3, configSize3));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        c1074q22.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q22.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        c1074q22.m4238a(SurfaceConfig.m4028a(SurfaceConfig.ConfigType.JPEG, configSize3));
        c1074q22.m4238a(SurfaceConfig.m4028a(configType3, configSize3));
        arrayList.add(c1074q22);
        return arrayList;
    }

    /* renamed from: h */
    public static List m3419h() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.RECORD;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        c1074q22.m4238a(SurfaceConfig.m4028a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        c1074q23.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        c1074q23.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q23);
        C1074q2 c1074q24 = new C1074q2();
        c1074q24.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q24.m4238a(SurfaceConfig.m4028a(configType, configSize2));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        c1074q24.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        arrayList.add(c1074q24);
        C1074q2 c1074q25 = new C1074q2();
        c1074q25.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        arrayList.add(c1074q25);
        C1074q2 c1074q26 = new C1074q2();
        c1074q26.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType3, SurfaceConfig.ConfigSize.MAXIMUM));
        arrayList.add(c1074q26);
        return arrayList;
    }

    /* renamed from: i */
    public static List m3420i() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.s1440p;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        c1074q23.m4238a(SurfaceConfig.m4028a(configType, configSize));
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q23.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        arrayList.add(c1074q23);
        C1074q2 c1074q24 = new C1074q2();
        c1074q24.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        c1074q24.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        arrayList.add(c1074q24);
        C1074q2 c1074q25 = new C1074q2();
        c1074q25.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q25);
        C1074q2 c1074q26 = new C1074q2();
        c1074q26.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        arrayList.add(c1074q26);
        C1074q2 c1074q27 = new C1074q2();
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q27.m4238a(SurfaceConfig.m4028a(configType, configSize3));
        c1074q27.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q27);
        C1074q2 c1074q28 = new C1074q2();
        c1074q28.m4238a(SurfaceConfig.m4028a(configType2, configSize3));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q28);
        C1074q2 c1074q29 = new C1074q2();
        c1074q29.m4238a(SurfaceConfig.m4028a(configType, configSize3));
        c1074q29.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q29);
        C1074q2 c1074q210 = new C1074q2();
        c1074q210.m4238a(SurfaceConfig.m4028a(configType2, configSize3));
        c1074q210.m4238a(SurfaceConfig.m4028a(configType2, configSize));
        arrayList.add(c1074q210);
        return arrayList;
    }

    /* renamed from: j */
    public static List m3421j() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.RAW;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q22.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.YUV;
        c1074q23.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        c1074q23.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q23);
        C1074q2 c1074q24 = new C1074q2();
        c1074q24.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q24.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q24.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q24);
        C1074q2 c1074q25 = new C1074q2();
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q25);
        C1074q2 c1074q26 = new C1074q2();
        c1074q26.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q26);
        C1074q2 c1074q27 = new C1074q2();
        c1074q27.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        SurfaceConfig.ConfigType configType4 = SurfaceConfig.ConfigType.JPEG;
        c1074q27.m4238a(SurfaceConfig.m4028a(configType4, configSize));
        c1074q27.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q27);
        C1074q2 c1074q28 = new C1074q2();
        c1074q28.m4238a(SurfaceConfig.m4028a(configType3, configSize2));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType4, configSize));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q28);
        return arrayList;
    }

    /* renamed from: k */
    public static List m3422k() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.s1440p;
        c1074q2.m4238a(SurfaceConfig.m4029b(configType, configSize, 4L));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.YUV;
        c1074q22.m4238a(SurfaceConfig.m4029b(configType2, configSize, 4L));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.RECORD;
        c1074q23.m4238a(SurfaceConfig.m4029b(configType, configSize2, 3L));
        arrayList.add(c1074q23);
        C1074q2 c1074q24 = new C1074q2();
        c1074q24.m4238a(SurfaceConfig.m4029b(configType2, configSize2, 3L));
        arrayList.add(c1074q24);
        C1074q2 c1074q25 = new C1074q2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q25.m4238a(SurfaceConfig.m4029b(configType3, configSize3, 2L));
        arrayList.add(c1074q25);
        C1074q2 c1074q26 = new C1074q2();
        c1074q26.m4238a(SurfaceConfig.m4029b(configType2, configSize3, 2L));
        arrayList.add(c1074q26);
        C1074q2 c1074q27 = new C1074q2();
        SurfaceConfig.ConfigSize configSize4 = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q27.m4238a(SurfaceConfig.m4029b(configType, configSize4, 1L));
        c1074q27.m4238a(SurfaceConfig.m4029b(configType3, configSize3, 2L));
        arrayList.add(c1074q27);
        C1074q2 c1074q28 = new C1074q2();
        c1074q28.m4238a(SurfaceConfig.m4029b(configType, configSize4, 1L));
        c1074q28.m4238a(SurfaceConfig.m4029b(configType2, configSize3, 2L));
        arrayList.add(c1074q28);
        C1074q2 c1074q29 = new C1074q2();
        c1074q29.m4238a(SurfaceConfig.m4029b(configType, configSize4, 1L));
        c1074q29.m4238a(SurfaceConfig.m4029b(configType, configSize2, 3L));
        arrayList.add(c1074q29);
        C1074q2 c1074q210 = new C1074q2();
        c1074q210.m4238a(SurfaceConfig.m4029b(configType, configSize4, 1L));
        c1074q210.m4238a(SurfaceConfig.m4029b(configType2, configSize2, 3L));
        arrayList.add(c1074q210);
        C1074q2 c1074q211 = new C1074q2();
        c1074q211.m4238a(SurfaceConfig.m4029b(configType, configSize4, 1L));
        c1074q211.m4238a(SurfaceConfig.m4029b(configType2, configSize4, 1L));
        arrayList.add(c1074q211);
        C1074q2 c1074q212 = new C1074q2();
        c1074q212.m4238a(SurfaceConfig.m4029b(configType, configSize4, 1L));
        c1074q212.m4238a(SurfaceConfig.m4029b(configType, configSize2, 3L));
        c1074q212.m4238a(SurfaceConfig.m4029b(configType3, configSize2, 2L));
        arrayList.add(c1074q212);
        C1074q2 c1074q213 = new C1074q2();
        c1074q213.m4238a(SurfaceConfig.m4029b(configType, configSize4, 1L));
        c1074q213.m4238a(SurfaceConfig.m4029b(configType2, configSize2, 3L));
        c1074q213.m4238a(SurfaceConfig.m4029b(configType3, configSize2, 2L));
        arrayList.add(c1074q213);
        C1074q2 c1074q214 = new C1074q2();
        c1074q214.m4238a(SurfaceConfig.m4029b(configType, configSize4, 1L));
        c1074q214.m4238a(SurfaceConfig.m4029b(configType2, configSize4, 1L));
        c1074q214.m4238a(SurfaceConfig.m4029b(configType3, configSize3, 2L));
        arrayList.add(c1074q214);
        return arrayList;
    }

    /* renamed from: l */
    public static List m3423l() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.JPEG_R;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        c1074q22.m4238a(SurfaceConfig.m4028a(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
        c1074q22.m4238a(SurfaceConfig.m4028a(configType, configSize));
        arrayList.add(c1074q22);
        return arrayList;
    }

    /* renamed from: m */
    public static List m3424m() {
        ArrayList arrayList = new ArrayList();
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.YUV;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.ULTRA_MAXIMUM;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, configSize));
        SurfaceConfig.ConfigType configType2 = SurfaceConfig.ConfigType.PRIV;
        SurfaceConfig.ConfigSize configSize2 = SurfaceConfig.ConfigSize.PREVIEW;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        SurfaceConfig.ConfigSize configSize3 = SurfaceConfig.ConfigSize.RECORD;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType2, configSize3));
        arrayList.add(c1074q2);
        C1074q2 c1074q22 = new C1074q2();
        SurfaceConfig.ConfigType configType3 = SurfaceConfig.ConfigType.JPEG;
        c1074q22.m4238a(SurfaceConfig.m4028a(configType3, configSize));
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q22.m4238a(SurfaceConfig.m4028a(configType2, configSize3));
        arrayList.add(c1074q22);
        C1074q2 c1074q23 = new C1074q2();
        SurfaceConfig.ConfigType configType4 = SurfaceConfig.ConfigType.RAW;
        c1074q23.m4238a(SurfaceConfig.m4028a(configType4, configSize));
        c1074q23.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q23.m4238a(SurfaceConfig.m4028a(configType2, configSize3));
        arrayList.add(c1074q23);
        C1074q2 c1074q24 = new C1074q2();
        c1074q24.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q24.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        SurfaceConfig.ConfigSize configSize4 = SurfaceConfig.ConfigSize.MAXIMUM;
        c1074q24.m4238a(SurfaceConfig.m4028a(configType3, configSize4));
        arrayList.add(c1074q24);
        C1074q2 c1074q25 = new C1074q2();
        c1074q25.m4238a(SurfaceConfig.m4028a(configType3, configSize));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q25.m4238a(SurfaceConfig.m4028a(configType3, configSize4));
        arrayList.add(c1074q25);
        C1074q2 c1074q26 = new C1074q2();
        c1074q26.m4238a(SurfaceConfig.m4028a(configType4, configSize));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q26.m4238a(SurfaceConfig.m4028a(configType3, configSize4));
        arrayList.add(c1074q26);
        C1074q2 c1074q27 = new C1074q2();
        c1074q27.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q27.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q27.m4238a(SurfaceConfig.m4028a(configType, configSize4));
        arrayList.add(c1074q27);
        C1074q2 c1074q28 = new C1074q2();
        c1074q28.m4238a(SurfaceConfig.m4028a(configType3, configSize));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q28.m4238a(SurfaceConfig.m4028a(configType, configSize4));
        arrayList.add(c1074q28);
        C1074q2 c1074q29 = new C1074q2();
        c1074q29.m4238a(SurfaceConfig.m4028a(configType4, configSize));
        c1074q29.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q29.m4238a(SurfaceConfig.m4028a(configType, configSize4));
        arrayList.add(c1074q29);
        C1074q2 c1074q210 = new C1074q2();
        c1074q210.m4238a(SurfaceConfig.m4028a(configType, configSize));
        c1074q210.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q210.m4238a(SurfaceConfig.m4028a(configType4, configSize4));
        arrayList.add(c1074q210);
        C1074q2 c1074q211 = new C1074q2();
        c1074q211.m4238a(SurfaceConfig.m4028a(configType3, configSize));
        c1074q211.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q211.m4238a(SurfaceConfig.m4028a(configType4, configSize4));
        arrayList.add(c1074q211);
        C1074q2 c1074q212 = new C1074q2();
        c1074q212.m4238a(SurfaceConfig.m4028a(configType4, configSize));
        c1074q212.m4238a(SurfaceConfig.m4028a(configType2, configSize2));
        c1074q212.m4238a(SurfaceConfig.m4028a(configType4, configSize4));
        arrayList.add(c1074q212);
        return arrayList;
    }
}
