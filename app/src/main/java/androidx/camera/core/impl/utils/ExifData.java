package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.core.util.AbstractC1614i;
import com.alibaba.wireless.security.SecExceptionCode;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class ExifData {

    /* renamed from: c */
    public static final String[] f3832c = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: d */
    public static final C1110i[] f3833d;

    /* renamed from: e */
    public static final C1110i[] f3834e;

    /* renamed from: f */
    public static final C1110i[] f3835f;

    /* renamed from: g */
    public static final C1110i[] f3836g;

    /* renamed from: h */
    public static final C1110i[] f3837h;

    /* renamed from: i */
    public static final C1110i[][] f3838i;

    /* renamed from: j */
    public static final HashSet f3839j;

    /* renamed from: a */
    public final List f3840a;

    /* renamed from: b */
    public final ByteOrder f3841b;

    public enum WhiteBalanceMode {
        AUTO,
        MANUAL
    }

    /* renamed from: androidx.camera.core.impl.utils.ExifData$a */
    public static /* synthetic */ class C1091a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3842a;

        static {
            int[] iArr = new int[CameraCaptureMetaData$FlashState.values().length];
            f3842a = iArr;
            try {
                iArr[CameraCaptureMetaData$FlashState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3842a[CameraCaptureMetaData$FlashState.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3842a[CameraCaptureMetaData$FlashState.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.ExifData$b */
    public static final class C1092b {

        /* renamed from: c */
        public static final Pattern f3843c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: d */
        public static final Pattern f3844d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: e */
        public static final Pattern f3845e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* renamed from: f */
        public static final List f3846f = Collections.list(new a());

        /* renamed from: a */
        public final List f3847a = Collections.list(new b());

        /* renamed from: b */
        public final ByteOrder f3848b;

        /* renamed from: androidx.camera.core.impl.utils.ExifData$b$a */
        public class a implements Enumeration {

            /* renamed from: a */
            public int f3849a = 0;

            @Override // java.util.Enumeration
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap nextElement() {
                HashMap map = new HashMap();
                for (C1110i c1110i : ExifData.f3838i[this.f3849a]) {
                    map.put(c1110i.f3921b, c1110i);
                }
                this.f3849a++;
                return map;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f3849a < ExifData.f3838i.length;
            }
        }

        /* renamed from: androidx.camera.core.impl.utils.ExifData$b$b */
        public class b implements Enumeration {

            /* renamed from: a */
            public int f3850a = 0;

            public b() {
            }

            @Override // java.util.Enumeration
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map nextElement() {
                this.f3850a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f3850a < ExifData.f3838i.length;
            }
        }

        /* renamed from: androidx.camera.core.impl.utils.ExifData$b$c */
        public class c implements Enumeration {

            /* renamed from: a */
            public final Enumeration f3852a;

            public c() {
                this.f3852a = Collections.enumeration(C1092b.this.f3847a);
            }

            @Override // java.util.Enumeration
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map nextElement() {
                return new HashMap((Map) this.f3852a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f3852a.hasMoreElements();
            }
        }

        public C1092b(ByteOrder byteOrder) {
            this.f3848b = byteOrder;
        }

        /* renamed from: b */
        public static Pair m4286b(String str) throws NumberFormatException {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair pairM4286b = m4286b(strArrSplit[0]);
                if (((Integer) pairM4286b.first).intValue() == 2) {
                    return pairM4286b;
                }
                for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                    Pair pairM4286b2 = m4286b(strArrSplit[i11]);
                    int iIntValue = (((Integer) pairM4286b2.first).equals(pairM4286b.first) || ((Integer) pairM4286b2.second).equals(pairM4286b.first)) ? ((Integer) pairM4286b.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairM4286b.second).intValue() == -1 || !(((Integer) pairM4286b2.first).equals(pairM4286b.second) || ((Integer) pairM4286b2.second).equals(pairM4286b.second))) ? -1 : ((Integer) pairM4286b.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairM4286b = new Pair(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairM4286b = new Pair(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairM4286b;
            }
            if (!str.contains("/")) {
                try {
                    try {
                        long j11 = Long.parseLong(str);
                        return (j11 < 0 || j11 > 65535) ? j11 < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                    } catch (NumberFormatException unused) {
                        Double.parseDouble(str);
                        return new Pair(12, -1);
                    }
                } catch (NumberFormatException unused2) {
                    return new Pair(2, -1);
                }
            }
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j12 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j13 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j12 >= 0 && j13 >= 0) {
                        if (j12 <= 2147483647L && j13 <= 2147483647L) {
                            return new Pair(10, 5);
                        }
                        return new Pair(5, -1);
                    }
                    return new Pair(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair(2, -1);
        }

        /* renamed from: a */
        public ExifData m4287a() throws NumberFormatException {
            ArrayList list = Collections.list(new c());
            if (!((Map) list.get(1)).isEmpty()) {
                m4289d("ExposureProgram", String.valueOf(0), list);
                m4289d("ExifVersion", "0230", list);
                m4289d("ComponentsConfiguration", "1,2,3,0", list);
                m4289d("MeteringMode", String.valueOf(0), list);
                m4289d("LightSource", String.valueOf(0), list);
                m4289d("FlashpixVersion", "0100", list);
                m4289d("FocalPlaneResolutionUnit", String.valueOf(2), list);
                m4289d("FileSource", String.valueOf(3), list);
                m4289d("SceneType", String.valueOf(1), list);
                m4289d("CustomRendered", String.valueOf(0), list);
                m4289d("SceneCaptureType", String.valueOf(0), list);
                m4289d("Contrast", String.valueOf(0), list);
                m4289d("Saturation", String.valueOf(0), list);
                m4289d("Sharpness", String.valueOf(0), list);
            }
            if (!((Map) list.get(2)).isEmpty()) {
                m4289d("GPSVersionID", "2300", list);
                m4289d("GPSSpeedRef", "K", list);
                m4289d("GPSTrackRef", "T", list);
                m4289d("GPSImgDirectionRef", "T", list);
                m4289d("GPSDestBearingRef", "T", list);
                m4289d("GPSDestDistanceRef", "K", list);
            }
            return new ExifData(this.f3848b, list);
        }

        /* renamed from: c */
        public C1092b m4288c(String str, String str2) throws NumberFormatException {
            m4290e(str, str2, this.f3847a);
            return this;
        }

        /* renamed from: d */
        public final void m4289d(String str, String str2, List list) throws NumberFormatException {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Map) it.next()).containsKey(str)) {
                    return;
                }
            }
            m4290e(str, str2, list);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        /* renamed from: e */
        public final void m4290e(java.lang.String r17, java.lang.String r18, java.util.List r19) throws java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 776
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.ExifData.C1092b.m4290e(java.lang.String, java.lang.String, java.util.List):void");
        }

        /* renamed from: f */
        public C1092b m4291f(long j11) {
            return m4288c("ExposureTime", String.valueOf(j11 / TimeUnit.SECONDS.toNanos(1L)));
        }

        /* renamed from: g */
        public C1092b m4292g(CameraCaptureMetaData$FlashState cameraCaptureMetaData$FlashState) throws NumberFormatException {
            int i11;
            if (cameraCaptureMetaData$FlashState == CameraCaptureMetaData$FlashState.UNKNOWN) {
                return this;
            }
            int i12 = C1091a.f3842a[cameraCaptureMetaData$FlashState.ordinal()];
            if (i12 == 1) {
                i11 = 0;
            } else if (i12 == 2) {
                i11 = 32;
            } else {
                if (i12 != 3) {
                    AbstractC0967c1.m3817l("ExifData", "Unknown flash state: " + cameraCaptureMetaData$FlashState);
                    return this;
                }
                i11 = 1;
            }
            if ((i11 & 1) == 1) {
                m4288c("LightSource", String.valueOf(4));
            }
            return m4288c("Flash", String.valueOf(i11));
        }

        /* renamed from: h */
        public C1092b m4293h(float f11) {
            return m4288c("FocalLength", new C1111j((long) (f11 * 1000.0f), 1000L).toString());
        }

        /* renamed from: i */
        public C1092b m4294i(int i11) {
            return m4288c("ImageLength", String.valueOf(i11));
        }

        /* renamed from: j */
        public C1092b m4295j(int i11) {
            return m4288c("ImageWidth", String.valueOf(i11));
        }

        /* renamed from: k */
        public C1092b m4296k(int i11) {
            return m4288c("SensitivityType", String.valueOf(3)).m4288c("PhotographicSensitivity", String.valueOf(Math.min(65535, i11)));
        }

        /* renamed from: l */
        public C1092b m4297l(float f11) {
            return m4288c("FNumber", String.valueOf(f11));
        }

        /* renamed from: m */
        public C1092b m4298m(int i11) {
            int i12;
            if (i11 == 0) {
                i12 = 1;
            } else if (i11 == 90) {
                i12 = 6;
            } else if (i11 == 180) {
                i12 = 3;
            } else if (i11 != 270) {
                AbstractC0967c1.m3817l("ExifData", "Unexpected orientation value: " + i11 + ". Must be one of 0, 90, 180, 270.");
                i12 = 0;
            } else {
                i12 = 8;
            }
            return m4288c("Orientation", String.valueOf(i12));
        }

        /* renamed from: n */
        public C1092b m4299n(WhiteBalanceMode whiteBalanceMode) {
            int iOrdinal = whiteBalanceMode.ordinal();
            return m4288c("WhiteBalance", iOrdinal != 0 ? iOrdinal != 1 ? null : String.valueOf(1) : String.valueOf(0));
        }
    }

    static {
        C1110i[] c1110iArr = {new C1110i("ImageWidth", 256, 3, 4), new C1110i("ImageLength", 257, 3, 4), new C1110i("Make", 271, 2), new C1110i("Model", 272, 2), new C1110i("Orientation", 274, 3), new C1110i("XResolution", 282, 5), new C1110i("YResolution", 283, 5), new C1110i("ResolutionUnit", 296, 3), new C1110i("Software", SecExceptionCode.SEC_ERROR_STA_INCORRECT_DATA_FILE_DATA, 2), new C1110i("DateTime", SecExceptionCode.SEC_ERROR_STA_KEY_NOT_EXISTED, 2), new C1110i("YCbCrPositioning", 531, 3), new C1110i("SubIFDPointer", 330, 4), new C1110i("ExifIFDPointer", 34665, 4), new C1110i("GPSInfoIFDPointer", 34853, 4)};
        f3833d = c1110iArr;
        C1110i[] c1110iArr2 = {new C1110i("ExposureTime", 33434, 5), new C1110i("FNumber", 33437, 5), new C1110i("ExposureProgram", 34850, 3), new C1110i("PhotographicSensitivity", 34855, 3), new C1110i("SensitivityType", 34864, 3), new C1110i("ExifVersion", 36864, 2), new C1110i("DateTimeOriginal", 36867, 2), new C1110i("DateTimeDigitized", 36868, 2), new C1110i("ComponentsConfiguration", 37121, 7), new C1110i("ShutterSpeedValue", 37377, 10), new C1110i("ApertureValue", 37378, 5), new C1110i("BrightnessValue", 37379, 10), new C1110i("ExposureBiasValue", 37380, 10), new C1110i("MaxApertureValue", 37381, 5), new C1110i("MeteringMode", 37383, 3), new C1110i("LightSource", 37384, 3), new C1110i("Flash", 37385, 3), new C1110i("FocalLength", 37386, 5), new C1110i("SubSecTime", 37520, 2), new C1110i("SubSecTimeOriginal", 37521, 2), new C1110i("SubSecTimeDigitized", 37522, 2), new C1110i("FlashpixVersion", 40960, 7), new C1110i("ColorSpace", 40961, 3), new C1110i("PixelXDimension", 40962, 3, 4), new C1110i("PixelYDimension", 40963, 3, 4), new C1110i("InteroperabilityIFDPointer", 40965, 4), new C1110i("FocalPlaneResolutionUnit", 41488, 3), new C1110i("SensingMethod", 41495, 3), new C1110i("FileSource", 41728, 7), new C1110i("SceneType", 41729, 7), new C1110i("CustomRendered", 41985, 3), new C1110i("ExposureMode", 41986, 3), new C1110i("WhiteBalance", 41987, 3), new C1110i("SceneCaptureType", 41990, 3), new C1110i("Contrast", 41992, 3), new C1110i("Saturation", 41993, 3), new C1110i("Sharpness", 41994, 3)};
        f3834e = c1110iArr2;
        C1110i[] c1110iArr3 = {new C1110i("GPSVersionID", 0, 1), new C1110i("GPSLatitudeRef", 1, 2), new C1110i("GPSLatitude", 2, 5, 10), new C1110i("GPSLongitudeRef", 3, 2), new C1110i("GPSLongitude", 4, 5, 10), new C1110i("GPSAltitudeRef", 5, 1), new C1110i("GPSAltitude", 6, 5), new C1110i("GPSTimeStamp", 7, 5), new C1110i("GPSSpeedRef", 12, 2), new C1110i("GPSTrackRef", 14, 2), new C1110i("GPSImgDirectionRef", 16, 2), new C1110i("GPSDestBearingRef", 23, 2), new C1110i("GPSDestDistanceRef", 25, 2)};
        f3835f = c1110iArr3;
        f3836g = new C1110i[]{new C1110i("SubIFDPointer", 330, 4), new C1110i("ExifIFDPointer", 34665, 4), new C1110i("GPSInfoIFDPointer", 34853, 4), new C1110i("InteroperabilityIFDPointer", 40965, 4)};
        C1110i[] c1110iArr4 = {new C1110i("InteroperabilityIndex", 1, 2)};
        f3837h = c1110iArr4;
        f3838i = new C1110i[][]{c1110iArr, c1110iArr2, c1110iArr3, c1110iArr4};
        f3839j = new HashSet(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    public ExifData(ByteOrder byteOrder, List list) {
        AbstractC1614i.m7171j(list.size() == f3838i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f3841b = byteOrder;
        this.f3840a = list;
    }

    /* renamed from: a */
    public static C1092b m4282a() {
        return new C1092b(ByteOrder.BIG_ENDIAN).m4288c("Orientation", String.valueOf(1)).m4288c("XResolution", "72/1").m4288c("YResolution", "72/1").m4288c("ResolutionUnit", String.valueOf(2)).m4288c("YCbCrPositioning", String.valueOf(1)).m4288c("Make", Build.MANUFACTURER).m4288c("Model", Build.MODEL);
    }

    /* renamed from: b */
    public static ExifData m4283b(InterfaceC1197x0 interfaceC1197x0, int i11) {
        C1092b c1092bM4282a = m4282a();
        if (interfaceC1197x0.mo3780A1() != null) {
            interfaceC1197x0.mo3780A1().mo3791a(c1092bM4282a);
        }
        c1092bM4282a.m4298m(i11);
        return c1092bM4282a.m4295j(interfaceC1197x0.mo3785r()).m4294i(interfaceC1197x0.mo3784q()).m4287a();
    }

    /* renamed from: c */
    public Map m4284c(int i11) {
        AbstractC1614i.m7164c(i11, 0, f3838i.length, "Invalid IFD index: " + i11 + ". Index should be between [0, EXIF_TAGS.length] ");
        return (Map) this.f3840a.get(i11);
    }

    /* renamed from: d */
    public ByteOrder m4285d() {
        return this.f3841b;
    }
}
