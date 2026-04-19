package com.mypro.manager;

import java.io.File;
import java.io.FileInputStream;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

public class XmlManager {

	public static XmlPullParser getXmlParser(String fileName, String encode) {
		try {
			File file = new File(fileName + ".plist");
			if (!file.exists()) {
				System.err.println("XML file not found: " + file.getAbsolutePath());
				return null;
			}
			
			XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
			factory.setNamespaceAware(true);
			XmlPullParser xml = factory.newPullParser();
			xml.setInput(new FileInputStream(file), encode);
			return xml;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static String getValueByCurrentTag(XmlPullParser xml) {
		if (xml == null) {
			return null;
		}
		try {
			int eventType = xml.next();
			while (true) {
				if (eventType == XmlPullParser.TEXT) {
					return xml.getText().trim();
				} else if (eventType == XmlPullParser.END_DOCUMENT) {
					break;
				}
				eventType = xml.next();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static boolean gotoTagByTagName(XmlPullParser xml, String tagName) {
		if (xml == null || tagName == null) {
			return false;
		}
		try {
			int eventType = xml.next();
			String key = null;
			while (true) {
				if (eventType == XmlPullParser.START_TAG) {
					key = xml.getName();
					if (key != null && key.trim().equals(tagName)) {
						return true;
					}
				} else if (eventType == XmlPullParser.END_DOCUMENT) {
					return false;
				}
				eventType = xml.next();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}