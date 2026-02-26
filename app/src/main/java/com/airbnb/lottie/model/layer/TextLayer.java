package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.C1399m;
import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.InterfaceC3992m0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTextRangeSelector;
import com.airbnb.lottie.model.animatable.AnimatableTextStyle;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.utils.C4025a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p486p6.C20069d;
import p509q6.AbstractC20371a;
import p509q6.C20374d;
import p509q6.C20385o;
import p509q6.C20387q;
import p669v6.AbstractC22418k;
import p699w6.C22681c;

/* loaded from: classes3.dex */
public class TextLayer extends BaseLayer {
    private final C1399m codePointCache;

    @Nullable
    private AbstractC20371a colorAnimation;

    @Nullable
    private AbstractC20371a colorCallbackAnimation;
    private final C3983i composition;
    private final Map<FontCharacter, List<C20069d>> contentsForCharacter;
    private final Paint fillPaint;
    private final LottieDrawable lottieDrawable;
    private final Matrix matrix;

    @Nullable
    private AbstractC20371a opacityAnimation;
    private final RectF rectF;
    private final StringBuilder stringBuilder;

    @Nullable
    private AbstractC20371a strokeColorAnimation;

    @Nullable
    private AbstractC20371a strokeColorCallbackAnimation;
    private final Paint strokePaint;

    @Nullable
    private AbstractC20371a strokeWidthAnimation;

    @Nullable
    private AbstractC20371a strokeWidthCallbackAnimation;
    private final C20385o textAnimation;

    @Nullable
    private AbstractC20371a textRangeEndAnimation;

    @Nullable
    private AbstractC20371a textRangeOffsetAnimation;

    @Nullable
    private AbstractC20371a textRangeStartAnimation;
    private TextRangeUnits textRangeUnits;

    @Nullable
    private AbstractC20371a textSizeCallbackAnimation;
    private final List<TextSubLine> textSubLines;

    @Nullable
    private AbstractC20371a trackingAnimation;

    @Nullable
    private AbstractC20371a trackingCallbackAnimation;

    @Nullable
    private AbstractC20371a typefaceCallbackAnimation;

    /* renamed from: com.airbnb.lottie.model.layer.TextLayer$3 */
    public static /* synthetic */ class C39973 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class TextSubLine {
        private String text;
        private float width;

        private TextSubLine() {
            this.text = "";
            this.width = 0.0f;
        }

        public void set(String str, float f11) {
            this.text = str;
            this.width = f11;
        }
    }

