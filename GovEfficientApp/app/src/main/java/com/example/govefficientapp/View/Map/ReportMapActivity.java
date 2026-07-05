package com.example.govefficientapp.View.Map;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.R;

import org.maplibre.android.MapLibre;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.MapView;
import org.maplibre.android.maps.OnMapReadyCallback;
import org.maplibre.android.maps.Style;
import org.maplibre.android.style.layers.Property;
import org.maplibre.android.style.layers.SymbolLayer;
import org.maplibre.android.style.sources.GeoJsonSource;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Point;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.maplibre.android.style.expressions.Expression.exponential;
import static org.maplibre.android.style.layers.PropertyFactory.iconAllowOverlap;
import static org.maplibre.android.style.layers.PropertyFactory.iconAnchor;
import static org.maplibre.android.style.layers.PropertyFactory.iconImage;
import static org.maplibre.android.style.layers.PropertyFactory.iconSize;



/**
 * Activity that displays maintenance reports as markers on a MapLibre map.
 * @author Ruimin Ba
 */
public class ReportMapActivity extends AppCompatActivity {
    private MapView mapView;
    private static final String SOURCE_ID = "report-source";
    private static final String LAYER_ID  = "report-layer";


    private static final String ROAD = "road-damage-icon";
    private static final String FACILITY = "facility-damage-icon";
    private static final String LIGHT = "light-issue-icon";
    private static final String WATER = "water-issue-icon";
    private static final String OTHER = "other-icon";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Initialize MapLibre SDK
        MapLibre.getInstance(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_map);

        // Step 1: Copy MBTiles file to internal storage and obtain its path
        String mbPath = copyAssetToFiles(this, "canberra.mbtiles");

        // Step 2: Load style template from assets and replace placeholders
        String styleJson = loadAssetAsString("style.json").replace("__FILE_URI__", "file://" + mbPath)
                .replace("\"sprite\": \"sprite\"", "\"sprite\": \"asset://sprite\"")
                .replace("\"glyphs\": \"fonts/",   "\"glyphs\": \"asset://fonts/");


        // Step 3: Write runtime style JSON to a local file
        File styleFile = new File(getFilesDir(), "style.runtime.json");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            try (FileWriter aaa = new FileWriter(styleFile, StandardCharsets.UTF_8)) {
                aaa.write(styleJson);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        mapView = findViewById(R.id.mapView);
        mapView.onCreate(savedInstanceState);

        // Step 4: Load style, then add business layers
        mapView.getMapAsync(new OnMapReadyCallback() {
            @Override public void onMapReady(@NonNull MapLibreMap map) {
                map.setStyle(new Style.Builder().fromUri("file://" + styleFile.getAbsolutePath()),
                        new Style.OnStyleLoaded() {
                            @Override public void onStyleLoaded(@NonNull Style style) {
                                map.getUiSettings().setRotateGesturesEnabled(false);

                                // Restrict camera bounds to Canberra area
                                LatLngBounds canberraBounds = new LatLngBounds.Builder().include(new LatLng(-35.4, 149.0))
                                        .include(new LatLng(-35.1, 149.3)).build();

                                map.setLatLngBoundsForCameraTarget(canberraBounds);
                                map.setCameraPosition(new CameraPosition.Builder().target(new LatLng(-35.28, 149.13)).zoom(12.5).build());
                                // Load and scale custom icons for different issue types
                                Bitmap road = BitmapFactory.decodeResource(getResources(), R.drawable.road);
                                Bitmap facility = BitmapFactory.decodeResource(getResources(), R.drawable.facility);
                                Bitmap light = BitmapFactory.decodeResource(getResources(), R.drawable.light);
                                Bitmap water = BitmapFactory.decodeResource(getResources(), R.drawable.water);
                                Bitmap other = BitmapFactory.decodeResource(getResources(), R.drawable.other);

                                style.addImage(ROAD, Bitmap.createScaledBitmap(road, road.getWidth() / 4, road.getHeight() / 4, true));
                                style.addImage(FACILITY, Bitmap.createScaledBitmap(facility, facility.getWidth() / 4, facility.getHeight() / 4, true));
                                style.addImage(LIGHT, Bitmap.createScaledBitmap(light, light.getWidth() / 4, light.getHeight() / 4, true));
                                style.addImage(WATER, Bitmap.createScaledBitmap(water, water.getWidth() / 4, water.getHeight() / 4, true));
                                style.addImage(OTHER, Bitmap.createScaledBitmap(other, other.getWidth() / 4, other.getHeight() / 4, true));

                                // Generate GeoJSON from reports and add as source
                                FeatureCollection fc = generateGeoJson();
                                style.addSource(new GeoJsonSource(SOURCE_ID, fc.toJson()));
                                style.addLayer(new SymbolLayer(LAYER_ID, SOURCE_ID)
                                        .withProperties(
                                                iconImage("{icon}"),  // use the 'icon' property from each Feature
                                                iconSize(0.001f),
                                                iconAnchor(Property.ICON_ANCHOR_BOTTOM),
                                                iconAllowOverlap(true))
                                );

                                // Adjust icon size dynamically based on zoom level
                                map.addOnCameraIdleListener(() -> {
                                    float zoom = (float) map.getCameraPosition().zoom;
                                    float size = 0.5f + (zoom - 10) / 20.0f; // zoom 10 -> 0.5, zoom 15 -> 1.0
                                    map.getStyle(s -> {
                                        SymbolLayer layer = (SymbolLayer) s.getLayer(LAYER_ID);
                                        if (layer != null) {
                                            layer.setProperties(iconSize(size));
                                        }
                                    });
                                });

                            }
                        });
            }
        });


        Button bbb = findViewById(R.id.show);
        findViewById(R.id.show).bringToFront();
        bbb.setOnClickListener(v -> {
            Intent intent = new Intent(ReportMapActivity.this, ReportStatisticsActivity.class);
            startActivity(intent);
        });


    }


