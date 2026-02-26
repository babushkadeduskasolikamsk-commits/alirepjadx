package p598s2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;

/* renamed from: s2.k */
/* loaded from: classes.dex */
public class C21382k extends AbstractC21383l {
    /* renamed from: i */
    public static int m68647i(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p598s2.AbstractC21383l
    /* renamed from: a */
    public Typeface mo68625a(Context context, FontResourcesParserCompat.C1573c c1573c, Resources resources, int i11) throws IOException {
        try {
            FontFamily.Builder builder = null;
            for (FontResourcesParserCompat.C1574d c1574d : c1573c.m6988a()) {
                try {
                    Font fontBuild = new Font.Builder(resources, c1574d.m6990b()).setWeight(c1574d.m6993e()).setSlant(c1574d.m6994f() ? 1 : 0).setTtcIndex(c1574d.m6991c()).setFontVariationSettings(c1574d.m6992d()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m68649h(fontFamilyBuild, i11).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p598s2.AbstractC21383l
    /* renamed from: b */
    public Typeface mo68626b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C1600b[] c1600bArr, int i11) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (FontsContractCompat.C1600b c1600b : c1600bArr) {
                try {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(c1600b.m7115d(), "r", cancellationSignal);
                } catch (IOException unused) {
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(c1600b.m7116e()).setSlant(c1600b.m7117f() ? 1 : 0).setTtcIndex(c1600b.m7114c()).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th2) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m68649h(fontFamilyBuild, i11).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p598s2.AbstractC21383l
    /* renamed from: d */
    public Typeface mo68632d(Context context, Resources resources, int i11, String str, int i12) throws IOException {
        try {
            Font fontBuild = new Font.Builder(resources, i11).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p598s2.AbstractC21383l
    /* renamed from: g */
    public FontsContractCompat.C1600b mo68648g(FontsContractCompat.C1600b[] c1600bArr, int i11) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    /* renamed from: h */
    public final Font m68649h(FontFamily fontFamily, int i11) {
        FontStyle fontStyle = new FontStyle((i11 & 1) != 0 ? 700 : 400, (i11 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM68647i = m68647i(fontStyle, font.getStyle());
        for (int i12 = 1; i12 < fontFamily.getSize(); i12++) {
            Font font2 = fontFamily.getFont(i12);
            int iM68647i2 = m68647i(fontStyle, font2.getStyle());
            if (iM68647i2 < iM68647i) {
                font = font2;
                iM68647i = iM68647i2;
            }
        }
        return font;
    }
}
