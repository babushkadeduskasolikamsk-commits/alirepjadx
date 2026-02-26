package com.google.android.play.core.splitinstall.internal;

import android.content.res.AssetManager;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import s20.C21386b;

/* renamed from: com.google.android.play.core.splitinstall.internal.h */
/* loaded from: classes.dex */
public final class C11180h {

    /* renamed from: a */
    public final C21386b f34877a;

    /* renamed from: b */
    public XmlPullParser f34878b;

    public C11180h(C21386b c21386b) {
        this.f34877a = c21386b;
    }

    /* renamed from: a */
    public final long m40468a() throws XmlPullParserException, IOException, NumberFormatException {
        if (this.f34878b == null) {
            throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
        }
        while (true) {
            int next = this.f34878b.next();
            if (next != 2) {
                if (next == 1) {
                    break;
                }
            } else if (this.f34878b.getName().equals("manifest")) {
                String attributeValue = this.f34878b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
                String attributeValue2 = this.f34878b.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
                if (attributeValue == null) {
                    throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
                }
                try {
                    int i11 = Integer.parseInt(attributeValue);
                    if (attributeValue2 == null) {
                        return i11;
                    }
                    try {
                        return (Integer.parseInt(attributeValue2) << 32) | (i11 & 4294967295L);
                    } catch (NumberFormatException e11) {
                        throw new XmlPullParserException(String.format("Couldn't parse versionCodeMajor to int: %s", e11.getMessage()));
                    }
                } catch (NumberFormatException e12) {
                    throw new XmlPullParserException(String.format("Couldn't parse versionCode to int: %s", e12.getMessage()));
                }
            }
        }
        throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
    }

    /* renamed from: b */
    public final void m40469b(AssetManager assetManager, File file) {
        this.f34878b = assetManager.openXmlResourceParser(C21386b.m68678c(assetManager, file), "AndroidManifest.xml");
    }
}
