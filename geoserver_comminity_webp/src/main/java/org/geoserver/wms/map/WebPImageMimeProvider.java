/*
 * Copyright (C) 2026 Open Source Geospatial Foundation. All rights reserved.
 * This code is licensed under the GPL 2.0 license, available at the root
 * application directory.
 */
package org.geoserver.wms.map;

import java.util.Locale;
import org.geowebcache.mime.ImageMime;
import org.geowebcache.mime.ImageMimeProvider;

/** GWC image format provider for WebP, contributed by the GeoServer WebP extension. */
public final class WebPImageMimeProvider implements ImageMimeProvider {

    private static final ImageMime WEBP = new WebPImageMime();

    @Override
    public ImageMime createFromFormat(String format) {
        if (format == null) {
            return null;
        }
        String normalized = format.toLowerCase(Locale.ROOT);
        return "image/webp".equals(normalized) || normalized.startsWith("image/webp;") ? WEBP : null;
    }

    @Override
    public ImageMime createFromExtension(String extension) {
        return extension != null && "webp".equalsIgnoreCase(extension) ? WEBP : null;
    }

    private static final class WebPImageMime extends ImageMime {

        private WebPImageMime() {
            super("image/webp", "webp", "webp", "image/webp", true, true, true);
        }
    }
}
