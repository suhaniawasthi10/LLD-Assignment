package com.example.map;

/**
 * A map marker. Holds only extrinsic state (lat, lng, label).
 * The intrinsic style is a shared Flyweight obtained from MarkerStyleFactory.
 */
public class MapMarker {

    private final double lat;
    private final double lng;
    private final String label;
    private final MarkerStyle style;   // shared Flyweight reference

    public MapMarker(double lat, double lng, String label, MarkerStyle style) {
        this.lat = lat;
        this.lng = lng;
        this.label = label;
        this.style = style;
    }

    public double getLat() { return lat; }
    public double getLng() { return lng; }
    public String getLabel() { return label; }
    public MarkerStyle getStyle() { return style; }
}
