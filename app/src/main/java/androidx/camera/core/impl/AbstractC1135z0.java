package androidx.camera.core.impl;

/* renamed from: androidx.camera.core.impl.z0 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1135z0 {
    /* renamed from: a */
    public static String m4480a(int i11) {
        switch (i11) {
            case 1:
                return "audio/3gpp";
            case 2:
                return "audio/amr-wb";
            case 3:
            case 4:
            case 5:
                return "audio/mp4a-latm";
            case 6:
                return "audio/vorbis";
            case 7:
                return "audio/opus";
            default:
                return "audio/none";
        }
    }

    /* renamed from: b */
    public static int m4481b(int i11) {
        if (i11 == 3) {
            return 2;
        }
        if (i11 != 4) {
            return i11 != 5 ? -1 : 39;
        }
        return 5;
    }

    /* renamed from: c */
    public static String m4482c(int i11) {
        switch (i11) {
            case 1:
                return "video/3gpp";
            case 2:
                return "video/avc";
            case 3:
                return "video/mp4v-es";
            case 4:
                return "video/x-vnd.on2.vp8";
            case 5:
                return "video/hevc";
            case 6:
                return "video/x-vnd.on2.vp9";
            case 7:
                return "video/dolby-vision";
            case 8:
                return "video/av01";
            default:
                return "video/none";
        }
    }
}
