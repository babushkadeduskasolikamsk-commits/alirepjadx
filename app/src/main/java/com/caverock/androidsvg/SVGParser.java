package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import com.adjust.sdk.Constants;
import com.alibaba.wireless.security.SecExceptionCode;
import com.caverock.androidsvg.CSSParser;
import com.caverock.androidsvg.PreserveAspectRatio;
import com.caverock.androidsvg.SVG;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.taobao.accs.AccsClientConfig;
import com.taobao.orange.OConstant;
import io.appmetrica.analytics.impl.C16177c9;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import kotlin.KotlinVersion;
import kotlin.p369io.encoding.Base64;
import org.android.agoo.message.MessageService;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p502q.InterfaceC20330q;
import p764y.C23082f;

/* loaded from: classes4.dex */
public class SVGParser {

    /* renamed from: d */
    public int f26387d;

    /* renamed from: a */
    public SVG f26384a = null;

    /* renamed from: b */
    public SVG.InterfaceC8490h0 f26385b = null;

    /* renamed from: c */
    public boolean f26386c = false;

    /* renamed from: e */
    public boolean f26388e = false;

    /* renamed from: f */
    public SVGElem f26389f = null;

    /* renamed from: g */
    public StringBuilder f26390g = null;

    /* renamed from: h */
    public boolean f26391h = false;

    /* renamed from: i */
    public StringBuilder f26392i = null;

    public enum SVGAttr {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;

        private static final Map<String, SVGAttr> cache = new HashMap();

        static {
            for (SVGAttr sVGAttr : values()) {
                if (sVGAttr == CLASS) {
                    cache.put("class", sVGAttr);
                } else {
                    if (sVGAttr != UNSUPPORTED) {
                        cache.put(sVGAttr.name().replace('_', '-'), sVGAttr);
                    }
                }
            }
        }

        public static SVGAttr fromString(String str) {
            SVGAttr sVGAttr = cache.get(str);
            return sVGAttr != null ? sVGAttr : UNSUPPORTED;
        }
    }

    public enum SVGElem {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;

        private static final Map<String, SVGElem> cache = new HashMap();

        static {
            for (SVGElem sVGElem : values()) {
                if (sVGElem == SWITCH) {
                    cache.put(UCCore.LEGACY_EVENT_SWITCH, sVGElem);
                } else if (sVGElem != UNSUPPORTED) {
                    cache.put(sVGElem.name(), sVGElem);
                }
            }
        }

