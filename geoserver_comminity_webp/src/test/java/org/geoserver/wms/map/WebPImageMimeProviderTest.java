/*
 * Copyright (C) 2026 Open Source Geospatial Foundation. All rights reserved.
 * This code is licensed under the GPL 2.0 license, available at the root
 * application directory.
 */
package org.geoserver.wms.map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.geowebcache.mime.ImageMime;
import org.geowebcache.mime.MimeType;
import org.junit.Test;

public class WebPImageMimeProviderTest {

    @Test
    public void mimeTypeAndExtensionResolveThroughServiceLoader() throws Exception {
        MimeType byFormat = MimeType.createFromFormat("image/webp");
        MimeType byExtension = MimeType.createFromExtension("webp");

        assertTrue(byFormat instanceof ImageMime);
        assertEquals("image/webp", byFormat.getMimeType());
        assertEquals("webp", byFormat.getFileExtension());
        assertEquals(byFormat, byExtension);
        assertTrue(((ImageMime) byFormat).supportsAlphaChannel());
        assertTrue(((ImageMime) byFormat).supportsAlphaBit());
        assertTrue(byFormat.supportsTiling());
    }
}
