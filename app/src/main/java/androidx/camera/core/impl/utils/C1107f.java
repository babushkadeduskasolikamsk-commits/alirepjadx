package androidx.camera.core.impl.utils;

import android.location.Location;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.InterfaceC1197x0;
import androidx.exifinterface.media.ExifInterface;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* renamed from: androidx.camera.core.impl.utils.f */
/* loaded from: classes3.dex */
public final class C1107f {

    /* renamed from: c */
    public static final String f3896c = "f";

    /* renamed from: d */
    public static final ThreadLocal f3897d = new a();

    /* renamed from: e */
    public static final ThreadLocal f3898e = new b();

    /* renamed from: f */
    public static final ThreadLocal f3899f = new c();

    /* renamed from: g */
    public static final List f3900g = m4352n();

    /* renamed from: h */
    public static final List f3901h = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* renamed from: a */
    public final ExifInterface f3902a;

    /* renamed from: b */
    public boolean f3903b = false;

    /* renamed from: androidx.camera.core.impl.utils.f$a */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.f$b */
    public class b extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.f$c */
    public class c extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.f$d */
    public static final class d {

        /* renamed from: androidx.camera.core.impl.utils.f$d$a */
        public static final class a {

            /* renamed from: a */
            public final double f3904a;

            public a(double d11) {
                this.f3904a = d11;
            }

            /* renamed from: a */
            public double m4377a() {
                return this.f3904a / 2.23694d;
            }
        }

        /* renamed from: a */
        public static a m4374a(double d11) {
            return new a(d11 * 0.621371d);
        }

        /* renamed from: b */
        public static a m4375b(double d11) {
            return new a(d11 * 1.15078d);
        }

        /* renamed from: c */
        public static a m4376c(double d11) {
            return new a(d11);
        }
    }

    public C1107f(ExifInterface exifInterface) {
        this.f3902a = exifInterface;
    }

    /* renamed from: c */
    public static Date m4344c(String str) {
        return ((SimpleDateFormat) f3897d.get()).parse(str);
    }

    /* renamed from: d */
    public static Date m4345d(String str) {
        return ((SimpleDateFormat) f3899f.get()).parse(str);
    }

    /* renamed from: e */
    public static Date m4346e(String str) {
        return ((SimpleDateFormat) f3898e.get()).parse(str);
    }

    /* renamed from: f */
    public static String m4347f(long j11) {
        return ((SimpleDateFormat) f3899f.get()).format(new Date(j11));
    }

    /* renamed from: h */
    public static C1107f m4348h(File file) {
        return m4349i(file.toString());
    }

    /* renamed from: i */
    public static C1107f m4349i(String str) {
        return new C1107f(new ExifInterface(str));
    }

    /* renamed from: j */
    public static C1107f m4350j(InterfaceC1197x0 interfaceC1197x0) {
        ByteBuffer byteBufferMo3786f = interfaceC1197x0.mo3782N0()[0].mo3786f();
        byteBufferMo3786f.rewind();
        byte[] bArr = new byte[byteBufferMo3786f.capacity()];
        byteBufferMo3786f.get(bArr);
        return m4351k(new ByteArrayInputStream(bArr));
    }

    /* renamed from: k */
    public static C1107f m4351k(InputStream inputStream) {
        return new C1107f(new ExifInterface(inputStream));
    }

    /* renamed from: n */
    public static List m4352n() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    /* renamed from: A */
    public void m4353A() throws Throwable {
        if (!this.f3903b) {
            m4354a();
        }
        this.f3902a.m9380d0();
    }

