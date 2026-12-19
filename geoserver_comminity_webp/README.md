# WebP WMS image output format extension

This module adds [WebP](https://developers.google.com/speed/webp) as WMS image output format.

Because native libraries are used, not all platforms are supported. The plugin is based on [Java ImageIO WebP support](https://github.com/usefulness/webp-imageio), here you can find further information.

When used with a GeoServer build whose GeoWebCache core includes the MIME provider API, this plugin also registers WebP as a GWC image format and contributes it to the cache-format selection. The advertised format list is static: remote WMS backends may not support WebP, so verify their capabilities before enabling WebP caching for those layers.

The plugin depends on the GeoServer-managed `gwc.version`; keep it aligned with the GWC core deployed by GeoServer. WebP caching of unmodified backend responses does not require GWC image re-encoding. Image fusion or other operations that decode and re-encode tiles require a compatible WebP ImageIO reader and writer.
