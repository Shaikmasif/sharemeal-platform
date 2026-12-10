package com.sharemeal.registration_service.util;


import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.stereotype.Component;

@Component
public class SpatialPointFactory {

    private static final int WGS84_SRID = 4326;
    private GeometryFactory geometryFactory;

    public SpatialPointFactory(){
        this.geometryFactory = new GeometryFactory(new PrecisionModel(), WGS84_SRID);
    }

    public Point createPoint(double latitude, double longitude){
        return geometryFactory.createPoint(new Coordinate(longitude, latitude));
    }
}
