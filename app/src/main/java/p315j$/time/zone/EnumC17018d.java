package p315j$.time.zone;

import com.taobao.orange.model.NameSpaceDO;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.zone.d */
/* loaded from: classes2.dex */
public final class EnumC17018d {
    public static final EnumC17018d STANDARD;
    public static final EnumC17018d UTC;
    public static final EnumC17018d WALL;

    /* renamed from: a */
    public static final /* synthetic */ EnumC17018d[] f49694a;

    public static EnumC17018d valueOf(String str) {
        return (EnumC17018d) Enum.valueOf(EnumC17018d.class, str);
    }

    public static EnumC17018d[] values() {
        return (EnumC17018d[]) f49694a.clone();
    }

    static {
        EnumC17018d enumC17018d = new EnumC17018d("UTC", 0);
        UTC = enumC17018d;
        EnumC17018d enumC17018d2 = new EnumC17018d("WALL", 1);
        WALL = enumC17018d2;
        EnumC17018d enumC17018d3 = new EnumC17018d(NameSpaceDO.TYPE_STANDARD, 2);
        STANDARD = enumC17018d3;
        f49694a = new EnumC17018d[]{enumC17018d, enumC17018d2, enumC17018d3};
    }
}
