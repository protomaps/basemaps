package com.protomaps.basemap.layers;

import static com.onthegomap.planetiler.TestUtils.*;

import com.onthegomap.planetiler.reader.SimpleFeature;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class WaterTest extends LayerTest {
  @Test
  void preparedOsm() {
    assertFeatures(15,
      List.of(Map.of("_id", 1L, "kind", "ocean")),
      process(SimpleFeature.create(
        newPolygon(0, 0, 0, 1, 1, 1, 0, 0),
        new HashMap<>(Map.of()),
        "osm_water",
        null,
        1
      )));
  }

  @Test
  void simple() {
    assertFeatures(15,
      List.of(Map.of("kind", "swimming_pool")),
      process(SimpleFeature.create(
        newPolygon(0, 0, 0, 1, 1, 1, 0, 0),
        new HashMap<>(Map.of("leisure", "swimming_pool")),
        "osm",
        null,
        0
      )));
  }

  @Test
  void kindFountain() {
    assertFeatures(15,
      List.of(Map.of("kind", "fountain")),
      process(SimpleFeature.create(
        newPolygon(0, 0, 0, 1, 1, 1, 0, 0),
        new HashMap<>(Map.of("amenity", "fountain")),
        "osm",
        null,
        0
      )));
  }

  @Test
  void intermittentPolygon() {
    var feature = SimpleFeature.create(
      newPolygon(0, 0, 0, 1, 1, 1, 0, 0),
      new HashMap<>(Map.of("natural", "water", "water", "canal", "intermittent", "yes")),
      "osm",
      null,
      0
    );
    assertFeatures(14,
      List.of(Map.of("kind", "water", "intermittent", true)),
      process(feature));
    assertFeatures(13,
      List.of(Map.of("kind", "water", "intermittent", "<null>")),
      process(feature));
  }

  @Test
  void permanentPolygonHasNoIntermittent() {
    assertFeatures(14,
      List.of(Map.of("kind", "water", "intermittent", "<null>")),
      process(SimpleFeature.create(
        newPolygon(0, 0, 0, 1, 1, 1, 0, 0),
        new HashMap<>(Map.of("natural", "water", "water", "canal", "intermittent", "no")),
        "osm",
        null,
        0
      )));
  }

  @Test
  void kindRiver() {
    assertFeatures(9,
      List.of(Map.of("kind", "river")),
      process(SimpleFeature.create(
        newLineString(0, 0, 1, 1),
        new HashMap<>(Map.of(
          "waterway", "river"
        )),
        "osm",
        null,
        0
      )));
  }

  @Test
  void kindDam() {
    assertFeatures(15,
      List.of(),
      process(SimpleFeature.create(
        newLineString(0, 0, 1, 1),
        new HashMap<>(Map.of(
          "waterway", "dam"
        )),
        "osm",
        null,
        0
      )));
  }

  @Test
  void oceanLabel() {
    assertFeatures(12,
      List.of(Map.of("kind", "ocean")),
      process(SimpleFeature.create(
        newPoint(1, 1),
        new HashMap<>(Map.of("place", "ocean",
          "name", "a"
        )),
        "osm",
        null,
        0
      )));
  }
}


class WaterOvertureTest extends LayerTest {
  @Test
  void test_nonPolygon() {
    assertFeatures(15,
      List.of(),
      process(SimpleFeature.create(
        newLineString(0, 0, 144, 0),
        new HashMap<>(Map.of("type", "water", "subtype", "ocean")),
        "pm:overture",
        null,
        1
      )));
  }

  @Test
  void test_ocean() {
    assertFeatures(15,
      List.of(Map.of("kind", "ocean")),
      process(SimpleFeature.create(
        newPolygon(0, 0, 0, 1, 1, 1, 0, 0),
        new HashMap<>(Map.of("type", "water", "subtype", "ocean")),
        "pm:overture",
        null,
        1
      )));
  }
}