        public static SVGElem fromString(String str) {
            SVGElem sVGElem = cache.get(str);
            return sVGElem != null ? sVGElem : UNSUPPORTED;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVGParser$a */
    public static /* synthetic */ class C8530a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26411a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f26412b;

        static {
            int[] iArr = new int[SVGAttr.values().length];
            f26412b = iArr;
            try {
                iArr[SVGAttr.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26412b[SVGAttr.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26412b[SVGAttr.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26412b[SVGAttr.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26412b[SVGAttr.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26412b[SVGAttr.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26412b[SVGAttr.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26412b[SVGAttr.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26412b[SVGAttr.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26412b[SVGAttr.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26412b[SVGAttr.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26412b[SVGAttr.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26412b[SVGAttr.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26412b[SVGAttr.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26412b[SVGAttr.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f26412b[SVGAttr.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f26412b[SVGAttr.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f26412b[SVGAttr.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f26412b[SVGAttr.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f26412b[SVGAttr.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f26412b[SVGAttr.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f26412b[SVGAttr.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f26412b[SVGAttr.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f26412b[SVGAttr.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f26412b[SVGAttr.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f26412b[SVGAttr.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f26412b[SVGAttr.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f26412b[SVGAttr.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f26412b[SVGAttr.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f26412b[SVGAttr.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f26412b[SVGAttr.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f26412b[SVGAttr.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f26412b[SVGAttr.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f26412b[SVGAttr.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f26412b[SVGAttr.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f26412b[SVGAttr.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f26412b[SVGAttr.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f26412b[SVGAttr.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f26412b[SVGAttr.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f26412b[SVGAttr.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f26412b[SVGAttr.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f26412b[SVGAttr.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f26412b[SVGAttr.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f26412b[SVGAttr.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f26412b[SVGAttr.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f26412b[SVGAttr.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f26412b[SVGAttr.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f26412b[SVGAttr.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f26412b[SVGAttr.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f26412b[SVGAttr.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f26412b[SVGAttr.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f26412b[SVGAttr.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f26412b[SVGAttr.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f26412b[SVGAttr.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f26412b[SVGAttr.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f26412b[SVGAttr.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f26412b[SVGAttr.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f26412b[SVGAttr.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f26412b[SVGAttr.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f26412b[SVGAttr.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f26412b[SVGAttr.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f26412b[SVGAttr.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f26412b[SVGAttr.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f26412b[SVGAttr.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f26412b[SVGAttr.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f26412b[SVGAttr.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f26412b[SVGAttr.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f26412b[SVGAttr.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f26412b[SVGAttr.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f26412b[SVGAttr.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f26412b[SVGAttr.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f26412b[SVGAttr.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f26412b[SVGAttr.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f26412b[SVGAttr.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f26412b[SVGAttr.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f26412b[SVGAttr.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f26412b[SVGAttr.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f26412b[SVGAttr.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f26412b[SVGAttr.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f26412b[SVGAttr.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f26412b[SVGAttr.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f26412b[SVGAttr.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f26412b[SVGAttr.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f26412b[SVGAttr.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f26412b[SVGAttr.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f26412b[SVGAttr.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f26412b[SVGAttr.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f26412b[SVGAttr.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                f26412b[SVGAttr.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[SVGElem.values().length];
            f26411a = iArr2;
            try {
                iArr2[SVGElem.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f26411a[SVGElem.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f26411a[SVGElem.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f26411a[SVGElem.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f26411a[SVGElem.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f26411a[SVGElem.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f26411a[SVGElem.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f26411a[SVGElem.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                f26411a[SVGElem.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f26411a[SVGElem.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                f26411a[SVGElem.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f26411a[SVGElem.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f26411a[SVGElem.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f26411a[SVGElem.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f26411a[SVGElem.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f26411a[SVGElem.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f26411a[SVGElem.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                f26411a[SVGElem.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f26411a[SVGElem.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                f26411a[SVGElem.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f26411a[SVGElem.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f26411a[SVGElem.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                f26411a[SVGElem.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f26411a[SVGElem.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f26411a[SVGElem.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f26411a[SVGElem.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f26411a[SVGElem.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f26411a[SVGElem.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                f26411a[SVGElem.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f26411a[SVGElem.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                f26411a[SVGElem.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    /* renamed from: com.caverock.androidsvg.SVGParser$b */
    public static class C8531b {

        /* renamed from: a */
        public static final Map f26413a;

        static {
            HashMap map = new HashMap(10);
            f26413a = map;
            map.put("none", PreserveAspectRatio.Alignment.none);
            map.put("xMinYMin", PreserveAspectRatio.Alignment.xMinYMin);
            map.put("xMidYMin", PreserveAspectRatio.Alignment.xMidYMin);
            map.put("xMaxYMin", PreserveAspectRatio.Alignment.xMaxYMin);
            map.put("xMinYMid", PreserveAspectRatio.Alignment.xMinYMid);
            map.put("xMidYMid", PreserveAspectRatio.Alignment.xMidYMid);
            map.put("xMaxYMid", PreserveAspectRatio.Alignment.xMaxYMid);
            map.put("xMinYMax", PreserveAspectRatio.Alignment.xMinYMax);
            map.put("xMidYMax", PreserveAspectRatio.Alignment.xMidYMax);
            map.put("xMaxYMax", PreserveAspectRatio.Alignment.xMaxYMax);
        }

        /* renamed from: a */
        public static PreserveAspectRatio.Alignment m32199a(String str) {
            return (PreserveAspectRatio.Alignment) f26413a.get(str);
        }
    }

    /* renamed from: com.caverock.androidsvg.SVGParser$c */
    public static class C8532c {

        /* renamed from: a */
        public static final Map f26414a;

        static {
            HashMap map = new HashMap(47);
            f26414a = map;
            map.put("aliceblue", -984833);
            map.put("antiquewhite", -332841);
            map.put("aqua", -16711681);
            map.put("aquamarine", -8388652);
            map.put("azure", -983041);
            map.put("beige", -657956);
            map.put("bisque", -6972);
            map.put("black", Integer.valueOf(UCExtension.EXTEND_INPUT_TYPE_MASK));
            map.put("blanchedalmond", -5171);
            map.put("blue", -16776961);
            map.put("blueviolet", -7722014);
            map.put("brown", -5952982);
            map.put("burlywood", -2180985);
            map.put("cadetblue", -10510688);
            map.put("chartreuse", -8388864);
            map.put("chocolate", -2987746);
            map.put("coral", -32944);
            map.put("cornflowerblue", -10185235);
            map.put("cornsilk", -1828);
            map.put("crimson", -2354116);
            map.put("cyan", -16711681);
            map.put("darkblue", -16777077);
            map.put("darkcyan", -16741493);
            map.put("darkgoldenrod", -4684277);
            map.put("darkgray", -5658199);
            map.put("darkgreen", -16751616);
            map.put("darkgrey", -5658199);
            map.put("darkkhaki", -4343957);
            map.put("darkmagenta", -7667573);
            map.put("darkolivegreen", -11179217);
            map.put("darkorange", -29696);
            map.put("darkorchid", -6737204);
            map.put("darkred", -7667712);
            map.put("darksalmon", -1468806);
            map.put("darkseagreen", -7357297);
            map.put("darkslateblue", -12042869);
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            map.put("darkturquoise", -16724271);
            map.put("darkviolet", -7077677);
            map.put("deeppink", -60269);
            map.put("deepskyblue", -16728065);
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            map.put("dodgerblue", -14774017);
            map.put("firebrick", -5103070);
            map.put("floralwhite", -1296);
            map.put("forestgreen", -14513374);
            map.put("fuchsia", -65281);
            map.put("gainsboro", -2302756);
            map.put("ghostwhite", -460545);
            map.put("gold", -10496);
            map.put("goldenrod", -2448096);
            map.put("gray", -8355712);
            map.put("green", -16744448);
            map.put("greenyellow", -5374161);
            map.put("grey", -8355712);
            map.put("honeydew", -983056);
            map.put("hotpink", -38476);
            map.put("indianred", -3318692);
            map.put("indigo", -11861886);
            map.put("ivory", -16);
            map.put("khaki", -989556);
            map.put("lavender", -1644806);
            map.put("lavenderblush", -3851);
            map.put("lawngreen", -8586240);
            map.put("lemonchiffon", -1331);
            map.put("lightblue", -5383962);
            map.put("lightcoral", -1015680);
            map.put("lightcyan", -2031617);
            map.put("lightgoldenrodyellow", -329006);
            map.put("lightgray", -2894893);
            map.put("lightgreen", -7278960);
            map.put("lightgrey", -2894893);
            map.put("lightpink", -18751);
            map.put("lightsalmon", -24454);
            map.put("lightseagreen", -14634326);
            map.put("lightskyblue", -7876870);
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            map.put("lightsteelblue", -5192482);
            map.put("lightyellow", -32);
            map.put("lime", -16711936);
            map.put("limegreen", -13447886);
            map.put("linen", -331546);
            map.put("magenta", -65281);
            map.put("maroon", -8388608);
            map.put("mediumaquamarine", -10039894);
            map.put("mediumblue", -16777011);
            map.put("mediumorchid", -4565549);
            map.put("mediumpurple", -7114533);
            map.put("mediumseagreen", -12799119);
            map.put("mediumslateblue", -8689426);
            map.put("mediumspringgreen", -16713062);
            map.put("mediumturquoise", -12004916);
            map.put("mediumvioletred", -3730043);
            map.put("midnightblue", -15132304);
            map.put("mintcream", -655366);
            map.put("mistyrose", -6943);
            map.put("moccasin", -6987);
            map.put("navajowhite", -8531);
            map.put("navy", -16777088);
            map.put("oldlace", -133658);
            map.put("olive", -8355840);
            map.put("olivedrab", -9728477);
            map.put(OConstant.ORANGE, -23296);
            map.put("orangered", -47872);
            map.put("orchid", -2461482);
            map.put("palegoldenrod", -1120086);
            map.put("palegreen", -6751336);
            map.put("paleturquoise", -5247250);
            map.put("palevioletred", -2396013);
            map.put("papayawhip", -4139);
            map.put("peachpuff", -9543);
            map.put("peru", -3308225);
            map.put("pink", -16181);
            map.put("plum", -2252579);
            map.put("powderblue", -5185306);
            map.put("purple", -8388480);
            map.put("rebeccapurple", -10079335);
            map.put("red", -65536);
            map.put("rosybrown", -4419697);
            map.put("royalblue", -12490271);
            map.put("saddlebrown", -7650029);
            map.put("salmon", -360334);
            map.put("sandybrown", -744352);
            map.put("seagreen", -13726889);
            map.put("seashell", -2578);
            map.put("sienna", -6270419);
            map.put("silver", -4144960);
            map.put("skyblue", -7876885);
            map.put("slateblue", -9807155);
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            map.put("snow", -1286);
            map.put("springgreen", -16711809);
            map.put("steelblue", -12156236);
            map.put("tan", -2968436);
            map.put("teal", -16744320);
            map.put("thistle", -2572328);
            map.put("tomato", -40121);
            map.put("turquoise", -12525360);
            map.put("violet", -1146130);
            map.put("wheat", -663885);
            map.put("white", -1);
            map.put("whitesmoke", -657931);
            map.put("yellow", -256);
            map.put("yellowgreen", -6632142);
            map.put("transparent", 0);
        }

        /* renamed from: a */
        public static Integer m32200a(String str) {
            return (Integer) f26414a.get(str);
        }
    }

    /* renamed from: com.caverock.androidsvg.SVGParser$d */
    public static class C8533d {

        /* renamed from: a */
        public static final Map f26415a;

        static {
            HashMap map = new HashMap(9);
            f26415a = map;
            SVG.Unit unit = SVG.Unit.pt;
            map.put("xx-small", new SVG.C8503o(0.694f, unit));
            map.put("x-small", new SVG.C8503o(0.833f, unit));
            map.put(Constants.SMALL, new SVG.C8503o(10.0f, unit));
            map.put("medium", new SVG.C8503o(12.0f, unit));
            map.put(Constants.LARGE, new SVG.C8503o(14.4f, unit));
            map.put("x-large", new SVG.C8503o(17.3f, unit));
            map.put("xx-large", new SVG.C8503o(20.7f, unit));
            SVG.Unit unit2 = SVG.Unit.percent;
            map.put("smaller", new SVG.C8503o(83.33f, unit2));
            map.put("larger", new SVG.C8503o(120.0f, unit2));
        }

        /* renamed from: a */
        public static SVG.C8503o m32201a(String str) {
            return (SVG.C8503o) f26415a.get(str);
        }
    }

    /* renamed from: com.caverock.androidsvg.SVGParser$e */
    public static class C8534e {

        /* renamed from: a */
        public static final Map f26416a;

        static {
            HashMap map = new HashMap(13);
            f26416a = map;
            map.put(Constants.NORMAL, 400);
            map.put("bold", 700);
            map.put("bolder", 1);
            map.put("lighter", -1);
            map.put(MessageService.MSG_DB_COMPLETE, 100);
            map.put("200", 200);
            map.put("300", 300);
            map.put("400", 400);
            map.put("500", 500);
            map.put("600", 600);
            map.put("700", 700);
            map.put("800", 800);
            map.put("900", 900);
        }

        /* renamed from: a */
        public static Integer m32202a(String str) {
            return (Integer) f26416a.get(str);
        }
    }

    /* renamed from: com.caverock.androidsvg.SVGParser$f */
    public class C8535f extends DefaultHandler2 {
        public C8535f() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i11, int i12) {
            SVGParser.this.m32172c1(new String(cArr, i11, i12));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() {
            SVGParser.this.m32188o();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            SVGParser.this.m32189p(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
            SVGParser.this.m32191r(str, SVGParser.this.m32196x0(new C8536g(str2)));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() {
            SVGParser.this.m32163W0();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
            SVGParser.this.m32165X0(str, str2, str3, attributes);
        }

        public /* synthetic */ C8535f(SVGParser sVGParser, C8530a c8530a) {
            this();
        }
    }

    /* renamed from: com.caverock.androidsvg.SVGParser$g */
    public static class C8536g {

        /* renamed from: a */
        public String f26418a;

        /* renamed from: c */
        public int f26420c;

        /* renamed from: b */
        public int f26419b = 0;

        /* renamed from: d */
        public C8539b f26421d = new C8539b();

        public C8536g(String str) {
            this.f26420c = 0;
            String strTrim = str.trim();
            this.f26418a = strTrim;
            this.f26420c = strTrim.length();
        }

        /* renamed from: A */
        public void m32203A() {
            while (true) {
                int i11 = this.f26419b;
                if (i11 >= this.f26420c || !m32214k(this.f26418a.charAt(i11))) {
                    return;
                } else {
                    this.f26419b++;
                }
            }
        }

        /* renamed from: a */
        public int m32204a() {
            int i11 = this.f26419b;
            int i12 = this.f26420c;
            if (i11 == i12) {
                return -1;
            }
            int i13 = i11 + 1;
            this.f26419b = i13;
            if (i13 < i12) {
                return this.f26418a.charAt(i13);
            }
            return -1;
        }

        /* renamed from: b */
        public String m32205b() {
            int i11 = this.f26419b;
            while (!m32211h() && !m32214k(this.f26418a.charAt(this.f26419b))) {
                this.f26419b++;
            }
            String strSubstring = this.f26418a.substring(i11, this.f26419b);
            this.f26419b = i11;
            return strSubstring;
        }

        /* renamed from: c */
        public Boolean m32206c(Object obj) {
            if (obj == null) {
                return null;
            }
            m32229z();
            return m32216m();
        }

        /* renamed from: d */
        public float m32207d(float f11) {
            if (Float.isNaN(f11)) {
                return Float.NaN;
            }
            m32229z();
            return m32217n();
        }

        /* renamed from: e */
        public float m32208e(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            m32229z();
            return m32217n();
        }

        /* renamed from: f */
        public boolean m32209f(char c11) {
            int i11 = this.f26419b;
            boolean z11 = i11 < this.f26420c && this.f26418a.charAt(i11) == c11;
            if (z11) {
                this.f26419b++;
            }
            return z11;
        }

        /* renamed from: g */
        public boolean m32210g(String str) {
            int length = str.length();
            int i11 = this.f26419b;
            boolean z11 = i11 <= this.f26420c - length && this.f26418a.substring(i11, i11 + length).equals(str);
            if (z11) {
                this.f26419b += length;
            }
            return z11;
        }

        /* renamed from: h */
        public boolean m32211h() {
            return this.f26419b == this.f26420c;
        }

        /* renamed from: i */
        public boolean m32212i() {
            int i11 = this.f26419b;
            if (i11 == this.f26420c) {
                return false;
            }
            char cCharAt = this.f26418a.charAt(i11);
            if (cCharAt < 'a' || cCharAt > 'z') {
                return cCharAt >= 'A' && cCharAt <= 'Z';
            }
            return true;
        }

        /* renamed from: j */
        public boolean m32213j(int i11) {
            return i11 == 10 || i11 == 13;
        }

        /* renamed from: k */
        public boolean m32214k(int i11) {
            return i11 == 32 || i11 == 10 || i11 == 13 || i11 == 9;
        }

        /* renamed from: l */
        public Integer m32215l() {
            int i11 = this.f26419b;
            if (i11 == this.f26420c) {
                return null;
            }
            String str = this.f26418a;
            this.f26419b = i11 + 1;
            return Integer.valueOf(str.charAt(i11));
        }

        /* renamed from: m */
        public Boolean m32216m() {
            int i11 = this.f26419b;
            if (i11 == this.f26420c) {
                return null;
            }
            char cCharAt = this.f26418a.charAt(i11);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.f26419b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        /* renamed from: n */
        public float m32217n() {
            float fM32235b = this.f26421d.m32235b(this.f26418a, this.f26419b, this.f26420c);
            if (!Float.isNaN(fM32235b)) {
                this.f26419b = this.f26421d.m32234a();
            }
            return fM32235b;
        }

        /* renamed from: o */
        public String m32218o() {
            if (m32211h()) {
                return null;
            }
            int i11 = this.f26419b;
            int iCharAt = this.f26418a.charAt(i11);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = m32204a();
            }
            int i12 = this.f26419b;
            while (m32214k(iCharAt)) {
                iCharAt = m32204a();
            }
            if (iCharAt == 40) {
                this.f26419b++;
                return this.f26418a.substring(i11, i12);
            }
            this.f26419b = i11;
            return null;
        }

        /* renamed from: p */
        public SVG.C8503o m32219p() {
            float fM32217n = m32217n();
            if (Float.isNaN(fM32217n)) {
                return null;
            }
            SVG.Unit unitM32225v = m32225v();
            return unitM32225v == null ? new SVG.C8503o(fM32217n, SVG.Unit.px) : new SVG.C8503o(fM32217n, unitM32225v);
        }

        /* renamed from: q */
        public String m32220q() {
            if (m32211h()) {
                return null;
            }
            int i11 = this.f26419b;
            char cCharAt = this.f26418a.charAt(i11);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iM32204a = m32204a();
            while (iM32204a != -1 && iM32204a != cCharAt) {
                iM32204a = m32204a();
            }
            if (iM32204a == -1) {
                this.f26419b = i11;
                return null;
            }
            int i12 = this.f26419b;
            this.f26419b = i12 + 1;
            return this.f26418a.substring(i11 + 1, i12);
        }

        /* renamed from: r */
        public String m32221r() {
            return m32223t(' ', false);
        }

        /* renamed from: s */
        public String m32222s(char c11) {
            return m32223t(c11, false);
        }

        /* renamed from: t */
        public String m32223t(char c11, boolean z11) {
            if (m32211h()) {
                return null;
            }
            char cCharAt = this.f26418a.charAt(this.f26419b);
            if ((!z11 && m32214k(cCharAt)) || cCharAt == c11) {
                return null;
            }
            int i11 = this.f26419b;
            int iM32204a = m32204a();
            while (iM32204a != -1 && iM32204a != c11 && (z11 || !m32214k(iM32204a))) {
                iM32204a = m32204a();
            }
            return this.f26418a.substring(i11, this.f26419b);
        }

        /* renamed from: u */
        public String m32224u(char c11) {
            return m32223t(c11, true);
        }

        /* renamed from: v */
        public SVG.Unit m32225v() {
            if (m32211h()) {
                return null;
            }
            if (this.f26418a.charAt(this.f26419b) == '%') {
                this.f26419b++;
                return SVG.Unit.percent;
            }
            int i11 = this.f26419b;
            if (i11 > this.f26420c - 2) {
                return null;
            }
            try {
                SVG.Unit unitValueOf = SVG.Unit.valueOf(this.f26418a.substring(i11, i11 + 2).toLowerCase(Locale.US));
                this.f26419b += 2;
                return unitValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* renamed from: w */
        public String m32226w() {
            if (m32211h()) {
                return null;
            }
            int i11 = this.f26419b;
            char cCharAt = this.f26418a.charAt(i11);
            if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                this.f26419b = i11;
                return null;
            }
            int iM32204a = m32204a();
            while (true) {
                if ((iM32204a < 65 || iM32204a > 90) && (iM32204a < 97 || iM32204a > 122)) {
                    break;
                }
                iM32204a = m32204a();
            }
            return this.f26418a.substring(i11, this.f26419b);
        }

        /* renamed from: x */
        public float m32227x() {
            m32229z();
            float fM32235b = this.f26421d.m32235b(this.f26418a, this.f26419b, this.f26420c);
            if (!Float.isNaN(fM32235b)) {
                this.f26419b = this.f26421d.m32234a();
            }
            return fM32235b;
        }

        /* renamed from: y */
        public String m32228y() {
            if (m32211h()) {
                return null;
            }
            int i11 = this.f26419b;
            this.f26419b = this.f26420c;
            return this.f26418a.substring(i11);
        }

        /* renamed from: z */
        public boolean m32229z() {
            m32203A();
            int i11 = this.f26419b;
            if (i11 == this.f26420c || this.f26418a.charAt(i11) != ',') {
                return false;
            }
            this.f26419b++;
            m32203A();
            return true;
        }
    }

    /* renamed from: com.caverock.androidsvg.SVGParser$h */
    public class C8537h implements Attributes {

        /* renamed from: a */
        public XmlPullParser f26422a;

        public C8537h(XmlPullParser xmlPullParser) {
            this.f26422a = xmlPullParser;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getLength() {
            return this.f26422a.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i11) {
            return this.f26422a.getAttributeName(i11);
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i11) {
            String attributeName = this.f26422a.getAttributeName(i11);
            if (this.f26422a.getAttributePrefix(i11) == null) {
                return attributeName;
            }
            return this.f26422a.getAttributePrefix(i11) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public String getType(int i11) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i11) {
            return this.f26422a.getAttributeNamespace(i11);
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(int i11) {
            return this.f26422a.getAttributeValue(i11);
        }
    }

    /* renamed from: A0 */
    public static Set m32084A0(String str) {
        C8536g c8536g = new C8536g(str);
        HashSet hashSet = new HashSet();
        while (!c8536g.m32211h()) {
            hashSet.add(c8536g.m32221r());
            c8536g.m32203A();
        }
        return hashSet;
    }

    /* renamed from: B0 */
    public static SVG.C8503o[] m32085B0(String str) {
        SVG.C8503o c8503oM32219p;
        C8536g c8536g = new C8536g(str);
        c8536g.m32203A();
        if (c8536g.m32211h() || (c8503oM32219p = c8536g.m32219p()) == null || c8503oM32219p.m32059j()) {
            return null;
        }
        float fM32053a = c8503oM32219p.m32053a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(c8503oM32219p);
        while (!c8536g.m32211h()) {
            c8536g.m32229z();
            SVG.C8503o c8503oM32219p2 = c8536g.m32219p();
            if (c8503oM32219p2 == null || c8503oM32219p2.m32059j()) {
                return null;
            }
            arrayList.add(c8503oM32219p2);
            fM32053a += c8503oM32219p2.m32053a();
        }
        if (fM32053a == 0.0f) {
            return null;
        }
        return (SVG.C8503o[]) arrayList.toArray(new SVG.C8503o[arrayList.size()]);
    }

    /* renamed from: C0 */
    public static SVG.Style.LineCap m32086C0(String str) {
        if ("butt".equals(str)) {
            return SVG.Style.LineCap.Butt;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineCap.Round;
        }
        if ("square".equals(str)) {
            return SVG.Style.LineCap.Square;
        }
        return null;
    }

    /* renamed from: D0 */
    public static SVG.Style.LineJoin m32087D0(String str) {
        if ("miter".equals(str)) {
            return SVG.Style.LineJoin.Miter;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineJoin.Round;
        }
        if ("bevel".equals(str)) {
            return SVG.Style.LineJoin.Bevel;
        }
        return null;
    }

    /* renamed from: E0 */
    public static void m32088E0(SVG.AbstractC8494j0 abstractC8494j0, String str) {
        C8536g c8536g = new C8536g(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String strM32222s = c8536g.m32222s(':');
            c8536g.m32203A();
            if (!c8536g.m32209f(':')) {
                return;
            }
            c8536g.m32203A();
            String strM32224u = c8536g.m32224u(';');
            if (strM32224u == null) {
                return;
            }
            c8536g.m32203A();
            if (c8536g.m32211h() || c8536g.m32209f(';')) {
                if (abstractC8494j0.f26308f == null) {
                    abstractC8494j0.f26308f = new SVG.Style();
                }
                m32095S0(abstractC8494j0.f26308f, strM32222s, strM32224u);
                c8536g.m32203A();
            }
        }
    }

    /* renamed from: F0 */
    public static Set m32089F0(String str) {
        C8536g c8536g = new C8536g(str);
        HashSet hashSet = new HashSet();
        while (!c8536g.m32211h()) {
            String strM32221r = c8536g.m32221r();
            int iIndexOf = strM32221r.indexOf(45);
            if (iIndexOf != -1) {
                strM32221r = strM32221r.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strM32221r, "", "").getLanguage());
            c8536g.m32203A();
        }
        return hashSet;
    }

    /* renamed from: G0 */
    public static SVG.Style.TextAnchor m32090G0(String str) {
        str.getClass();
        switch (str) {
            case "middle":
                return SVG.Style.TextAnchor.Middle;
            case "end":
                return SVG.Style.TextAnchor.End;
            case "start":
                return SVG.Style.TextAnchor.Start;
            default:
                return null;
        }
    }

    /* renamed from: H0 */
    public static SVG.Style.TextDecoration m32091H0(String str) {
        str.getClass();
        switch (str) {
            case "line-through":
                return SVG.Style.TextDecoration.LineThrough;
            case "underline":
                return SVG.Style.TextDecoration.Underline;
            case "none":
                return SVG.Style.TextDecoration.None;
            case "blink":
                return SVG.Style.TextDecoration.Blink;
            case "overline":
                return SVG.Style.TextDecoration.Overline;
            default:
                return null;
        }
    }

    /* renamed from: I0 */
    public static SVG.Style.TextDirection m32092I0(String str) {
        str.getClass();
        if (str.equals("ltr")) {
            return SVG.Style.TextDirection.LTR;
        }
        if (str.equals("rtl")) {
            return SVG.Style.TextDirection.RTL;
        }
        return null;
    }

    /* renamed from: M0 */
    public static SVG.Style.VectorEffect m32093M0(String str) {
        str.getClass();
        if (str.equals("none")) {
            return SVG.Style.VectorEffect.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return SVG.Style.VectorEffect.NonScalingStroke;
        }
        return null;
    }

    /* renamed from: N0 */
    public static SVG.C8475b m32094N0(String str) throws SVGParseException {
        C8536g c8536g = new C8536g(str);
        c8536g.m32203A();
        float fM32217n = c8536g.m32217n();
        c8536g.m32229z();
        float fM32217n2 = c8536g.m32217n();
        c8536g.m32229z();
        float fM32217n3 = c8536g.m32217n();
        c8536g.m32229z();
        float fM32217n4 = c8536g.m32217n();
        if (Float.isNaN(fM32217n) || Float.isNaN(fM32217n2) || Float.isNaN(fM32217n3) || Float.isNaN(fM32217n4)) {
            throw new SVGParseException("Invalid viewBox definition - should have four numbers");
        }
        if (fM32217n3 < 0.0f) {
            throw new SVGParseException("Invalid viewBox. width cannot be negative");
        }
        if (fM32217n4 >= 0.0f) {
            return new SVG.C8475b(fM32217n, fM32217n2, fM32217n3, fM32217n4);
        }
        throw new SVGParseException("Invalid viewBox. height cannot be negative");
    }

    /* renamed from: S0 */
    public static void m32095S0(SVG.Style style, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (C8530a.f26412b[SVGAttr.fromString(str).ordinal()]) {
                case 47:
                    SVG.AbstractC8500m0 abstractC8500m0M32124t0 = m32124t0(str2);
                    style.f26215b = abstractC8500m0M32124t0;
                    if (abstractC8500m0M32124t0 != null) {
                        style.f26214a |= 1;
                        break;
                    }
                    break;
                case 48:
                    SVG.Style.FillRule fillRuleM32105e0 = m32105e0(str2);
                    style.f26216c = fillRuleM32105e0;
                    if (fillRuleM32105e0 != null) {
                        style.f26214a |= 2;
                        break;
                    }
                    break;
                case 49:
                    Float fM32120r0 = m32120r0(str2);
                    style.f26217d = fM32120r0;
                    if (fM32120r0 != null) {
                        style.f26214a |= 4;
                        break;
                    }
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    SVG.AbstractC8500m0 abstractC8500m0M32124t02 = m32124t0(str2);
                    style.f26218e = abstractC8500m0M32124t02;
                    if (abstractC8500m0M32124t02 != null) {
                        style.f26214a |= 8;
                        break;
                    }
                    break;
                case 51:
                    Float fM32120r02 = m32120r0(str2);
                    style.f26219f = fM32120r02;
                    if (fM32120r02 != null) {
                        style.f26214a |= 16;
                        break;
                    }
                    break;
                case 52:
                    style.f26220g = m32117o0(str2);
                    style.f26214a |= 32;
                    break;
                case 53:
                    SVG.Style.LineCap lineCapM32086C0 = m32086C0(str2);
                    style.f26221h = lineCapM32086C0;
                    if (lineCapM32086C0 != null) {
                        style.f26214a |= 64;
                        break;
                    }
                    break;
                case 54:
                    SVG.Style.LineJoin lineJoinM32087D0 = m32087D0(str2);
                    style.f26222i = lineJoinM32087D0;
                    if (lineJoinM32087D0 != null) {
                        style.f26214a |= 128;
                        break;
                    }
                    break;
                case 55:
                    style.f26223j = Float.valueOf(m32107f0(str2));
                    style.f26214a |= 256;
                    break;
                case 56:
                    if (!"none".equals(str2)) {
                        SVG.C8503o[] c8503oArrM32085B0 = m32085B0(str2);
                        style.f26224k = c8503oArrM32085B0;
                        if (c8503oArrM32085B0 != null) {
                            style.f26214a |= 512;
                            break;
                        }
                    } else {
                        style.f26224k = null;
                        style.f26214a |= 512;
                        break;
                    }
                    break;
                case 57:
                    style.f26225l = m32117o0(str2);
                    style.f26214a |= 1024;
                    break;
                case 58:
                    style.f26226m = m32120r0(str2);
                    style.f26214a |= 2048;
                    break;
                case 59:
                    style.f26227n = m32099b0(str2);
                    style.f26214a |= 4096;
                    break;
                case 60:
                    m32110h0(style, str2);
                    break;
                case 61:
                    List listM32111i0 = m32111i0(str2);
                    style.f26228o = listM32111i0;
                    if (listM32111i0 != null) {
                        style.f26214a |= 8192;
                        break;
                    }
                    break;
                case 62:
                    SVG.C8503o c8503oM32113j0 = m32113j0(str2);
                    style.f26229p = c8503oM32113j0;
                    if (c8503oM32113j0 != null) {
                        style.f26214a |= 16384;
                        break;
                    }
                    break;
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    Integer numM32115l0 = m32115l0(str2);
                    style.f26230q = numM32115l0;
                    if (numM32115l0 != null) {
                        style.f26214a |= 32768;
                        break;
                    }
                    break;
                case 64:
                    SVG.Style.FontStyle fontStyleM32114k0 = m32114k0(str2);
                    style.f26231r = fontStyleM32114k0;
                    if (fontStyleM32114k0 != null) {
                        style.f26214a |= 65536;
                        break;
                    }
                    break;
                case 65:
                    SVG.Style.TextDecoration textDecorationM32091H0 = m32091H0(str2);
                    style.f26232s = textDecorationM32091H0;
                    if (textDecorationM32091H0 != null) {
                        style.f26214a |= 131072;
                        break;
                    }
                    break;
                case 66:
                    SVG.Style.TextDirection textDirectionM32092I0 = m32092I0(str2);
                    style.f26233t = textDirectionM32092I0;
                    if (textDirectionM32092I0 != null) {
                        style.f26214a |= 68719476736L;
                        break;
                    }
                    break;
                case 67:
                    SVG.Style.TextAnchor textAnchorM32090G0 = m32090G0(str2);
                    style.f26234u = textAnchorM32090G0;
                    if (textAnchorM32090G0 != null) {
                        style.f26214a |= 262144;
                        break;
                    }
                    break;
                case 68:
                    Boolean boolM32122s0 = m32122s0(str2);
                    style.f26235v = boolM32122s0;
                    if (boolM32122s0 != null) {
                        style.f26214a |= 524288;
                        break;
                    }
                    break;
                case 69:
                    String strM32116m0 = m32116m0(str2, str);
                    style.f26237x = strM32116m0;
                    style.f26238y = strM32116m0;
                    style.f26239z = strM32116m0;
                    style.f26214a |= 14680064;
                    break;
                case InterfaceC20330q.FROM_UC_WEBVIEW /* 70 */:
                    style.f26237x = m32116m0(str2, str);
                    style.f26214a |= 2097152;
                    break;
                case InterfaceC20330q.FROM_UC_WEBVIEW_E /* 71 */:
                    style.f26238y = m32116m0(str2, str);
                    style.f26214a |= 4194304;
                    break;
                case InterfaceC20330q.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                    style.f26239z = m32116m0(str2, str);
                    style.f26214a |= 8388608;
                    break;
                case 73:
                    if (str2.indexOf(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                            style.f26201A = Boolean.valueOf(!str2.equals("none"));
                            style.f26214a |= 16777216;
                            break;
                        }
                    }
                    break;
                case 74:
                    if (str2.indexOf(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA) < 0) {
                        if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                            style.f26202B = Boolean.valueOf(str2.equals("visible"));
                            style.f26214a |= 33554432;
                            break;
                        }
                    }
                    break;
                case C23082f.MEDIUM_LIMITED_MAX_APP_NUM /* 75 */:
                    if (str2.equals("currentColor")) {
                        style.f26203C = SVG.C8487g.m32051a();
                    } else {
                        try {
                            style.f26203C = m32099b0(str2);
                        } catch (SVGParseException e11) {
                            e11.getMessage();
                            return;
                        }
                    }
                    style.f26214a |= 67108864;
                    break;
                case Base64.mimeLineLength /* 76 */:
                    style.f26204D = m32120r0(str2);
                    style.f26214a |= 134217728;
                    break;
                case 77:
                    SVG.C8478c c8478cM32097a0 = m32097a0(str2);
                    style.f26236w = c8478cM32097a0;
                    if (c8478cM32097a0 != null) {
                        style.f26214a |= 1048576;
                        break;
                    }
                    break;
                case 78:
                    style.f26205E = m32116m0(str2, str);
                    style.f26214a |= 268435456;
                    break;
                case 79:
                    style.f26206F = m32105e0(str2);
                    style.f26214a |= 536870912;
                    break;
                case 80:
                    style.f26207G = m32116m0(str2, str);
                    style.f26214a |= 1073741824;
                    break;
                case 81:
                    if (str2.equals("currentColor")) {
                        style.f26208H = SVG.C8487g.m32051a();
                    } else {
                        try {
                            style.f26208H = m32099b0(str2);
                        } catch (SVGParseException e12) {
                            e12.getMessage();
                            return;
                        }
                    }
                    style.f26214a |= 2147483648L;
                    break;
                case 82:
                    style.f26209I = m32120r0(str2);
                    style.f26214a |= 4294967296L;
                    break;
                case 83:
                    if (str2.equals("currentColor")) {
                        style.f26210J = SVG.C8487g.m32051a();
                    } else {
                        try {
                            style.f26210J = m32099b0(str2);
                        } catch (SVGParseException e13) {
                            e13.getMessage();
                            return;
                        }
                    }
                    style.f26214a |= 8589934592L;
                    break;
                case 84:
                    style.f26211K = m32120r0(str2);
                    style.f26214a |= 17179869184L;
                    break;
                case 85:
                    SVG.Style.VectorEffect vectorEffectM32093M0 = m32093M0(str2);
                    style.f26212L = vectorEffectM32093M0;
                    if (vectorEffectM32093M0 != null) {
                        style.f26214a |= 34359738368L;
                        break;
                    }
                    break;
                case 86:
                    SVG.Style.RenderQuality renderQualityM32128y0 = m32128y0(str2);
                    style.f26213M = renderQualityM32128y0;
                    if (renderQualityM32128y0 != null) {
                        style.f26214a |= 137438953472L;
                        break;
                    }
                    break;
            }
        } catch (SVGParseException unused) {
        }
    }

    /* renamed from: a0 */
    public static SVG.C8478c m32097a0(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        C8536g c8536g = new C8536g(str.substring(5));
        c8536g.m32203A();
        SVG.C8503o c8503oM32119q0 = m32119q0(c8536g);
        c8536g.m32229z();
        SVG.C8503o c8503oM32119q02 = m32119q0(c8536g);
        c8536g.m32229z();
        SVG.C8503o c8503oM32119q03 = m32119q0(c8536g);
        c8536g.m32229z();
        SVG.C8503o c8503oM32119q04 = m32119q0(c8536g);
        c8536g.m32203A();
        if (c8536g.m32209f(')') || c8536g.m32211h()) {
            return new SVG.C8478c(c8503oM32119q0, c8503oM32119q02, c8503oM32119q03, c8503oM32119q04);
        }
        return null;
    }

    /* renamed from: b0 */
    public static SVG.C8485f m32099b0(String str) throws SVGParseException {
        if (str.charAt(0) == '#') {
            C8538a c8538aM32230b = C8538a.m32230b(str, 1, str.length());
            if (c8538aM32230b == null) {
                throw new SVGParseException("Bad hex colour value: " + str);
            }
            int iM32232a = c8538aM32230b.m32232a();
            if (iM32232a == 4) {
                int iM32233d = c8538aM32230b.m32233d();
                int i11 = iM32233d & 3840;
                int i12 = iM32233d & 240;
                int i13 = iM32233d & 15;
                return new SVG.C8485f(i13 | (i11 << 8) | (-16777216) | (i11 << 12) | (i12 << 8) | (i12 << 4) | (i13 << 4));
            }
            if (iM32232a == 5) {
                int iM32233d2 = c8538aM32230b.m32233d();
                int i14 = 61440 & iM32233d2;
                int i15 = iM32233d2 & 3840;
                int i16 = iM32233d2 & 240;
                int i17 = iM32233d2 & 15;
                return new SVG.C8485f((i17 << 24) | (i17 << 28) | (i14 << 8) | (i14 << 4) | (i15 << 4) | i15 | i16 | (i16 >> 4));
            }
            if (iM32232a == 7) {
                return new SVG.C8485f(c8538aM32230b.m32233d() | UCExtension.EXTEND_INPUT_TYPE_MASK);
            }
            if (iM32232a == 9) {
                return new SVG.C8485f((c8538aM32230b.m32233d() >>> 8) | (c8538aM32230b.m32233d() << 24));
            }
            throw new SVGParseException("Bad hex colour value: " + str);
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (!zStartsWith && !lowerCase.startsWith("rgb(")) {
            boolean zStartsWith2 = lowerCase.startsWith("hsla(");
            if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
                return m32101c0(lowerCase);
            }
            C8536g c8536g = new C8536g(str.substring(zStartsWith2 ? 5 : 4));
            c8536g.m32203A();
            float fM32217n = c8536g.m32217n();
            float fM32207d = c8536g.m32207d(fM32217n);
            if (!Float.isNaN(fM32207d)) {
                c8536g.m32209f('%');
            }
            float fM32207d2 = c8536g.m32207d(fM32207d);
            if (!Float.isNaN(fM32207d2)) {
                c8536g.m32209f('%');
            }
            if (!zStartsWith2) {
                c8536g.m32203A();
                if (!Float.isNaN(fM32207d2) && c8536g.m32209f(')')) {
                    return new SVG.C8485f(m32121s(fM32217n, fM32207d, fM32207d2) | UCExtension.EXTEND_INPUT_TYPE_MASK);
                }
                throw new SVGParseException("Bad hsl() colour value: " + str);
            }
            float fM32207d3 = c8536g.m32207d(fM32207d2);
            c8536g.m32203A();
            if (!Float.isNaN(fM32207d3) && c8536g.m32209f(')')) {
                return new SVG.C8485f((m32112j(fM32207d3 * 256.0f) << 24) | m32121s(fM32217n, fM32207d, fM32207d2));
            }
            throw new SVGParseException("Bad hsla() colour value: " + str);
        }
        C8536g c8536g2 = new C8536g(str.substring(zStartsWith ? 5 : 4));
        c8536g2.m32203A();
        float fM32217n2 = c8536g2.m32217n();
        if (!Float.isNaN(fM32217n2) && c8536g2.m32209f('%')) {
            fM32217n2 = (fM32217n2 * 256.0f) / 100.0f;
        }
        float fM32207d4 = c8536g2.m32207d(fM32217n2);
        if (!Float.isNaN(fM32207d4) && c8536g2.m32209f('%')) {
            fM32207d4 = (fM32207d4 * 256.0f) / 100.0f;
        }
        float fM32207d5 = c8536g2.m32207d(fM32207d4);
        if (!Float.isNaN(fM32207d5) && c8536g2.m32209f('%')) {
            fM32207d5 = (fM32207d5 * 256.0f) / 100.0f;
        }
        if (!zStartsWith) {
            c8536g2.m32203A();
            if (!Float.isNaN(fM32207d5) && c8536g2.m32209f(')')) {
                return new SVG.C8485f((m32112j(fM32217n2) << 16) | UCExtension.EXTEND_INPUT_TYPE_MASK | (m32112j(fM32207d4) << 8) | m32112j(fM32207d5));
            }
            throw new SVGParseException("Bad rgb() colour value: " + str);
        }
        float fM32207d6 = c8536g2.m32207d(fM32207d5);
        c8536g2.m32203A();
        if (!Float.isNaN(fM32207d6) && c8536g2.m32209f(')')) {
            return new SVG.C8485f((m32112j(fM32207d6 * 256.0f) << 24) | (m32112j(fM32217n2) << 16) | (m32112j(fM32207d4) << 8) | m32112j(fM32207d5));
        }
        throw new SVGParseException("Bad rgba() colour value: " + str);
    }

    /* renamed from: c0 */
    public static SVG.C8485f m32101c0(String str) throws SVGParseException {
        Integer numM32200a = C8532c.m32200a(str);
        if (numM32200a != null) {
            return new SVG.C8485f(numM32200a.intValue());
        }
        throw new SVGParseException("Invalid colour keyword: " + str);
    }

    /* renamed from: d0 */
    public static SVG.AbstractC8500m0 m32103d0(String str) {
        str.getClass();
        if (str.equals("none")) {
            return SVG.C8485f.f26281c;
        }
        if (str.equals("currentColor")) {
            return SVG.C8487g.m32051a();
        }
        try {
            return m32099b0(str);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    /* renamed from: e0 */
    public static SVG.Style.FillRule m32105e0(String str) {
        if ("nonzero".equals(str)) {
            return SVG.Style.FillRule.NonZero;
        }
        if ("evenodd".equals(str)) {
            return SVG.Style.FillRule.EvenOdd;
        }
        return null;
    }

    /* renamed from: f0 */
    public static float m32107f0(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return m32109g0(str, 0, length);
        }
        throw new SVGParseException("Invalid float value (empty string)");
    }

    /* renamed from: g0 */
    public static float m32109g0(String str, int i11, int i12) throws SVGParseException {
        float fM32235b = new C8539b().m32235b(str, i11, i12);
        if (!Float.isNaN(fM32235b)) {
            return fM32235b;
        }
        throw new SVGParseException("Invalid float value: " + str);
    }

    /* renamed from: h0 */
    public static void m32110h0(SVG.Style style, String str) {
        String strM32222s;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains('|' + str + '|')) {
            C8536g c8536g = new C8536g(str);
            Integer numM32202a = null;
            SVG.Style.FontStyle fontStyleM32114k0 = null;
            String str2 = null;
            while (true) {
                strM32222s = c8536g.m32222s('/');
                c8536g.m32203A();
                if (strM32222s != null) {
                    if (numM32202a != null && fontStyleM32114k0 != null) {
                        break;
                    }
                    if (!strM32222s.equals(Constants.NORMAL) && (numM32202a != null || (numM32202a = C8534e.m32202a(strM32222s)) == null)) {
                        if (fontStyleM32114k0 != null || (fontStyleM32114k0 = m32114k0(strM32222s)) == null) {
                            if (str2 != null || !strM32222s.equals("small-caps")) {
                                break;
                            } else {
                                str2 = strM32222s;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            SVG.C8503o c8503oM32113j0 = m32113j0(strM32222s);
            if (c8536g.m32209f('/')) {
                c8536g.m32203A();
                String strM32221r = c8536g.m32221r();
                if (strM32221r != null) {
                    try {
                        m32117o0(strM32221r);
                    } catch (SVGParseException unused) {
                        return;
                    }
                }
                c8536g.m32203A();
            }
            style.f26228o = m32111i0(c8536g.m32228y());
            style.f26229p = c8503oM32113j0;
            style.f26230q = Integer.valueOf(numM32202a == null ? 400 : numM32202a.intValue());
            if (fontStyleM32114k0 == null) {
                fontStyleM32114k0 = SVG.Style.FontStyle.Normal;
            }
            style.f26231r = fontStyleM32114k0;
            style.f26214a |= 122880;
        }
    }

    /* renamed from: i0 */
    public static List m32111i0(String str) {
        C8536g c8536g = new C8536g(str);
        ArrayList arrayList = null;
        do {
            String strM32220q = c8536g.m32220q();
            if (strM32220q == null) {
                strM32220q = c8536g.m32224u(',');
            }
            if (strM32220q == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strM32220q);
            c8536g.m32229z();
        } while (!c8536g.m32211h());
        return arrayList;
    }

    /* renamed from: j */
    public static int m32112j(float f11) {
        if (f11 < 0.0f) {
            return 0;
        }
        return f11 > 255.0f ? KotlinVersion.MAX_COMPONENT_VALUE : Math.round(f11);
    }

    /* renamed from: j0 */
    public static SVG.C8503o m32113j0(String str) {
        try {
            SVG.C8503o c8503oM32201a = C8533d.m32201a(str);
            return c8503oM32201a == null ? m32117o0(str) : c8503oM32201a;
        } catch (SVGParseException unused) {
            return null;
        }
    }

    /* renamed from: k0 */
    public static SVG.Style.FontStyle m32114k0(String str) {
        str.getClass();
        switch (str) {
            case "oblique":
                return SVG.Style.FontStyle.Oblique;
            case "italic":
                return SVG.Style.FontStyle.Italic;
            case "normal":
                return SVG.Style.FontStyle.Normal;
            default:
                return null;
        }
    }

    /* renamed from: l0 */
    public static Integer m32115l0(String str) {
        return C8534e.m32202a(str);
    }

    /* renamed from: m0 */
    public static String m32116m0(String str, String str2) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    /* renamed from: o0 */
    public static SVG.C8503o m32117o0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length value (empty string)");
        }
        int length = str.length();
        SVG.Unit unitValueOf = SVG.Unit.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            unitValueOf = SVG.Unit.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                unitValueOf = SVG.Unit.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SVGParseException("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new SVG.C8503o(m32109g0(str, 0, length), unitValueOf);
        } catch (NumberFormatException e11) {
            throw new SVGParseException("Invalid length value: " + str, e11);
        }
    }

    /* renamed from: p0 */
    public static List m32118p0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        C8536g c8536g = new C8536g(str);
        c8536g.m32203A();
        while (!c8536g.m32211h()) {
            float fM32217n = c8536g.m32217n();
            if (Float.isNaN(fM32217n)) {
                throw new SVGParseException("Invalid length list value: " + c8536g.m32205b());
            }
            SVG.Unit unitM32225v = c8536g.m32225v();
            if (unitM32225v == null) {
                unitM32225v = SVG.Unit.px;
            }
            arrayList.add(new SVG.C8503o(fM32217n, unitM32225v));
            c8536g.m32229z();
        }
        return arrayList;
    }

    /* renamed from: q0 */
    public static SVG.C8503o m32119q0(C8536g c8536g) {
        return c8536g.m32210g("auto") ? new SVG.C8503o(0.0f) : c8536g.m32219p();
    }

    /* renamed from: r0 */
    public static Float m32120r0(String str) {
        try {
            float fM32107f0 = m32107f0(str);
            if (fM32107f0 < 0.0f) {
                fM32107f0 = 0.0f;
            } else if (fM32107f0 > 1.0f) {
                fM32107f0 = 1.0f;
            }
            return Float.valueOf(fM32107f0);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    /* renamed from: s */
    public static int m32121s(float f11, float f12, float f13) {
        float f14 = f11 % 360.0f;
        if (f11 < 0.0f) {
            f14 += 360.0f;
        }
        float f15 = f14 / 60.0f;
        float f16 = f12 / 100.0f;
        float f17 = f13 / 100.0f;
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        float f18 = f17 >= 0.0f ? f17 > 1.0f ? 1.0f : f17 : 0.0f;
        float f19 = f18 <= 0.5f ? (f16 + 1.0f) * f18 : (f18 + f16) - (f16 * f18);
        float f21 = (f18 * 2.0f) - f19;
        return m32112j(m32123t(f21, f19, f15 - 2.0f) * 256.0f) | (m32112j(m32123t(f21, f19, f15 + 2.0f) * 256.0f) << 16) | (m32112j(m32123t(f21, f19, f15) * 256.0f) << 8);
    }

    /* renamed from: s0 */
    public static Boolean m32122s0(String str) {
        str.getClass();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    /* renamed from: t */
    public static float m32123t(float f11, float f12, float f13) {
        float f14;
        if (f13 < 0.0f) {
            f13 += 6.0f;
        }
        if (f13 >= 6.0f) {
            f13 -= 6.0f;
        }
        if (f13 < 1.0f) {
            f14 = (f12 - f11) * f13;
        } else {
            if (f13 < 3.0f) {
                return f12;
            }
            if (f13 >= 4.0f) {
                return f11;
            }
            f14 = (f12 - f11) * (4.0f - f13);
        }
        return f14 + f11;
    }

    /* renamed from: t0 */
    public static SVG.AbstractC8500m0 m32124t0(String str) {
        if (!str.startsWith("url(")) {
            return m32103d0(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new SVG.C8513t(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new SVG.C8513t(strTrim, strTrim2.length() > 0 ? m32103d0(strTrim2) : null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0295, code lost:
    
        android.util.Log.e("SVGParser", "Bad path coords for " + ((char) r11) + " path segment");
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0282 A[SYNTHETIC] */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.caverock.androidsvg.SVG.C8517v m32125u0(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGParser.m32125u0(java.lang.String):com.caverock.androidsvg.SVG$v");
    }

    /* renamed from: v0 */
    public static PreserveAspectRatio m32126v0(String str) throws SVGParseException {
        PreserveAspectRatio.Scale scale;
        C8536g c8536g = new C8536g(str);
        c8536g.m32203A();
        String strM32221r = c8536g.m32221r();
        if ("defer".equals(strM32221r)) {
            c8536g.m32203A();
            strM32221r = c8536g.m32221r();
        }
        PreserveAspectRatio.Alignment alignmentM32199a = C8531b.m32199a(strM32221r);
        c8536g.m32203A();
        if (c8536g.m32211h()) {
            scale = null;
        } else {
            String strM32221r2 = c8536g.m32221r();
            strM32221r2.getClass();
            if (strM32221r2.equals("meet")) {
                scale = PreserveAspectRatio.Scale.meet;
            } else {
                if (!strM32221r2.equals("slice")) {
                    throw new SVGParseException("Invalid preserveAspectRatio definition: " + str);
                }
                scale = PreserveAspectRatio.Scale.slice;
            }
        }
        return new PreserveAspectRatio(alignmentM32199a, scale);
    }

    /* renamed from: w0 */
    public static void m32127w0(SVG.AbstractC8502n0 abstractC8502n0, String str) {
        abstractC8502n0.f26324o = m32126v0(str);
    }

    /* renamed from: y0 */
    public static SVG.Style.RenderQuality m32128y0(String str) {
        str.getClass();
        switch (str) {
            case "optimizeQuality":
                return SVG.Style.RenderQuality.optimizeQuality;
            case "auto":
                return SVG.Style.RenderQuality.auto;
            case "optimizeSpeed":
                return SVG.Style.RenderQuality.optimizeSpeed;
            default:
                return null;
        }
    }

    /* renamed from: z0 */
    public static Set m32129z0(String str) {
        C8536g c8536g = new C8536g(str);
        HashSet hashSet = new HashSet();
        while (!c8536g.m32211h()) {
            String strM32221r = c8536g.m32221r();
            if (strM32221r.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                hashSet.add(strM32221r.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            c8536g.m32203A();
        }
        return hashSet;
    }

    /* renamed from: A */
    public final void m32130A(SVG.C8481d c8481d, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 12:
                    c8481d.f26271o = m32117o0(strTrim);
                    break;
                case 13:
                    c8481d.f26272p = m32117o0(strTrim);
                    break;
                case 14:
                    SVG.C8503o c8503oM32117o0 = m32117o0(strTrim);
                    c8481d.f26273q = c8503oM32117o0;
                    if (c8503oM32117o0.m32059j()) {
                        throw new SVGParseException("Invalid <circle> element. r cannot be negative");
                    }
                    break;
            }
        }
    }

    /* renamed from: B */
    public final void m32131B(SVG.C8483e c8483e, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    c8483e.f26279p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SVGParseException("Invalid value for attribute clipPathUnits");
                    }
                    c8483e.f26279p = Boolean.TRUE;
                }
            }
        }
    }

    /* renamed from: C */
    public final void m32132C(SVG.InterfaceC8484e0 interfaceC8484e0, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 21:
                    interfaceC8484e0.mo32044f(m32129z0(strTrim));
                    break;
                case 22:
                    interfaceC8484e0.mo32048k(strTrim);
                    break;
                case 23:
                    interfaceC8484e0.mo32046h(m32089F0(strTrim));
                    break;
                case 24:
                    interfaceC8484e0.mo32047j(m32084A0(strTrim));
                    break;
                case 25:
                    List listM32111i0 = m32111i0(strTrim);
                    interfaceC8484e0.mo32043d(listM32111i0 != null ? new HashSet(listM32111i0) : new HashSet(0));
                    break;
            }
        }
    }

    /* renamed from: D */
    public final void m32133D(SVG.AbstractC8494j0 abstractC8494j0, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String qName = attributes.getQName(i11);
            if (qName.equals("id") || qName.equals("xml:id")) {
                abstractC8494j0.f26305c = attributes.getValue(i11).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i11).trim();
                if (AccsClientConfig.DEFAULT_CONFIGTAG.equals(strTrim)) {
                    abstractC8494j0.f26306d = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(strTrim)) {
                        abstractC8494j0.f26306d = Boolean.TRUE;
                        return;
                    }
                    throw new SVGParseException("Invalid value for \"xml:space\" attribute: " + strTrim);
                }
            }
        }
    }

    /* renamed from: E */
    public final void m32134E(SVG.C8491i c8491i, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 10:
                    SVG.C8503o c8503oM32117o0 = m32117o0(strTrim);
                    c8491i.f26297q = c8503oM32117o0;
                    if (c8503oM32117o0.m32059j()) {
                        throw new SVGParseException("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                case 11:
                    SVG.C8503o c8503oM32117o02 = m32117o0(strTrim);
                    c8491i.f26298r = c8503oM32117o02;
                    if (c8503oM32117o02.m32059j()) {
                        throw new SVGParseException("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                case 12:
                    c8491i.f26295o = m32117o0(strTrim);
                    break;
                case 13:
                    c8491i.f26296p = m32117o0(strTrim);
                    break;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008c, code lost:
    
        continue;
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m32135F(com.caverock.androidsvg.SVG.AbstractC8493j r5, org.xml.sax.Attributes r6) throws com.caverock.androidsvg.SVGParseException {
        /*
            r4 = this;
            r0 = 0
        L1:
            int r1 = r6.getLength()
            if (r0 >= r1) goto L90
            java.lang.String r1 = r6.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = com.caverock.androidsvg.SVGParser.C8530a.f26412b
            java.lang.String r3 = r6.getLocalName(r0)
            com.caverock.androidsvg.SVGParser$SVGAttr r3 = com.caverock.androidsvg.SVGParser.SVGAttr.fromString(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 6
            if (r2 == r3) goto L72
            switch(r2) {
                case 32: goto L50;
                case 33: goto L49;
                case 34: goto L26;
                default: goto L25;
            }
        L25:
            goto L8c
        L26:
            com.caverock.androidsvg.SVG$GradientSpread r2 = com.caverock.androidsvg.SVG.GradientSpread.valueOf(r1)     // Catch: java.lang.IllegalArgumentException -> L2d
            r5.f26303k = r2     // Catch: java.lang.IllegalArgumentException -> L2d
            goto L8c
        L2d:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "Invalid spreadMethod attribute. \""
            r6.append(r0)
            r6.append(r1)
            java.lang.String r0 = "\" is not a valid value."
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L49:
            android.graphics.Matrix r1 = r4.m32140J0(r1)
            r5.f26302j = r1
            goto L8c
        L50:
            java.lang.String r2 = "objectBoundingBox"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L5d
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.f26301i = r1
            goto L8c
        L5d:
            java.lang.String r2 = "userSpaceOnUse"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L6a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r5.f26301i = r1
            goto L8c
        L6a:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r6 = "Invalid value for attribute gradientUnits"
            r5.<init>(r6)
            throw r5
        L72:
            java.lang.String r2 = ""
            java.lang.String r3 = r6.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L8a
            java.lang.String r2 = "http://www.w3.org/1999/xlink"
            java.lang.String r3 = r6.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L8c
        L8a:
            r5.f26304l = r1
        L8c:
            int r0 = r0 + 1
            goto L1
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGParser.m32135F(com.caverock.androidsvg.SVG$j, org.xml.sax.Attributes):void");
    }

    /* renamed from: G */
    public final void m32136G(SVG.C8501n c8501n, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                c8501n.f26319q = m32117o0(strTrim);
            } else if (i12 == 2) {
                c8501n.f26320r = m32117o0(strTrim);
            } else if (i12 == 3) {
                SVG.C8503o c8503oM32117o0 = m32117o0(strTrim);
                c8501n.f26321s = c8503oM32117o0;
                if (c8503oM32117o0.m32059j()) {
                    throw new SVGParseException("Invalid <use> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.C8503o c8503oM32117o02 = m32117o0(strTrim);
                c8501n.f26322t = c8503oM32117o02;
                if (c8503oM32117o02.m32059j()) {
                    throw new SVGParseException("Invalid <use> element. height cannot be negative");
                }
            } else if (i12 != 6) {
                if (i12 == 7) {
                    m32127w0(c8501n, strTrim);
                }
            } else if ("".equals(attributes.getURI(i11)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11))) {
                c8501n.f26318p = strTrim;
            }
        }
    }

    /* renamed from: H */
    public final void m32137H(SVG.C8505p c8505p, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 15:
                    c8505p.f26332o = m32117o0(strTrim);
                    break;
                case 16:
                    c8505p.f26333p = m32117o0(strTrim);
                    break;
                case 17:
                    c8505p.f26334q = m32117o0(strTrim);
                    break;
                case 18:
                    c8505p.f26335r = m32117o0(strTrim);
                    break;
            }
        }
    }

    /* renamed from: I */
    public final void m32138I(SVG.C8496k0 c8496k0, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 15:
                    c8496k0.f26311m = m32117o0(strTrim);
                    break;
                case 16:
                    c8496k0.f26312n = m32117o0(strTrim);
                    break;
                case 17:
                    c8496k0.f26313o = m32117o0(strTrim);
                    break;
                case 18:
                    c8496k0.f26314p = m32117o0(strTrim);
                    break;
            }
        }
    }

    /* renamed from: J */
    public final void m32139J(SVG.C8507q c8507q, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 26:
                    c8507q.f26338r = m32117o0(strTrim);
                    break;
                case C16177c9.f47433J /* 27 */:
                    c8507q.f26339s = m32117o0(strTrim);
                    break;
                case 28:
                    SVG.C8503o c8503oM32117o0 = m32117o0(strTrim);
                    c8507q.f26340t = c8503oM32117o0;
                    if (c8503oM32117o0.m32059j()) {
                        throw new SVGParseException("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                case C16177c9.f47434K /* 29 */:
                    SVG.C8503o c8503oM32117o02 = m32117o0(strTrim);
                    c8507q.f26341u = c8503oM32117o02;
                    if (c8503oM32117o02.m32059j()) {
                        throw new SVGParseException("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new SVGParseException("Invalid value for attribute markerUnits");
                        }
                        c8507q.f26337q = true;
                        break;
                    } else {
                        c8507q.f26337q = false;
                        break;
                    }
                case 31:
                    if ("auto".equals(strTrim)) {
                        c8507q.f26342v = Float.valueOf(Float.NaN);
                        break;
                    } else {
                        c8507q.f26342v = Float.valueOf(m32107f0(strTrim));
                        break;
                    }
            }
        }
    }

    /* renamed from: J0 */
    public final Matrix m32140J0(String str) throws SVGParseException {
        Matrix matrix = new Matrix();
        C8536g c8536g = new C8536g(str);
        c8536g.m32203A();
        while (!c8536g.m32211h()) {
            String strM32218o = c8536g.m32218o();
            if (strM32218o == null) {
                throw new SVGParseException("Bad transform function encountered in transform list: " + str);
            }
            switch (strM32218o) {
                case "matrix":
                    c8536g.m32203A();
                    float fM32217n = c8536g.m32217n();
                    c8536g.m32229z();
                    float fM32217n2 = c8536g.m32217n();
                    c8536g.m32229z();
                    float fM32217n3 = c8536g.m32217n();
                    c8536g.m32229z();
                    float fM32217n4 = c8536g.m32217n();
                    c8536g.m32229z();
                    float fM32217n5 = c8536g.m32217n();
                    c8536g.m32229z();
                    float fM32217n6 = c8536g.m32217n();
                    c8536g.m32203A();
                    if (!Float.isNaN(fM32217n6) && c8536g.m32209f(')')) {
                        Matrix matrix2 = new Matrix();
                        matrix2.setValues(new float[]{fM32217n, fM32217n3, fM32217n5, fM32217n2, fM32217n4, fM32217n6, 0.0f, 0.0f, 1.0f});
                        matrix.preConcat(matrix2);
                        break;
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                case "rotate":
                    c8536g.m32203A();
                    float fM32217n7 = c8536g.m32217n();
                    float fM32227x = c8536g.m32227x();
                    float fM32227x2 = c8536g.m32227x();
                    c8536g.m32203A();
                    if (Float.isNaN(fM32217n7) || !c8536g.m32209f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(fM32227x)) {
                        matrix.preRotate(fM32217n7);
                        break;
                    } else if (!Float.isNaN(fM32227x2)) {
                        matrix.preRotate(fM32217n7, fM32227x, fM32227x2);
                        break;
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                case "scale":
                    c8536g.m32203A();
                    float fM32217n8 = c8536g.m32217n();
                    float fM32227x3 = c8536g.m32227x();
                    c8536g.m32203A();
                    if (!Float.isNaN(fM32217n8) && c8536g.m32209f(')')) {
                        if (!Float.isNaN(fM32227x3)) {
                            matrix.preScale(fM32217n8, fM32227x3);
                            break;
                        } else {
                            matrix.preScale(fM32217n8, fM32217n8);
                            break;
                        }
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                case "skewX":
                    c8536g.m32203A();
                    float fM32217n9 = c8536g.m32217n();
                    c8536g.m32203A();
                    if (!Float.isNaN(fM32217n9) && c8536g.m32209f(')')) {
                        matrix.preSkew((float) Math.tan(Math.toRadians(fM32217n9)), 0.0f);
                        break;
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                case "skewY":
                    c8536g.m32203A();
                    float fM32217n10 = c8536g.m32217n();
                    c8536g.m32203A();
                    if (!Float.isNaN(fM32217n10) && c8536g.m32209f(')')) {
                        matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fM32217n10)));
                        break;
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                case "translate":
                    c8536g.m32203A();
                    float fM32217n11 = c8536g.m32217n();
                    float fM32227x4 = c8536g.m32227x();
                    c8536g.m32203A();
                    if (!Float.isNaN(fM32217n11) && c8536g.m32209f(')')) {
                        if (!Float.isNaN(fM32227x4)) {
                            matrix.preTranslate(fM32217n11, fM32227x4);
                            break;
                        } else {
                            matrix.preTranslate(fM32217n11, 0.0f);
                            break;
                        }
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                default:
                    throw new SVGParseException("Invalid transform list fn: " + strM32218o + ")");
            }
            if (c8536g.m32211h()) {
                return matrix;
            }
            c8536g.m32229z();
        }
        return matrix;
    }

    /* renamed from: K */
    public final void m32141K(SVG.C8509r c8509r, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                c8509r.f26345q = m32117o0(strTrim);
            } else if (i12 == 2) {
                c8509r.f26346r = m32117o0(strTrim);
            } else if (i12 == 3) {
                SVG.C8503o c8503oM32117o0 = m32117o0(strTrim);
                c8509r.f26347s = c8503oM32117o0;
                if (c8503oM32117o0.m32059j()) {
                    throw new SVGParseException("Invalid <mask> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.C8503o c8503oM32117o02 = m32117o0(strTrim);
                c8509r.f26348t = c8503oM32117o02;
                if (c8503oM32117o02.m32059j()) {
                    throw new SVGParseException("Invalid <mask> element. height cannot be negative");
                }
            } else if (i12 != 43) {
                if (i12 != 44) {
                    continue;
                } else if ("objectBoundingBox".equals(strTrim)) {
                    c8509r.f26344p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SVGParseException("Invalid value for attribute maskContentUnits");
                    }
                    c8509r.f26344p = Boolean.TRUE;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                c8509r.f26343o = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new SVGParseException("Invalid value for attribute maskUnits");
                }
                c8509r.f26343o = Boolean.TRUE;
            }
        }
    }

    /* renamed from: K0 */
    public final void m32142K0(InputStream inputStream) throws ParserConfigurationException, SAXException, IOException {
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            C8535f c8535f = new C8535f(this, null);
            xMLReader.setContentHandler(c8535f);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", c8535f);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e11) {
            throw new SVGParseException("Stream error", e11);
        } catch (ParserConfigurationException e12) {
            throw new SVGParseException("XML parser problem", e12);
        } catch (SAXException e13) {
            throw new SVGParseException("SVG parse error", e13);
        }
    }

    /* renamed from: L */
    public final void m32143L(SVG.C8515u c8515u, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 8) {
                c8515u.f26354o = m32125u0(strTrim);
            } else if (i12 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(m32107f0(strTrim));
                c8515u.f26355p = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new SVGParseException("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    /* renamed from: L0 */
    public final void m32144L0(InputStream inputStream, boolean z11) throws XmlPullParserException, ParserConfigurationException, SAXException, IOException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                C8537h c8537h = new C8537h(xmlPullParserNewPullParser);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        m32163W0();
                    } else if (eventType == 8) {
                        xmlPullParserNewPullParser.getText();
                        C8536g c8536g = new C8536g(xmlPullParserNewPullParser.getText());
                        m32191r(c8536g.m32221r(), m32196x0(c8536g));
                    } else if (eventType == 10) {
                        if (z11 && this.f26384a.m32019p() == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                inputStream.reset();
                                m32142K0(inputStream);
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        m32165X0(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, c8537h);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        m32189p(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        m32174e1(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        m32172c1(xmlPullParserNewPullParser.getText());
                    }
                }
                m32188o();
            } catch (XmlPullParserException e11) {
                throw new SVGParseException("XML parser problem", e11);
            }
        } catch (IOException e12) {
            throw new SVGParseException("Stream error", e12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00cf, code lost:
    
        continue;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m32145M(com.caverock.androidsvg.SVG.C8521x r6, org.xml.sax.Attributes r7) throws com.caverock.androidsvg.SVGParseException {
        /*
            r5 = this;
            r0 = 0
        L1:
            int r1 = r7.getLength()
            if (r0 >= r1) goto Ld3
            java.lang.String r1 = r7.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = com.caverock.androidsvg.SVGParser.C8530a.f26412b
            java.lang.String r3 = r7.getLocalName(r0)
            com.caverock.androidsvg.SVGParser$SVGAttr r3 = com.caverock.androidsvg.SVGParser.SVGAttr.fromString(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto Lc9
            r3 = 2
            if (r2 == r3) goto Lc2
            r3 = 3
            if (r2 == r3) goto Lad
            r3 = 4
            if (r2 == r3) goto L98
            r3 = 6
            if (r2 == r3) goto L7d
            java.lang.String r3 = "userSpaceOnUse"
            java.lang.String r4 = "objectBoundingBox"
            switch(r2) {
                case 40: goto L5f;
                case 41: goto L3f;
                case 42: goto L37;
                default: goto L35;
            }
        L35:
            goto Lcf
        L37:
            android.graphics.Matrix r1 = r5.m32140J0(r1)
            r6.f26363s = r1
            goto Lcf
        L3f:
            boolean r2 = r4.equals(r1)
            if (r2 == 0) goto L4b
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r6.f26362r = r1
            goto Lcf
        L4b:
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L57
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r6.f26362r = r1
            goto Lcf
        L57:
            com.caverock.androidsvg.SVGParseException r6 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r7 = "Invalid value for attribute patternContentUnits"
            r6.<init>(r7)
            throw r6
        L5f:
            boolean r2 = r4.equals(r1)
            if (r2 == 0) goto L6a
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r6.f26361q = r1
            goto Lcf
        L6a:
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L75
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r6.f26361q = r1
            goto Lcf
        L75:
            com.caverock.androidsvg.SVGParseException r6 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r7 = "Invalid value for attribute patternUnits"
            r6.<init>(r7)
            throw r6
        L7d:
            java.lang.String r2 = ""
            java.lang.String r3 = r7.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L95
            java.lang.String r2 = "http://www.w3.org/1999/xlink"
            java.lang.String r3 = r7.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Lcf
        L95:
            r6.f26368x = r1
            goto Lcf
        L98:
            com.caverock.androidsvg.SVG$o r1 = m32117o0(r1)
            r6.f26367w = r1
            boolean r1 = r1.m32059j()
            if (r1 != 0) goto La5
            goto Lcf
        La5:
            com.caverock.androidsvg.SVGParseException r6 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r7 = "Invalid <pattern> element. height cannot be negative"
            r6.<init>(r7)
            throw r6
        Lad:
            com.caverock.androidsvg.SVG$o r1 = m32117o0(r1)
            r6.f26366v = r1
            boolean r1 = r1.m32059j()
            if (r1 != 0) goto Lba
            goto Lcf
        Lba:
            com.caverock.androidsvg.SVGParseException r6 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r7 = "Invalid <pattern> element. width cannot be negative"
            r6.<init>(r7)
            throw r6
        Lc2:
            com.caverock.androidsvg.SVG$o r1 = m32117o0(r1)
            r6.f26365u = r1
            goto Lcf
        Lc9:
            com.caverock.androidsvg.SVG$o r1 = m32117o0(r1)
            r6.f26364t = r1
        Lcf:
            int r0 = r0 + 1
            goto L1
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGParser.m32145M(com.caverock.androidsvg.SVG$x, org.xml.sax.Attributes):void");
    }

    /* renamed from: N */
    public final void m32146N(SVG.C8523y c8523y, Attributes attributes, String str) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            if (SVGAttr.fromString(attributes.getLocalName(i11)) == SVGAttr.points) {
                C8536g c8536g = new C8536g(attributes.getValue(i11));
                ArrayList arrayList = new ArrayList();
                c8536g.m32203A();
                while (!c8536g.m32211h()) {
                    float fM32217n = c8536g.m32217n();
                    if (Float.isNaN(fM32217n)) {
                        throw new SVGParseException("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    c8536g.m32229z();
                    float fM32217n2 = c8536g.m32217n();
                    if (Float.isNaN(fM32217n2)) {
                        throw new SVGParseException("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    c8536g.m32229z();
                    arrayList.add(Float.valueOf(fM32217n));
                    arrayList.add(Float.valueOf(fM32217n2));
                }
                c8523y.f26372o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i12 = 0;
                while (it.hasNext()) {
                    c8523y.f26372o[i12] = ((Float) it.next()).floatValue();
                    i12++;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        continue;
     */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m32147O(com.caverock.androidsvg.SVG.C8504o0 r5, org.xml.sax.Attributes r6) throws com.caverock.androidsvg.SVGParseException {
        /*
            r4 = this;
            r0 = 0
        L1:
            int r1 = r6.getLength()
            if (r0 >= r1) goto L5e
            java.lang.String r1 = r6.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = com.caverock.androidsvg.SVGParser.C8530a.f26412b
            java.lang.String r3 = r6.getLocalName(r0)
            com.caverock.androidsvg.SVGParser$SVGAttr r3 = com.caverock.androidsvg.SVGParser.SVGAttr.fromString(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 35
            if (r2 == r3) goto L55
            r3 = 36
            if (r2 == r3) goto L4e
            switch(r2) {
                case 12: goto L47;
                case 13: goto L40;
                case 14: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L5b
        L2b:
            com.caverock.androidsvg.SVG$o r1 = m32117o0(r1)
            r5.f26329o = r1
            boolean r1 = r1.m32059j()
            if (r1 != 0) goto L38
            goto L5b
        L38:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r6 = "Invalid <radialGradient> element. r cannot be negative"
            r5.<init>(r6)
            throw r5
        L40:
            com.caverock.androidsvg.SVG$o r1 = m32117o0(r1)
            r5.f26328n = r1
            goto L5b
        L47:
            com.caverock.androidsvg.SVG$o r1 = m32117o0(r1)
            r5.f26327m = r1
            goto L5b
        L4e:
            com.caverock.androidsvg.SVG$o r1 = m32117o0(r1)
            r5.f26331q = r1
            goto L5b
        L55:
            com.caverock.androidsvg.SVG$o r1 = m32117o0(r1)
            r5.f26330p = r1
        L5b:
            int r0 = r0 + 1
            goto L1
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGParser.m32147O(com.caverock.androidsvg.SVG$o0, org.xml.sax.Attributes):void");
    }

    /* renamed from: O0 */
    public final void m32148O0(Attributes attributes) throws SVGParseException {
        m32184l("<path>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8515u c8515u = new SVG.C8515u();
        c8515u.f26316a = this.f26384a;
        c8515u.f26317b = this.f26385b;
        m32133D(c8515u, attributes);
        m32155S(c8515u, attributes);
        m32162W(c8515u, attributes);
        m32132C(c8515u, attributes);
        m32143L(c8515u, attributes);
        this.f26385b.mo32040i(c8515u);
    }

    /* renamed from: P */
    public final void m32149P(SVG.C8473a0 c8473a0, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                c8473a0.f26249o = m32117o0(strTrim);
            } else if (i12 == 2) {
                c8473a0.f26250p = m32117o0(strTrim);
            } else if (i12 == 3) {
                SVG.C8503o c8503oM32117o0 = m32117o0(strTrim);
                c8473a0.f26251q = c8503oM32117o0;
                if (c8503oM32117o0.m32059j()) {
                    throw new SVGParseException("Invalid <rect> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.C8503o c8503oM32117o02 = m32117o0(strTrim);
                c8473a0.f26252r = c8503oM32117o02;
                if (c8503oM32117o02.m32059j()) {
                    throw new SVGParseException("Invalid <rect> element. height cannot be negative");
                }
            } else if (i12 == 10) {
                SVG.C8503o c8503oM32117o03 = m32117o0(strTrim);
                c8473a0.f26253s = c8503oM32117o03;
                if (c8503oM32117o03.m32059j()) {
                    throw new SVGParseException("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i12 != 11) {
                continue;
            } else {
                SVG.C8503o c8503oM32117o04 = m32117o0(strTrim);
                c8473a0.f26254t = c8503oM32117o04;
                if (c8503oM32117o04.m32059j()) {
                    throw new SVGParseException("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    /* renamed from: P0 */
    public final void m32150P0(Attributes attributes) throws SVGParseException {
        m32184l("<pattern>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8521x c8521x = new SVG.C8521x();
        c8521x.f26316a = this.f26384a;
        c8521x.f26317b = this.f26385b;
        m32133D(c8521x, attributes);
        m32155S(c8521x, attributes);
        m32132C(c8521x, attributes);
        m32166Y(c8521x, attributes);
        m32145M(c8521x, attributes);
        this.f26385b.mo32040i(c8521x);
        this.f26385b = c8521x;
    }

    /* renamed from: Q */
    public final void m32151Q(SVG.C8482d0 c8482d0, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                c8482d0.f26274q = m32117o0(strTrim);
            } else if (i12 == 2) {
                c8482d0.f26275r = m32117o0(strTrim);
            } else if (i12 == 3) {
                SVG.C8503o c8503oM32117o0 = m32117o0(strTrim);
                c8482d0.f26276s = c8503oM32117o0;
                if (c8503oM32117o0.m32059j()) {
                    throw new SVGParseException("Invalid <svg> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.C8503o c8503oM32117o02 = m32117o0(strTrim);
                c8482d0.f26277t = c8503oM32117o02;
                if (c8503oM32117o02.m32059j()) {
                    throw new SVGParseException("Invalid <svg> element. height cannot be negative");
                }
            } else if (i12 == 5) {
                c8482d0.f26278u = strTrim;
            }
        }
    }

    /* renamed from: Q0 */
    public final void m32152Q0(Attributes attributes) throws SVGParseException {
        m32184l("<polygon>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8523y c8525z = new SVG.C8525z();
        c8525z.f26316a = this.f26384a;
        c8525z.f26317b = this.f26385b;
        m32133D(c8525z, attributes);
        m32155S(c8525z, attributes);
        m32162W(c8525z, attributes);
        m32132C(c8525z, attributes);
        m32146N(c8525z, attributes, "polygon");
        this.f26385b.mo32040i(c8525z);
    }

    /* renamed from: R */
    public final void m32153R(SVG.C8479c0 c8479c0, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()] == 37) {
                c8479c0.f26270h = m32187n0(strTrim);
            }
        }
    }

    /* renamed from: R0 */
    public final void m32154R0(Attributes attributes) throws SVGParseException {
        m32184l("<polyline>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8523y c8523y = new SVG.C8523y();
        c8523y.f26316a = this.f26384a;
        c8523y.f26317b = this.f26385b;
        m32133D(c8523y, attributes);
        m32155S(c8523y, attributes);
        m32162W(c8523y, attributes);
        m32132C(c8523y, attributes);
        m32146N(c8523y, attributes, "polyline");
        this.f26385b.mo32040i(c8523y);
    }

    /* renamed from: S */
    public final void m32155S(SVG.AbstractC8494j0 abstractC8494j0, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (strTrim.length() != 0) {
                int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
                if (i12 == 45) {
                    m32088E0(abstractC8494j0, strTrim);
                } else if (i12 != 46) {
                    if (abstractC8494j0.f26307e == null) {
                        abstractC8494j0.f26307e = new SVG.Style();
                    }
                    m32095S0(abstractC8494j0.f26307e, attributes.getLocalName(i11), attributes.getValue(i11).trim());
                } else {
                    abstractC8494j0.f26309g = CSSParser.m31956f(strTrim);
                }
            }
        }
    }

    /* renamed from: T */
    public final void m32156T(SVG.C8512s0 c8512s0, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()] == 6 && ("".equals(attributes.getURI(i11)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11)))) {
                c8512s0.f26349o = strTrim;
            }
        }
    }

    /* renamed from: T0 */
    public final void m32157T0(Attributes attributes) throws SVGParseException {
        m32184l("<radialGradient>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8504o0 c8504o0 = new SVG.C8504o0();
        c8504o0.f26316a = this.f26384a;
        c8504o0.f26317b = this.f26385b;
        m32133D(c8504o0, attributes);
        m32155S(c8504o0, attributes);
        m32135F(c8504o0, attributes);
        m32147O(c8504o0, attributes);
        this.f26385b.mo32040i(c8504o0);
        this.f26385b = c8504o0;
    }

    /* renamed from: U */
    public final void m32158U(SVG.C8522x0 c8522x0, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 != 6) {
                if (i12 == 39) {
                    c8522x0.f26370p = m32117o0(strTrim);
                }
            } else if ("".equals(attributes.getURI(i11)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11))) {
                c8522x0.f26369o = strTrim;
            }
        }
    }

    /* renamed from: U0 */
    public final void m32159U0(Attributes attributes) throws SVGParseException {
        m32184l("<rect>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8473a0 c8473a0 = new SVG.C8473a0();
        c8473a0.f26316a = this.f26384a;
        c8473a0.f26317b = this.f26385b;
        m32133D(c8473a0, attributes);
        m32155S(c8473a0, attributes);
        m32162W(c8473a0, attributes);
        m32132C(c8473a0, attributes);
        m32149P(c8473a0, attributes);
        this.f26385b.mo32040i(c8473a0);
    }

    /* renamed from: V */
    public final void m32160V(SVG.AbstractC8524y0 abstractC8524y0, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                abstractC8524y0.f26373o = m32118p0(strTrim);
            } else if (i12 == 2) {
                abstractC8524y0.f26374p = m32118p0(strTrim);
            } else if (i12 == 19) {
                abstractC8524y0.f26375q = m32118p0(strTrim);
            } else if (i12 == 20) {
                abstractC8524y0.f26376r = m32118p0(strTrim);
            }
        }
    }

    /* renamed from: V0 */
    public final void m32161V0(Attributes attributes) throws SVGParseException {
        m32184l("<solidColor>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8476b0 c8476b0 = new SVG.C8476b0();
        c8476b0.f26316a = this.f26384a;
        c8476b0.f26317b = this.f26385b;
        m32133D(c8476b0, attributes);
        m32155S(c8476b0, attributes);
        this.f26385b.mo32040i(c8476b0);
        this.f26385b = c8476b0;
    }

    /* renamed from: W */
    public final void m32162W(SVG.InterfaceC8499m interfaceC8499m, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            if (SVGAttr.fromString(attributes.getLocalName(i11)) == SVGAttr.transform) {
                interfaceC8499m.mo32052l(m32140J0(attributes.getValue(i11)));
            }
        }
    }

    /* renamed from: W0 */
    public final void m32163W0() {
        this.f26384a = new SVG();
    }

    /* renamed from: X */
    public final void m32164X(SVG.C8477b1 c8477b1, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                c8477b1.f26262q = m32117o0(strTrim);
            } else if (i12 == 2) {
                c8477b1.f26263r = m32117o0(strTrim);
            } else if (i12 == 3) {
                SVG.C8503o c8503oM32117o0 = m32117o0(strTrim);
                c8477b1.f26264s = c8503oM32117o0;
                if (c8503oM32117o0.m32059j()) {
                    throw new SVGParseException("Invalid <use> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.C8503o c8503oM32117o02 = m32117o0(strTrim);
                c8477b1.f26265t = c8503oM32117o02;
                if (c8503oM32117o02.m32059j()) {
                    throw new SVGParseException("Invalid <use> element. height cannot be negative");
                }
            } else if (i12 == 6 && ("".equals(attributes.getURI(i11)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11)))) {
                c8477b1.f26261p = strTrim;
            }
        }
    }

    /* renamed from: X0 */
    public final void m32165X0(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
        if (this.f26386c) {
            this.f26387d++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            SVGElem sVGElemFromString = SVGElem.fromString(str2);
            switch (C8530a.f26411a[sVGElemFromString.ordinal()]) {
                case 1:
                    m32170a1(attributes);
                    break;
                case 2:
                case 3:
                    m32190q(attributes);
                    break;
                case 4:
                    m32185m(attributes);
                    break;
                case 5:
                    m32180i1(attributes);
                    break;
                case 6:
                    m32148O0(attributes);
                    break;
                case 7:
                    m32159U0(attributes);
                    break;
                case 8:
                    m32179i(attributes);
                    break;
                case 9:
                    m32186n(attributes);
                    break;
                case 10:
                    m32193v(attributes);
                    break;
                case 11:
                    m32154R0(attributes);
                    break;
                case 12:
                    m32152Q0(attributes);
                    break;
                case 13:
                    m32173d1(attributes);
                    break;
                case 14:
                    m32178h1(attributes);
                    break;
                case 15:
                    m32176g1(attributes);
                    break;
                case 16:
                    m32183k1(attributes);
                    break;
                case 17:
                    m32171b1(attributes);
                    break;
                case 18:
                    m32195x(attributes);
                    break;
                case 19:
                    m32194w(attributes);
                    break;
                case 20:
                    m32157T0(attributes);
                    break;
                case 21:
                    m32167Y0(attributes);
                    break;
                case 22:
                case 23:
                    this.f26388e = true;
                    this.f26389f = sVGElemFromString;
                    break;
                case 24:
                    m32182k(attributes);
                    break;
                case 25:
                    m32175f1(attributes);
                    break;
                case 26:
                    m32150P0(attributes);
                    break;
                case C16177c9.f47433J /* 27 */:
                    m32192u(attributes);
                    break;
                case 28:
                    m32181j1(attributes);
                    break;
                case C16177c9.f47434K /* 29 */:
                    m32197y(attributes);
                    break;
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                    m32169Z0(attributes);
                    break;
                case 31:
                    m32161V0(attributes);
                    break;
                default:
                    this.f26386c = true;
                    this.f26387d = 1;
                    break;
            }
        }
    }

    /* renamed from: Y */
    public final void m32166Y(SVG.AbstractC8506p0 abstractC8506p0, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 7) {
                m32127w0(abstractC8506p0, strTrim);
            } else if (i12 == 87) {
                abstractC8506p0.f26336p = m32094N0(strTrim);
            }
        }
    }

    /* renamed from: Y0 */
    public final void m32167Y0(Attributes attributes) throws SVGParseException {
        m32184l("<stop>", new Object[0]);
        SVG.InterfaceC8490h0 interfaceC8490h0 = this.f26385b;
        if (interfaceC8490h0 == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(interfaceC8490h0 instanceof SVG.AbstractC8493j)) {
            throw new SVGParseException("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        SVG.C8479c0 c8479c0 = new SVG.C8479c0();
        c8479c0.f26316a = this.f26384a;
        c8479c0.f26317b = this.f26385b;
        m32133D(c8479c0, attributes);
        m32155S(c8479c0, attributes);
        m32153R(c8479c0, attributes);
        this.f26385b.mo32040i(c8479c0);
        this.f26385b = c8479c0;
    }

    /* renamed from: Z */
    public final void m32168Z(String str) {
        this.f26384a.m32009a(new CSSParser(CSSParser.MediaType.screen, CSSParser.Source.Document).m31963d(str));
    }

    /* renamed from: Z0 */
    public final void m32169Z0(Attributes attributes) throws SVGParseException {
        m32184l("<style>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        String str = "all";
        boolean zEquals = true;
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = C8530a.f26412b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 88) {
                zEquals = strTrim.equals("text/css");
            } else if (i12 == 89) {
                str = strTrim;
            }
        }
        if (zEquals && CSSParser.m31954b(str, CSSParser.MediaType.screen)) {
            this.f26391h = true;
        } else {
            this.f26386c = true;
            this.f26387d = 1;
        }
    }

    /* renamed from: a1 */
    public final void m32170a1(Attributes attributes) throws SVGParseException {
        m32184l("<svg>", new Object[0]);
        SVG.C8482d0 c8482d0 = new SVG.C8482d0();
        c8482d0.f26316a = this.f26384a;
        c8482d0.f26317b = this.f26385b;
        m32133D(c8482d0, attributes);
        m32155S(c8482d0, attributes);
        m32132C(c8482d0, attributes);
        m32166Y(c8482d0, attributes);
        m32151Q(c8482d0, attributes);
        SVG.InterfaceC8490h0 interfaceC8490h0 = this.f26385b;
        if (interfaceC8490h0 == null) {
            this.f26384a.m32029z(c8482d0);
        } else {
            interfaceC8490h0.mo32040i(c8482d0);
        }
        this.f26385b = c8482d0;
    }

    /* renamed from: b1 */
    public final void m32171b1(Attributes attributes) throws SVGParseException {
        m32184l("<symbol>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.AbstractC8506p0 c8510r0 = new SVG.C8510r0();
        c8510r0.f26316a = this.f26384a;
        c8510r0.f26317b = this.f26385b;
        m32133D(c8510r0, attributes);
        m32155S(c8510r0, attributes);
        m32132C(c8510r0, attributes);
        m32166Y(c8510r0, attributes);
        this.f26385b.mo32040i(c8510r0);
        this.f26385b = c8510r0;
    }

    /* renamed from: c1 */
    public final void m32172c1(String str) {
        if (this.f26386c) {
            return;
        }
        if (this.f26388e) {
            if (this.f26390g == null) {
                this.f26390g = new StringBuilder(str.length());
            }
            this.f26390g.append(str);
        } else if (this.f26391h) {
            if (this.f26392i == null) {
                this.f26392i = new StringBuilder(str.length());
            }
            this.f26392i.append(str);
        } else if (this.f26385b instanceof SVG.AbstractC8520w0) {
            m32177h(str);
        }
    }

    /* renamed from: d1 */
    public final void m32173d1(Attributes attributes) throws SVGParseException {
        m32184l("<text>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8516u0 c8516u0 = new SVG.C8516u0();
        c8516u0.f26316a = this.f26384a;
        c8516u0.f26317b = this.f26385b;
        m32133D(c8516u0, attributes);
        m32155S(c8516u0, attributes);
        m32162W(c8516u0, attributes);
        m32132C(c8516u0, attributes);
        m32160V(c8516u0, attributes);
        this.f26385b.mo32040i(c8516u0);
        this.f26385b = c8516u0;
    }

    /* renamed from: e1 */
    public final void m32174e1(char[] cArr, int i11, int i12) {
        if (this.f26386c) {
            return;
        }
        if (this.f26388e) {
            if (this.f26390g == null) {
                this.f26390g = new StringBuilder(i12);
            }
            this.f26390g.append(cArr, i11, i12);
        } else if (this.f26391h) {
            if (this.f26392i == null) {
                this.f26392i = new StringBuilder(i12);
            }
            this.f26392i.append(cArr, i11, i12);
        } else if (this.f26385b instanceof SVG.AbstractC8520w0) {
            m32177h(new String(cArr, i11, i12));
        }
    }

    /* renamed from: f1 */
    public final void m32175f1(Attributes attributes) throws SVGParseException {
        m32184l("<textPath>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8522x0 c8522x0 = new SVG.C8522x0();
        c8522x0.f26316a = this.f26384a;
        c8522x0.f26317b = this.f26385b;
        m32133D(c8522x0, attributes);
        m32155S(c8522x0, attributes);
        m32132C(c8522x0, attributes);
        m32158U(c8522x0, attributes);
        this.f26385b.mo32040i(c8522x0);
        this.f26385b = c8522x0;
        SVG.InterfaceC8490h0 interfaceC8490h0 = c8522x0.f26317b;
        if (interfaceC8490h0 instanceof SVG.InterfaceC8526z0) {
            c8522x0.m32072p((SVG.InterfaceC8526z0) interfaceC8490h0);
        } else {
            c8522x0.m32072p(((SVG.InterfaceC8518v0) interfaceC8490h0).mo32033e());
        }
    }

    /* renamed from: g1 */
    public final void m32176g1(Attributes attributes) throws SVGParseException {
        m32184l("<tref>", new Object[0]);
        SVG.InterfaceC8490h0 interfaceC8490h0 = this.f26385b;
        if (interfaceC8490h0 == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(interfaceC8490h0 instanceof SVG.AbstractC8520w0)) {
            throw new SVGParseException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        SVG.C8512s0 c8512s0 = new SVG.C8512s0();
        c8512s0.f26316a = this.f26384a;
        c8512s0.f26317b = this.f26385b;
        m32133D(c8512s0, attributes);
        m32155S(c8512s0, attributes);
        m32132C(c8512s0, attributes);
        m32156T(c8512s0, attributes);
        this.f26385b.mo32040i(c8512s0);
        SVG.InterfaceC8490h0 interfaceC8490h02 = c8512s0.f26317b;
        if (interfaceC8490h02 instanceof SVG.InterfaceC8526z0) {
            c8512s0.m32061p((SVG.InterfaceC8526z0) interfaceC8490h02);
        } else {
            c8512s0.m32061p(((SVG.InterfaceC8518v0) interfaceC8490h02).mo32033e());
        }
    }

    /* renamed from: h */
    public final void m32177h(String str) {
        SVG.AbstractC8486f0 abstractC8486f0 = (SVG.AbstractC8486f0) this.f26385b;
        int size = abstractC8486f0.f26283i.size();
        SVG.C8498l0 c8498l0 = size == 0 ? null : (SVG.C8498l0) abstractC8486f0.f26283i.get(size - 1);
        if (!(c8498l0 instanceof SVG.C8474a1)) {
            this.f26385b.mo32040i(new SVG.C8474a1(str));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        SVG.C8474a1 c8474a1 = (SVG.C8474a1) c8498l0;
        sb2.append(c8474a1.f26255c);
        sb2.append(str);
        c8474a1.f26255c = sb2.toString();
    }

    /* renamed from: h1 */
    public final void m32178h1(Attributes attributes) throws SVGParseException {
        m32184l("<tspan>", new Object[0]);
        SVG.InterfaceC8490h0 interfaceC8490h0 = this.f26385b;
        if (interfaceC8490h0 == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(interfaceC8490h0 instanceof SVG.AbstractC8520w0)) {
            throw new SVGParseException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        SVG.C8514t0 c8514t0 = new SVG.C8514t0();
        c8514t0.f26316a = this.f26384a;
        c8514t0.f26317b = this.f26385b;
        m32133D(c8514t0, attributes);
        m32155S(c8514t0, attributes);
        m32132C(c8514t0, attributes);
        m32160V(c8514t0, attributes);
        this.f26385b.mo32040i(c8514t0);
        this.f26385b = c8514t0;
        SVG.InterfaceC8490h0 interfaceC8490h02 = c8514t0.f26317b;
        if (interfaceC8490h02 instanceof SVG.InterfaceC8526z0) {
            c8514t0.m32062p((SVG.InterfaceC8526z0) interfaceC8490h02);
        } else {
            c8514t0.m32062p(((SVG.InterfaceC8518v0) interfaceC8490h02).mo32033e());
        }
    }

    /* renamed from: i */
    public final void m32179i(Attributes attributes) throws SVGParseException {
        m32184l("<circle>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8481d c8481d = new SVG.C8481d();
        c8481d.f26316a = this.f26384a;
        c8481d.f26317b = this.f26385b;
        m32133D(c8481d, attributes);
        m32155S(c8481d, attributes);
        m32162W(c8481d, attributes);
        m32132C(c8481d, attributes);
        m32130A(c8481d, attributes);
        this.f26385b.mo32040i(c8481d);
    }

    /* renamed from: i1 */
    public final void m32180i1(Attributes attributes) throws SVGParseException {
        m32184l("<use>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8477b1 c8477b1 = new SVG.C8477b1();
        c8477b1.f26316a = this.f26384a;
        c8477b1.f26317b = this.f26385b;
        m32133D(c8477b1, attributes);
        m32155S(c8477b1, attributes);
        m32162W(c8477b1, attributes);
        m32132C(c8477b1, attributes);
        m32164X(c8477b1, attributes);
        this.f26385b.mo32040i(c8477b1);
        this.f26385b = c8477b1;
    }

    /* renamed from: j1 */
    public final void m32181j1(Attributes attributes) throws SVGParseException {
        m32184l("<view>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.AbstractC8506p0 c8480c1 = new SVG.C8480c1();
        c8480c1.f26316a = this.f26384a;
        c8480c1.f26317b = this.f26385b;
        m32133D(c8480c1, attributes);
        m32132C(c8480c1, attributes);
        m32166Y(c8480c1, attributes);
        this.f26385b.mo32040i(c8480c1);
        this.f26385b = c8480c1;
    }

    /* renamed from: k */
    public final void m32182k(Attributes attributes) throws SVGParseException {
        m32184l("<clipPath>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8483e c8483e = new SVG.C8483e();
        c8483e.f26316a = this.f26384a;
        c8483e.f26317b = this.f26385b;
        m32133D(c8483e, attributes);
        m32155S(c8483e, attributes);
        m32162W(c8483e, attributes);
        m32132C(c8483e, attributes);
        m32131B(c8483e, attributes);
        this.f26385b.mo32040i(c8483e);
        this.f26385b = c8483e;
    }

    /* renamed from: k1 */
    public final void m32183k1(Attributes attributes) throws SVGParseException {
        m32184l("<switch>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8508q0 c8508q0 = new SVG.C8508q0();
        c8508q0.f26316a = this.f26384a;
        c8508q0.f26317b = this.f26385b;
        m32133D(c8508q0, attributes);
        m32155S(c8508q0, attributes);
        m32162W(c8508q0, attributes);
        m32132C(c8508q0, attributes);
        this.f26385b.mo32040i(c8508q0);
        this.f26385b = c8508q0;
    }

    /* renamed from: l */
    public final void m32184l(String str, Object... objArr) {
    }

    /* renamed from: m */
    public final void m32185m(Attributes attributes) throws SVGParseException {
        m32184l("<defs>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8489h c8489h = new SVG.C8489h();
        c8489h.f26316a = this.f26384a;
        c8489h.f26317b = this.f26385b;
        m32133D(c8489h, attributes);
        m32155S(c8489h, attributes);
        m32162W(c8489h, attributes);
        this.f26385b.mo32040i(c8489h);
        this.f26385b = c8489h;
    }

    /* renamed from: n */
    public final void m32186n(Attributes attributes) throws SVGParseException {
        m32184l("<ellipse>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8491i c8491i = new SVG.C8491i();
        c8491i.f26316a = this.f26384a;
        c8491i.f26317b = this.f26385b;
        m32133D(c8491i, attributes);
        m32155S(c8491i, attributes);
        m32162W(c8491i, attributes);
        m32132C(c8491i, attributes);
        m32134E(c8491i, attributes);
        this.f26385b.mo32040i(c8491i);
    }

    /* renamed from: n0 */
    public final Float m32187n0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z11 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z11 = false;
        }
        try {
            float fM32109g0 = m32109g0(str, 0, length);
            float f11 = 100.0f;
            if (z11) {
                fM32109g0 /= 100.0f;
            }
            if (fM32109g0 < 0.0f) {
                f11 = 0.0f;
            } else if (fM32109g0 <= 100.0f) {
                f11 = fM32109g0;
            }
            return Float.valueOf(f11);
        } catch (NumberFormatException e11) {
            throw new SVGParseException("Invalid offset value in <stop>: " + str, e11);
        }
    }

    /* renamed from: o */
    public final void m32188o() {
    }

    /* renamed from: p */
    public final void m32189p(String str, String str2, String str3) {
        if (this.f26386c) {
            int i11 = this.f26387d - 1;
            this.f26387d = i11;
            if (i11 == 0) {
                this.f26386c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i12 = C8530a.f26411a[SVGElem.fromString(str2).ordinal()];
            if (i12 != 1 && i12 != 2 && i12 != 4 && i12 != 5 && i12 != 13 && i12 != 14) {
                switch (i12) {
                    case 22:
                    case 23:
                        this.f26388e = false;
                        StringBuilder sb2 = this.f26390g;
                        if (sb2 != null) {
                            SVGElem sVGElem = this.f26389f;
                            if (sVGElem == SVGElem.title) {
                                this.f26384a.m32008A(sb2.toString());
                            } else if (sVGElem == SVGElem.desc) {
                                this.f26384a.m32025v(sb2.toString());
                            }
                            this.f26390g.setLength(0);
                            break;
                        }
                        break;
                    case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                        StringBuilder sb3 = this.f26392i;
                        if (sb3 != null) {
                            this.f26391h = false;
                            m32168Z(sb3.toString());
                            this.f26392i.setLength(0);
                            break;
                        }
                        break;
                }
                return;
            }
            this.f26385b = ((SVG.C8498l0) this.f26385b).f26317b;
        }
    }

    /* renamed from: q */
    public final void m32190q(Attributes attributes) throws SVGParseException {
        m32184l("<g>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8497l c8497l = new SVG.C8497l();
        c8497l.f26316a = this.f26384a;
        c8497l.f26317b = this.f26385b;
        m32133D(c8497l, attributes);
        m32155S(c8497l, attributes);
        m32162W(c8497l, attributes);
        m32132C(c8497l, attributes);
        this.f26385b.mo32040i(c8497l);
        this.f26385b = c8497l;
    }

    /* renamed from: r */
    public final void m32191r(String str, Map map) {
        if (str.equals("xml-stylesheet")) {
            SVG.m32003k();
        }
    }

    /* renamed from: u */
    public final void m32192u(Attributes attributes) throws SVGParseException {
        m32184l("<image>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8501n c8501n = new SVG.C8501n();
        c8501n.f26316a = this.f26384a;
        c8501n.f26317b = this.f26385b;
        m32133D(c8501n, attributes);
        m32155S(c8501n, attributes);
        m32162W(c8501n, attributes);
        m32132C(c8501n, attributes);
        m32136G(c8501n, attributes);
        this.f26385b.mo32040i(c8501n);
        this.f26385b = c8501n;
    }

    /* renamed from: v */
    public final void m32193v(Attributes attributes) throws SVGParseException {
        m32184l("<line>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8505p c8505p = new SVG.C8505p();
        c8505p.f26316a = this.f26384a;
        c8505p.f26317b = this.f26385b;
        m32133D(c8505p, attributes);
        m32155S(c8505p, attributes);
        m32162W(c8505p, attributes);
        m32132C(c8505p, attributes);
        m32137H(c8505p, attributes);
        this.f26385b.mo32040i(c8505p);
    }

    /* renamed from: w */
    public final void m32194w(Attributes attributes) throws SVGParseException {
        m32184l("<linearGradient>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8496k0 c8496k0 = new SVG.C8496k0();
        c8496k0.f26316a = this.f26384a;
        c8496k0.f26317b = this.f26385b;
        m32133D(c8496k0, attributes);
        m32155S(c8496k0, attributes);
        m32135F(c8496k0, attributes);
        m32138I(c8496k0, attributes);
        this.f26385b.mo32040i(c8496k0);
        this.f26385b = c8496k0;
    }

    /* renamed from: x */
    public final void m32195x(Attributes attributes) throws SVGParseException {
        m32184l("<marker>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8507q c8507q = new SVG.C8507q();
        c8507q.f26316a = this.f26384a;
        c8507q.f26317b = this.f26385b;
        m32133D(c8507q, attributes);
        m32155S(c8507q, attributes);
        m32132C(c8507q, attributes);
        m32166Y(c8507q, attributes);
        m32139J(c8507q, attributes);
        this.f26385b.mo32040i(c8507q);
        this.f26385b = c8507q;
    }

    /* renamed from: x0 */
    public final Map m32196x0(C8536g c8536g) {
        HashMap map = new HashMap();
        c8536g.m32203A();
        String strM32222s = c8536g.m32222s('=');
        while (strM32222s != null) {
            c8536g.m32209f('=');
            map.put(strM32222s, c8536g.m32220q());
            c8536g.m32203A();
            strM32222s = c8536g.m32222s('=');
        }
        return map;
    }

    /* renamed from: y */
    public final void m32197y(Attributes attributes) throws SVGParseException {
        m32184l("<mask>", new Object[0]);
        if (this.f26385b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        SVG.C8509r c8509r = new SVG.C8509r();
        c8509r.f26316a = this.f26384a;
        c8509r.f26317b = this.f26385b;
        m32133D(c8509r, attributes);
        m32155S(c8509r, attributes);
        m32132C(c8509r, attributes);
        m32141K(c8509r, attributes);
        this.f26385b.mo32040i(c8509r);
        this.f26385b = c8509r;
    }

    /* renamed from: z */
    public SVG m32198z(InputStream inputStream, boolean z11) throws IOException {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i11 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i11 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            m32144L0(inputStream, z11);
            return this.f26384a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }
}