    public TextLayer(LottieDrawable lottieDrawable, Layer layer) {
        AnimatableTextRangeSelector animatableTextRangeSelector;
        AnimatableTextRangeSelector animatableTextRangeSelector2;
        AnimatableIntegerValue animatableIntegerValue;
        AnimatableTextRangeSelector animatableTextRangeSelector3;
        AnimatableIntegerValue animatableIntegerValue2;
        AnimatableTextRangeSelector animatableTextRangeSelector4;
        AnimatableIntegerValue animatableIntegerValue3;
        AnimatableTextStyle animatableTextStyle;
        AnimatableIntegerValue animatableIntegerValue4;
        AnimatableTextStyle animatableTextStyle2;
        AnimatableFloatValue animatableFloatValue;
        AnimatableTextStyle animatableTextStyle3;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableTextStyle animatableTextStyle4;
        AnimatableColorValue animatableColorValue;
        AnimatableTextStyle animatableTextStyle5;
        AnimatableColorValue animatableColorValue2;
        super(lottieDrawable, layer);
        this.stringBuilder = new StringBuilder(2);
        this.rectF = new RectF();
        this.matrix = new Matrix();
        int i11 = 1;
        this.fillPaint = new Paint(i11) { // from class: com.airbnb.lottie.model.layer.TextLayer.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.strokePaint = new Paint(i11) { // from class: com.airbnb.lottie.model.layer.TextLayer.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.contentsForCharacter = new HashMap();
        this.codePointCache = new C1399m();
        this.textSubLines = new ArrayList();
        this.textRangeUnits = TextRangeUnits.INDEX;
        this.lottieDrawable = lottieDrawable;
        this.composition = layer.getComposition();
        C20385o c20385oCreateAnimation = layer.getText().createAnimation();
        this.textAnimation = c20385oCreateAnimation;
        c20385oCreateAnimation.m65212a(this);
        addAnimation(c20385oCreateAnimation);
        AnimatableTextProperties textProperties = layer.getTextProperties();
        if (textProperties != null && (animatableTextStyle5 = textProperties.textStyle) != null && (animatableColorValue2 = animatableTextStyle5.color) != null) {
            AbstractC20371a abstractC20371aCreateAnimation = animatableColorValue2.createAnimation();
            this.colorAnimation = abstractC20371aCreateAnimation;
            abstractC20371aCreateAnimation.m65212a(this);
            addAnimation(this.colorAnimation);
        }
        if (textProperties != null && (animatableTextStyle4 = textProperties.textStyle) != null && (animatableColorValue = animatableTextStyle4.stroke) != null) {
            AbstractC20371a abstractC20371aCreateAnimation2 = animatableColorValue.createAnimation();
            this.strokeColorAnimation = abstractC20371aCreateAnimation2;
            abstractC20371aCreateAnimation2.m65212a(this);
            addAnimation(this.strokeColorAnimation);
        }
        if (textProperties != null && (animatableTextStyle3 = textProperties.textStyle) != null && (animatableFloatValue2 = animatableTextStyle3.strokeWidth) != null) {
            C20374d c20374dCreateAnimation = animatableFloatValue2.createAnimation();
            this.strokeWidthAnimation = c20374dCreateAnimation;
            c20374dCreateAnimation.m65212a(this);
            addAnimation(this.strokeWidthAnimation);
        }
        if (textProperties != null && (animatableTextStyle2 = textProperties.textStyle) != null && (animatableFloatValue = animatableTextStyle2.tracking) != null) {
            C20374d c20374dCreateAnimation2 = animatableFloatValue.createAnimation();
            this.trackingAnimation = c20374dCreateAnimation2;
            c20374dCreateAnimation2.m65212a(this);
            addAnimation(this.trackingAnimation);
        }
        if (textProperties != null && (animatableTextStyle = textProperties.textStyle) != null && (animatableIntegerValue4 = animatableTextStyle.opacity) != null) {
            AbstractC20371a abstractC20371aCreateAnimation3 = animatableIntegerValue4.createAnimation();
            this.opacityAnimation = abstractC20371aCreateAnimation3;
            abstractC20371aCreateAnimation3.m65212a(this);
            addAnimation(this.opacityAnimation);
        }
        if (textProperties != null && (animatableTextRangeSelector4 = textProperties.rangeSelector) != null && (animatableIntegerValue3 = animatableTextRangeSelector4.start) != null) {
            AbstractC20371a abstractC20371aCreateAnimation4 = animatableIntegerValue3.createAnimation();
            this.textRangeStartAnimation = abstractC20371aCreateAnimation4;
            abstractC20371aCreateAnimation4.m65212a(this);
            addAnimation(this.textRangeStartAnimation);
        }
        if (textProperties != null && (animatableTextRangeSelector3 = textProperties.rangeSelector) != null && (animatableIntegerValue2 = animatableTextRangeSelector3.end) != null) {
            AbstractC20371a abstractC20371aCreateAnimation5 = animatableIntegerValue2.createAnimation();
            this.textRangeEndAnimation = abstractC20371aCreateAnimation5;
            abstractC20371aCreateAnimation5.m65212a(this);
            addAnimation(this.textRangeEndAnimation);
        }
        if (textProperties != null && (animatableTextRangeSelector2 = textProperties.rangeSelector) != null && (animatableIntegerValue = animatableTextRangeSelector2.offset) != null) {
            AbstractC20371a abstractC20371aCreateAnimation6 = animatableIntegerValue.createAnimation();
            this.textRangeOffsetAnimation = abstractC20371aCreateAnimation6;
            abstractC20371aCreateAnimation6.m65212a(this);
            addAnimation(this.textRangeOffsetAnimation);
        }
        if (textProperties == null || (animatableTextRangeSelector = textProperties.rangeSelector) == null) {
            return;
        }
        this.textRangeUnits = animatableTextRangeSelector.units;
    }

    private String codePointToString(String str, int i11) {
        int iCodePointAt = str.codePointAt(i11);
        int iCharCount = Character.charCount(iCodePointAt) + i11;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!isModifier(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j11 = iCodePointAt;
        if (this.codePointCache.m5561e(j11)) {
            return (String) this.codePointCache.m5562f(j11);
        }
        this.stringBuilder.setLength(0);
        while (i11 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i11);
            this.stringBuilder.appendCodePoint(iCodePointAt3);
            i11 += Character.charCount(iCodePointAt3);
        }
        String string = this.stringBuilder.toString();
        this.codePointCache.mo5566m(j11, string);
        return string;
    }

    private void configurePaint(DocumentData documentData, int i11, int i12) {
        AbstractC20371a abstractC20371a = this.colorCallbackAnimation;
        if (abstractC20371a != null) {
            this.fillPaint.setColor(((Integer) abstractC20371a.mo65219h()).intValue());
        } else if (this.colorAnimation == null || !isIndexInRangeSelection(i12)) {
            this.fillPaint.setColor(documentData.color);
        } else {
            this.fillPaint.setColor(((Integer) this.colorAnimation.mo65219h()).intValue());
        }
        AbstractC20371a abstractC20371a2 = this.strokeColorCallbackAnimation;
        if (abstractC20371a2 != null) {
            this.strokePaint.setColor(((Integer) abstractC20371a2.mo65219h()).intValue());
        } else if (this.strokeColorAnimation == null || !isIndexInRangeSelection(i12)) {
            this.strokePaint.setColor(documentData.strokeColor);
        } else {
            this.strokePaint.setColor(((Integer) this.strokeColorAnimation.mo65219h()).intValue());
        }
        int iIntValue = 100;
        int iIntValue2 = this.transform.m65276h() == null ? 100 : ((Integer) this.transform.m65276h().mo65219h()).intValue();
        if (this.opacityAnimation != null && isIndexInRangeSelection(i12)) {
            iIntValue = ((Integer) this.opacityAnimation.mo65219h()).intValue();
        }
        int iRound = Math.round(((((iIntValue2 * 255.0f) / 100.0f) * (iIntValue / 100.0f)) * i11) / 255.0f);
        this.fillPaint.setAlpha(iRound);
        this.strokePaint.setAlpha(iRound);
        AbstractC20371a abstractC20371a3 = this.strokeWidthCallbackAnimation;
        if (abstractC20371a3 != null) {
            this.strokePaint.setStrokeWidth(((Float) abstractC20371a3.mo65219h()).floatValue());
        } else if (this.strokeWidthAnimation == null || !isIndexInRangeSelection(i12)) {
            this.strokePaint.setStrokeWidth(documentData.strokeWidth * AbstractC22418k.m71524e());
        } else {
            this.strokePaint.setStrokeWidth(((Float) this.strokeWidthAnimation.mo65219h()).floatValue());
        }
    }

    private void drawCharacter(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void drawCharacterAsGlyph(FontCharacter fontCharacter, float f11, DocumentData documentData, Canvas canvas, int i11, int i12) {
        configurePaint(documentData, i12, i11);
        List<C20069d> contentsForCharacter = getContentsForCharacter(fontCharacter);
        for (int i13 = 0; i13 < contentsForCharacter.size(); i13++) {
            Path path = contentsForCharacter.get(i13).getPath();
            path.computeBounds(this.rectF, false);
            this.matrix.reset();
            this.matrix.preTranslate(0.0f, (-documentData.baselineShift) * AbstractC22418k.m71524e());
            this.matrix.preScale(f11, f11);
            path.transform(this.matrix);
            if (documentData.strokeOverFill) {
                drawGlyph(path, this.fillPaint, canvas);
                drawGlyph(path, this.strokePaint, canvas);
            } else {
                drawGlyph(path, this.strokePaint, canvas);
                drawGlyph(path, this.fillPaint, canvas);
            }
        }
    }

    private void drawCharacterFromFont(String str, DocumentData documentData, Canvas canvas, int i11, int i12) {
        configurePaint(documentData, i12, i11);
        if (documentData.strokeOverFill) {
            drawCharacter(str, this.fillPaint, canvas);
            drawCharacter(str, this.strokePaint, canvas);
        } else {
            drawCharacter(str, this.strokePaint, canvas);
            drawCharacter(str, this.fillPaint, canvas);
        }
    }

    private void drawFontTextLine(String str, DocumentData documentData, Canvas canvas, float f11, int i11, int i12) {
        int length = 0;
        while (length < str.length()) {
            String strCodePointToString = codePointToString(str, length);
            DocumentData documentData2 = documentData;
            Canvas canvas2 = canvas;
            drawCharacterFromFont(strCodePointToString, documentData2, canvas2, i11 + length, i12);
            canvas2.translate(this.fillPaint.measureText(strCodePointToString) + f11, 0.0f);
            length += strCodePointToString.length();
            documentData = documentData2;
            canvas = canvas2;
        }
    }

    private void drawGlyph(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void drawGlyphTextLine(String str, DocumentData documentData, Font font, Canvas canvas, float f11, float f12, float f13, int i11) {
        DocumentData documentData2;
        Canvas canvas2;
        float f14;
        int i12;
        int i13 = 0;
        while (i13 < str.length()) {
            FontCharacter fontCharacter = (FontCharacter) this.composition.m16686c().m5530e(FontCharacter.hashFor(str.charAt(i13), font.getFamily(), font.getStyle()));
            if (fontCharacter == null) {
                documentData2 = documentData;
                canvas2 = canvas;
                f14 = f12;
                i12 = i11;
            } else {
                documentData2 = documentData;
                canvas2 = canvas;
                f14 = f12;
                i12 = i11;
                drawCharacterAsGlyph(fontCharacter, f14, documentData2, canvas2, i13, i12);
                canvas2.translate((((float) fontCharacter.getWidth()) * f14 * AbstractC22418k.m71524e()) + f13, 0.0f);
            }
            i13++;
            f12 = f14;
            documentData = documentData2;
            canvas = canvas2;
            i11 = i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void drawTextWithFont(com.airbnb.lottie.model.DocumentData r18, com.airbnb.lottie.model.Font r19, android.graphics.Canvas r20, int r21) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.TextLayer.drawTextWithFont(com.airbnb.lottie.model.DocumentData, com.airbnb.lottie.model.Font, android.graphics.Canvas, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void drawTextWithGlyphs(com.airbnb.lottie.model.DocumentData r17, android.graphics.Matrix r18, com.airbnb.lottie.model.Font r19, android.graphics.Canvas r20, int r21) {
        /*
            r16 = this;
            r0 = r16
            r7 = r17
            q6.a r1 = r0.textSizeCallbackAnimation
            if (r1 == 0) goto L13
            java.lang.Object r1 = r1.mo65219h()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L15
        L13:
            float r1 = r7.size
        L15:
            r2 = 1120403456(0x42c80000, float:100.0)
            float r4 = r1 / r2
            float r8 = p669v6.AbstractC22418k.m71526g(r18)
            java.lang.String r1 = r7.text
            java.util.List r9 = r0.getTextLines(r1)
            int r10 = r9.size()
            int r1 = r7.tracking
            float r1 = (float) r1
            r2 = 1092616192(0x41200000, float:10.0)
            float r1 = r1 / r2
            q6.a r2 = r0.trackingCallbackAnimation
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r2.mo65219h()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
        L3b:
            float r1 = r1 + r2
        L3c:
            r5 = r1
            goto L4d
        L3e:
            q6.a r2 = r0.trackingAnimation
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r2.mo65219h()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            goto L3b
        L4d:
            r11 = 0
            r1 = -1
            r12 = -1
            r13 = 0
        L51:
            if (r13 >= r10) goto Lb0
            java.lang.Object r1 = r9.get(r13)
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r2 = r7.boxSize
            if (r2 != 0) goto L5f
            r2 = 0
            goto L61
        L5f:
            float r2 = r2.x
        L61:
            r6 = 1
            r3 = r19
            java.util.List r14 = r0.splitGlyphTextIntoLines(r1, r2, r3, r4, r5, r6)
            r15 = 0
        L69:
            int r1 = r14.size()
            if (r15 >= r1) goto La6
            java.lang.Object r1 = r14.get(r15)
            com.airbnb.lottie.model.layer.TextLayer$TextSubLine r1 = (com.airbnb.lottie.model.layer.TextLayer.TextSubLine) r1
            int r12 = r12 + 1
            r20.save()
            float r2 = com.airbnb.lottie.model.layer.TextLayer.TextSubLine.access$000(r1)
            r3 = r20
            boolean r2 = r0.offsetCanvas(r3, r7, r12, r2)
            if (r2 == 0) goto L98
            java.lang.String r1 = com.airbnb.lottie.model.layer.TextLayer.TextSubLine.access$100(r1)
            r6 = r4
            r2 = r7
            r4 = r3
            r7 = r5
            r5 = r8
            r3 = r19
            r8 = r21
            r0.drawGlyphTextLine(r1, r2, r3, r4, r5, r6, r7, r8)
            r4 = r6
            goto L9a
        L98:
            r7 = r5
            r5 = r8
        L9a:
            r20.restore()
            int r15 = r15 + 1
            r0 = r16
            r8 = r5
            r5 = r7
            r7 = r17
            goto L69
        La6:
            r7 = r5
            r5 = r8
            int r13 = r13 + 1
            r0 = r16
            r5 = r7
            r7 = r17
            goto L51
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.TextLayer.drawTextWithGlyphs(com.airbnb.lottie.model.DocumentData, android.graphics.Matrix, com.airbnb.lottie.model.Font, android.graphics.Canvas, int):void");
    }

    private TextSubLine ensureEnoughSubLines(int i11) {
        for (int size = this.textSubLines.size(); size < i11; size++) {
            this.textSubLines.add(new TextSubLine());
        }
        return this.textSubLines.get(i11 - 1);
    }

    private List<C20069d> getContentsForCharacter(FontCharacter fontCharacter) {
        if (this.contentsForCharacter.containsKey(fontCharacter)) {
            return this.contentsForCharacter.get(fontCharacter);
        }
        List<ShapeGroup> shapes = fontCharacter.getShapes();
        int size = shapes.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C20069d(this.lottieDrawable, this, shapes.get(i11), this.composition));
        }
        this.contentsForCharacter.put(fontCharacter, arrayList);
        return arrayList;
    }

    private List<String> getTextLines(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @Nullable
    private Typeface getTypeface(Font font) {
        Typeface typeface;
        AbstractC20371a abstractC20371a = this.typefaceCallbackAnimation;
        if (abstractC20371a != null && (typeface = (Typeface) abstractC20371a.mo65219h()) != null) {
            return typeface;
        }
        Typeface typefaceM16638G = this.lottieDrawable.m16638G(font);
        return typefaceM16638G != null ? typefaceM16638G : font.getTypeface();
    }

    private boolean isIndexInRangeSelection(int i11) {
        int length = ((DocumentData) this.textAnimation.mo65219h()).text.length();
        AbstractC20371a abstractC20371a = this.textRangeStartAnimation;
        if (abstractC20371a == null || this.textRangeEndAnimation == null) {
            return true;
        }
        int iMin = Math.min(((Integer) abstractC20371a.mo65219h()).intValue(), ((Integer) this.textRangeEndAnimation.mo65219h()).intValue());
        int iMax = Math.max(((Integer) this.textRangeStartAnimation.mo65219h()).intValue(), ((Integer) this.textRangeEndAnimation.mo65219h()).intValue());
        AbstractC20371a abstractC20371a2 = this.textRangeOffsetAnimation;
        if (abstractC20371a2 != null) {
            int iIntValue = ((Integer) abstractC20371a2.mo65219h()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.textRangeUnits == TextRangeUnits.INDEX) {
            return i11 >= iMin && i11 < iMax;
        }
        float f11 = (i11 / length) * 100.0f;
        return f11 >= ((float) iMin) && f11 < ((float) iMax);
    }

    private boolean isModifier(int i11) {
        return Character.getType(i11) == 16 || Character.getType(i11) == 27 || Character.getType(i11) == 6 || Character.getType(i11) == 28 || Character.getType(i11) == 8 || Character.getType(i11) == 19;
    }

    private boolean offsetCanvas(Canvas canvas, DocumentData documentData, int i11, float f11) {
        PointF pointF = documentData.boxPosition;
        PointF pointF2 = documentData.boxSize;
        float fM71524e = AbstractC22418k.m71524e();
        float f12 = (i11 * documentData.lineHeight * fM71524e) + (pointF == null ? 0.0f : (documentData.lineHeight * fM71524e) + pointF.y);
        if (this.lottieDrawable.getClipTextToBoundingBox() && pointF2 != null && pointF != null && f12 >= pointF.y + pointF2.y + documentData.size) {
            return false;
        }
        float f13 = pointF == null ? 0.0f : pointF.x;
        float f14 = pointF2 != null ? pointF2.x : 0.0f;
        int i12 = C39973.$SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[documentData.justification.ordinal()];
        if (i12 == 1) {
            canvas.translate(f13, f12);
        } else if (i12 == 2) {
            canvas.translate((f13 + f14) - f11, f12);
        } else if (i12 == 3) {
            canvas.translate((f13 + (f14 / 2.0f)) - (f11 / 2.0f), f12);
        }
        return true;
    }

    private List<TextSubLine> splitGlyphTextIntoLines(String str, float f11, Font font, float f12, float f13, boolean z11) {
        float fMeasureText;
        float f14 = 0.0f;
        int i11 = 0;
        int i12 = 0;
        boolean z12 = false;
        float f15 = 0.0f;
        int i13 = 0;
        float f16 = 0.0f;
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (z11) {
                FontCharacter fontCharacter = (FontCharacter) this.composition.m16686c().m5530e(FontCharacter.hashFor(cCharAt, font.getFamily(), font.getStyle()));
                if (fontCharacter != null) {
                    fMeasureText = ((float) fontCharacter.getWidth()) * f12 * AbstractC22418k.m71524e();
                }
            } else {
                fMeasureText = this.fillPaint.measureText(str.substring(i14, i14 + 1));
            }
            float f17 = fMeasureText + f13;
            if (cCharAt == ' ') {
                z12 = true;
                f16 = f17;
            } else if (z12) {
                i13 = i14;
                f15 = f17;
                z12 = false;
            } else {
                f15 += f17;
            }
            f14 += f17;
            if (f11 > 0.0f && f14 >= f11 && cCharAt != ' ') {
                i11++;
                TextSubLine textSubLineEnsureEnoughSubLines = ensureEnoughSubLines(i11);
                if (i13 == i12) {
                    textSubLineEnsureEnoughSubLines.set(str.substring(i12, i14).trim(), (f14 - f17) - ((r9.length() - r7.length()) * f16));
                    i12 = i14;
                    i13 = i12;
                    f14 = f17;
                    f15 = f14;
                } else {
                    textSubLineEnsureEnoughSubLines.set(str.substring(i12, i13 - 1).trim(), ((f14 - f15) - ((r7.length() - r13.length()) * f16)) - f16);
                    f14 = f15;
                    i12 = i13;
                }
            }
        }
        if (f14 > 0.0f) {
            i11++;
            ensureEnoughSubLines(i11).set(str.substring(i12), f14);
        }
        return this.textSubLines.subList(0, i11);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t11, @Nullable C22681c c22681c) {
        super.addValueCallback(t11, c22681c);
        if (t11 == InterfaceC3992m0.f13492a) {
            AbstractC20371a abstractC20371a = this.colorCallbackAnimation;
            if (abstractC20371a != null) {
                removeAnimation(abstractC20371a);
            }
            if (c22681c == null) {
                this.colorCallbackAnimation = null;
                return;
            }
            C20387q c20387q = new C20387q(c22681c);
            this.colorCallbackAnimation = c20387q;
            c20387q.m65212a(this);
            addAnimation(this.colorCallbackAnimation);
            return;
        }
        if (t11 == InterfaceC3992m0.f13493b) {
            AbstractC20371a abstractC20371a2 = this.strokeColorCallbackAnimation;
            if (abstractC20371a2 != null) {
                removeAnimation(abstractC20371a2);
            }
            if (c22681c == null) {
                this.strokeColorCallbackAnimation = null;
                return;
            }
            C20387q c20387q2 = new C20387q(c22681c);
            this.strokeColorCallbackAnimation = c20387q2;
            c20387q2.m65212a(this);
            addAnimation(this.strokeColorCallbackAnimation);
            return;
        }
        if (t11 == InterfaceC3992m0.f13510s) {
            AbstractC20371a abstractC20371a3 = this.strokeWidthCallbackAnimation;
            if (abstractC20371a3 != null) {
                removeAnimation(abstractC20371a3);
            }
            if (c22681c == null) {
                this.strokeWidthCallbackAnimation = null;
                return;
            }
            C20387q c20387q3 = new C20387q(c22681c);
            this.strokeWidthCallbackAnimation = c20387q3;
            c20387q3.m65212a(this);
            addAnimation(this.strokeWidthCallbackAnimation);
            return;
        }
        if (t11 == InterfaceC3992m0.f13511t) {
            AbstractC20371a abstractC20371a4 = this.trackingCallbackAnimation;
            if (abstractC20371a4 != null) {
                removeAnimation(abstractC20371a4);
            }
            if (c22681c == null) {
                this.trackingCallbackAnimation = null;
                return;
            }
            C20387q c20387q4 = new C20387q(c22681c);
            this.trackingCallbackAnimation = c20387q4;
            c20387q4.m65212a(this);
            addAnimation(this.trackingCallbackAnimation);
            return;
        }
        if (t11 == InterfaceC3992m0.f13481F) {
            AbstractC20371a abstractC20371a5 = this.textSizeCallbackAnimation;
            if (abstractC20371a5 != null) {
                removeAnimation(abstractC20371a5);
            }
            if (c22681c == null) {
                this.textSizeCallbackAnimation = null;
                return;
            }
            C20387q c20387q5 = new C20387q(c22681c);
            this.textSizeCallbackAnimation = c20387q5;
            c20387q5.m65212a(this);
            addAnimation(this.textSizeCallbackAnimation);
            return;
        }
        if (t11 != InterfaceC3992m0.f13488M) {
            if (t11 == InterfaceC3992m0.f13490O) {
                this.textAnimation.m65267s(c22681c);
                return;
            }
            return;
        }
        AbstractC20371a abstractC20371a6 = this.typefaceCallbackAnimation;
        if (abstractC20371a6 != null) {
            removeAnimation(abstractC20371a6);
        }
        if (c22681c == null) {
            this.typefaceCallbackAnimation = null;
            return;
        }
        C20387q c20387q6 = new C20387q(c22681c);
        this.typefaceCallbackAnimation = c20387q6;
        c20387q6.m65212a(this);
        addAnimation(this.typefaceCallbackAnimation);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void drawLayer(Canvas canvas, Matrix matrix, int i11, @Nullable C4025a c4025a) {
        Canvas canvas2;
        DocumentData documentData = (DocumentData) this.textAnimation.mo65219h();
        Font font = (Font) this.composition.m16690g().get(documentData.fontName);
        if (font == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        configurePaint(documentData, i11, 0);
        if (this.lottieDrawable.m16655X()) {
            canvas2 = canvas;
            drawTextWithGlyphs(documentData, matrix, font, canvas2, i11);
        } else {
            canvas2 = canvas;
            drawTextWithFont(documentData, font, canvas2, i11);
        }
        canvas2.restore();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, p486p6.InterfaceC20070e
    public void getBounds(RectF rectF, Matrix matrix, boolean z11) {
        super.getBounds(rectF, matrix, z11);
        rectF.set(0.0f, 0.0f, this.composition.m16685b().width(), this.composition.m16685b().height());
    }
}