    /**
     * Copies an asset file to the app’s internal storage and returns its absolute path.
     */
    private String copyAssetToFiles(Context ctx, String name) {
        File out = new File(ctx.getFilesDir(), name);
        if (!out.exists()) {
            try (InputStream is = ctx.getAssets().open(name);
                 FileOutputStream f = new FileOutputStream(out)) {
                byte[] buf = new byte[4096];
                int len;
                while ((len = is.read(buf)) > 0) f.write(buf, 0, len);
            } catch (Exception e) { e.printStackTrace(); }
        }
        return out.getAbsolutePath();
    }

    /**
     * Loads a text asset from the assets folder as a String.
     */
    private String loadAssetAsString(String name) {
        try (InputStream input = getAssets().open(name)) {
            byte[] buf = new byte[input.available()];
            input.read(buf);
            return new String(buf, StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }


    /**
     * Converts application reports into a GeoJSON FeatureCollection.
     */
    private FeatureCollection generateGeoJson() {
        List<Feature> fs = new ArrayList<>();
        for (MaintenanceReport r : AppFacade.getInstance(this).gerAllOngoingReport()) {
            String iconId;
            switch (r.getIssueType()) {
                case ROAD_DAMAGE:
                    iconId = ROAD;
                    break;
                case FACILITY_DAMAGE:
                    iconId = FACILITY;
                    break;
                case LIGHTS_ISSUE:
                    iconId = LIGHT;
                    break;
                case WATER_ISSUE:
                    iconId = WATER;
                    break;
                default:
                    iconId = OTHER;
                    break;
            }

            Feature feature = Feature.fromGeometry(Point.fromLngLat(r.getLongitude(), r.getLatitude()));
            feature.addStringProperty("icon", iconId);
            fs.add(feature);
        }
        return FeatureCollection.fromFeatures(fs);
    }


    // Sync MapView lifecycle with activity lifecycle
    @Override protected void onStart()               { super.onStart(); mapView.onStart(); }
    @Override protected void onResume()              { super.onResume(); mapView.onResume(); }
    @Override protected void onPause()               { mapView.onPause();  super.onPause(); }
    @Override protected void onStop()                { mapView.onStop();   super.onStop(); }
    @Override public    void onLowMemory()           { mapView.onLowMemory(); super.onLowMemory(); }
    @Override protected void onDestroy()             { mapView.onDestroy(); super.onDestroy(); }
    @Override protected void onSaveInstanceState(@NonNull Bundle out) {
        super.onSaveInstanceState(out);
        mapView.onSaveInstanceState(out);
    }

    private final List<MaintenanceReport> currentReports = new ArrayList<>();

    /**
     * Displays a list of maintenance reports on the map.
     */
    public void displayReportsOnMap(List<MaintenanceReport> reports) {
        if (mapView == null) return;
        currentReports.clear();
        currentReports.addAll(reports);

        mapView.getMapAsync(map -> {
            map.getStyle(style -> {
                GeoJsonSource source = style.getSourceAs(SOURCE_ID); // Get the GeoJson source from the map style
                if (source != null) {
                    List<Feature> features = new ArrayList<>();
                    for (MaintenanceReport report : reports) {
                        // Determine which icon to use based on the report issue type
                        String iconId;
                        switch (report.getIssueType()) {
                            case ROAD_DAMAGE:
                                iconId = ROAD;
                                break;
                            case FACILITY_DAMAGE:
                                iconId = FACILITY;
                                break;
                            case LIGHTS_ISSUE:
                                iconId = LIGHT;
                                break;
                            case WATER_ISSUE:
                                iconId = WATER;
                                break;
                            default:
                                iconId = OTHER;
                                break;
                        }
                        // Create a map feature (point) using the report's longitude and latitude
                        Feature f = Feature.fromGeometry(
                                Point.fromLngLat(report.getLongitude(), report.getLatitude())
                        );
                        // Add the icon type as a property to the feature so it can be styled by the map
                        f.addStringProperty("icon", iconId);
                        features.add(f);
                    }

                    FeatureCollection fc = FeatureCollection.fromFeatures(features);
                    // Update the GeoJson source with the new features to display on the map
                    source.setGeoJson(fc.toJson());
                }
            });
        });
    }




    /**
     * Deletes specified reports from the map display.
     */
    public void deleteReportsOnMap(List<MaintenanceReport> toDelete) {
        if (mapView == null) return;

        List<MaintenanceReport> updated = new ArrayList<>(currentReports);// Copy current reports list


        // Remove reports that match any in the toDelete list based on close lat/lng
        updated.removeIf(report ->
                toDelete.stream().anyMatch(target ->
                        Math.abs(report.getLatitude() - target.getLatitude()) < 0.00001 &&
                                Math.abs(report.getLongitude() - target.getLongitude()) < 0.00001
                )
        );

        currentReports.clear();
        currentReports.addAll(updated);

        mapView.getMapAsync(map -> {
            map.getStyle(style -> {
                GeoJsonSource source = style.getSourceAs(SOURCE_ID);// Get the GeoJson source from the map style
                if (source != null) {
                    List<Feature> features = new ArrayList<>();
                    for (MaintenanceReport report : updated) {
                        String iconId;
                        switch (report.getIssueType()) {
                            case ROAD_DAMAGE:
                                iconId = ROAD;
                                break;
                            case FACILITY_DAMAGE:
                                iconId = FACILITY;
                                break;
                            case LIGHTS_ISSUE:
                                iconId = LIGHT;
                                break;
                            case WATER_ISSUE:
                                iconId = WATER;
                                break;
                            default:
                                iconId = OTHER;
                                break;
                        }
                        // Create a map feature (point) using the report's longitude and latitude
                        Feature f = Feature.fromGeometry(
                                Point.fromLngLat(report.getLongitude(), report.getLatitude())
                        );
                        // Add the icon type as a property to the feature so it can be styled by the map
                        f.addStringProperty("icon", iconId);
                        features.add(f);
                    }

                    FeatureCollection fc = FeatureCollection.fromFeatures(features);
                    source.setGeoJson(fc.toJson());
                }
            });
        });
    }


}