    /* renamed from: a */
    public final void m4354a() throws NumberFormatException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM4347f = m4347f(jCurrentTimeMillis);
        this.f3902a.m9386i0("DateTime", strM4347f);
        try {
            this.f3902a.m9386i0("SubSecTime", Long.toString(jCurrentTimeMillis - m4345d(strM4347f).getTime()));
        } catch (ParseException unused) {
        }
    }

    /* renamed from: b */
    public void m4355b(Location location) throws NumberFormatException {
        this.f3902a.m9388j0(location);
    }

    /* renamed from: g */
    public void m4356g(C1107f c1107f) throws NumberFormatException {
        ArrayList<String> arrayList = new ArrayList(f3900g);
        arrayList.removeAll(f3901h);
        for (String str : arrayList) {
            String strM9393m = this.f3902a.m9393m(str);
            String strM9393m2 = c1107f.f3902a.m9393m(str);
            if (strM9393m != null && !strM9393m.equals(strM9393m2)) {
                c1107f.f3902a.m9386i0(str, strM9393m);
            }
        }
    }

    /* renamed from: l */
    public void m4357l() throws NumberFormatException {
        int i11;
        switch (m4362r()) {
            case 2:
                i11 = 1;
                break;
            case 3:
                i11 = 4;
                break;
            case 4:
                i11 = 3;
                break;
            case 5:
                i11 = 6;
                break;
            case 6:
                i11 = 5;
                break;
            case 7:
                i11 = 8;
                break;
            case 8:
                i11 = 7;
                break;
            default:
                i11 = 2;
                break;
        }
        this.f3902a.m9386i0("Orientation", String.valueOf(i11));
    }

    /* renamed from: m */
    public void m4358m() throws NumberFormatException {
        int i11;
        switch (m4362r()) {
            case 2:
                i11 = 3;
                break;
            case 3:
                i11 = 2;
                break;
            case 4:
                i11 = 1;
                break;
            case 5:
                i11 = 8;
                break;
            case 6:
                i11 = 7;
                break;
            case 7:
                i11 = 6;
                break;
            case 8:
                i11 = 5;
                break;
            default:
                i11 = 4;
                break;
        }
        this.f3902a.m9386i0("Orientation", String.valueOf(i11));
    }

    /* renamed from: o */
    public String m4359o() {
        return this.f3902a.m9393m("ImageDescription");
    }

    /* renamed from: p */
    public int m4360p() {
        return this.f3902a.m9396o("ImageLength", 0);
    }

    /* renamed from: q */
    public Location m4361q() {
        double dM4377a;
        String strM9393m = this.f3902a.m9393m("GPSProcessingMethod");
        double[] dArrM9403s = this.f3902a.m9403s();
        double dM9391l = this.f3902a.m9391l(0.0d);
        double dM9394n = this.f3902a.m9394n("GPSSpeed", 0.0d);
        String strM9393m2 = this.f3902a.m9393m("GPSSpeedRef");
        if (strM9393m2 == null) {
            strM9393m2 = "K";
        }
        long jM4369y = m4369y(this.f3902a.m9393m("GPSDateStamp"), this.f3902a.m9393m("GPSTimeStamp"));
        if (dArrM9403s == null) {
            return null;
        }
        if (strM9393m == null) {
            strM9393m = f3896c;
        }
        Location location = new Location(strM9393m);
        location.setLatitude(dArrM9403s[0]);
        location.setLongitude(dArrM9403s[1]);
        if (dM9391l != 0.0d) {
            location.setAltitude(dM9391l);
        }
        if (dM9394n != 0.0d) {
            int iHashCode = strM9393m2.hashCode();
            if (iHashCode == 75) {
                strM9393m2.equals("K");
            } else if (iHashCode != 77) {
                if (iHashCode == 78 && strM9393m2.equals("N")) {
                    dM4377a = d.m4375b(dM9394n).m4377a();
                }
                location.setSpeed((float) dM4377a);
            } else {
                if (strM9393m2.equals("M")) {
                    dM4377a = d.m4376c(dM9394n).m4377a();
                }
                location.setSpeed((float) dM4377a);
            }
            dM4377a = d.m4374a(dM9394n).m4377a();
            location.setSpeed((float) dM4377a);
        }
        if (jM4369y != -1) {
            location.setTime(jM4369y);
        }
        return location;
    }

    /* renamed from: r */
    public int m4362r() {
        return this.f3902a.m9396o("Orientation", 0);
    }

    /* renamed from: s */
    public int m4363s() {
        switch (m4362r()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* renamed from: t */
    public long m4364t() throws NumberFormatException {
        long jM4368x = m4368x(this.f3902a.m9393m("DateTimeOriginal"));
        if (jM4368x == -1) {
            return -1L;
        }
        String strM9393m = this.f3902a.m9393m("SubSecTimeOriginal");
        if (strM9393m == null) {
            return jM4368x;
        }
        try {
            long j11 = Long.parseLong(strM9393m);
            while (j11 > 1000) {
                j11 /= 10;
            }
            return jM4368x + j11;
        } catch (NumberFormatException unused) {
            return jM4368x;
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(m4365u()), Integer.valueOf(m4360p()), Integer.valueOf(m4363s()), Boolean.valueOf(m4367w()), Boolean.valueOf(m4366v()), m4361q(), Long.valueOf(m4364t()), m4359o());
    }

    /* renamed from: u */
    public int m4365u() {
        return this.f3902a.m9396o("ImageWidth", 0);
    }

    /* renamed from: v */
    public boolean m4366v() {
        return m4362r() == 2;
    }

    /* renamed from: w */
    public boolean m4367w() {
        int iM4362r = m4362r();
        return iM4362r == 4 || iM4362r == 5 || iM4362r == 7;
    }

    /* renamed from: x */
    public final long m4368x(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return m4345d(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    /* renamed from: y */
    public final long m4369y(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return m4344c(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return m4346e(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return m4368x(str + " " + str2);
    }

    /* renamed from: z */
    public void m4370z(int i11) throws NumberFormatException {
        if (i11 % 90 != 0) {
            AbstractC0967c1.m3817l(f3896c, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i11)));
            this.f3902a.m9386i0("Orientation", String.valueOf(0));
            return;
        }
        int i12 = i11 % 360;
        int iM4362r = m4362r();
        while (i12 < 0) {
            i12 += 90;
            switch (iM4362r) {
                case 2:
                    iM4362r = 5;
                    break;
                case 3:
                case 8:
                    iM4362r = 6;
                    break;
                case 4:
                    iM4362r = 7;
                    break;
                case 5:
                    iM4362r = 4;
                    break;
                case 6:
                    iM4362r = 1;
                    break;
                case 7:
                    iM4362r = 2;
                    break;
                default:
                    iM4362r = 8;
                    break;
            }
        }
        while (i12 > 0) {
            i12 -= 90;
            switch (iM4362r) {
                case 2:
                    iM4362r = 7;
                    break;
                case 3:
                    iM4362r = 8;
                    break;
                case 4:
                    iM4362r = 5;
                    break;
                case 5:
                    iM4362r = 2;
                    break;
                case 6:
                    iM4362r = 3;
                    break;
                case 7:
                    iM4362r = 4;
                    break;
                case 8:
                    iM4362r = 1;
                    break;
                default:
                    iM4362r = 6;
                    break;
            }
        }
        this.f3902a.m9386i0("Orientation", String.valueOf(iM4362r));
    }
}
