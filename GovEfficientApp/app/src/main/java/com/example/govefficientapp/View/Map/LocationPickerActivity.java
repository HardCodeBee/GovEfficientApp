package com.example.govefficientapp.View.Map;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.govefficientapp.R;

import org.maplibre.android.MapLibre;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.maps.MapView;
import org.maplibre.android.maps.Style;
import org.maplibre.android.geometry.LatLng;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;

import org.maplibre.android.geometry.LatLngBounds;

/**
 * Activity allowing users to pick a geographic location using a MapLibre map.
 * The selected latitude and longitude are returned to the calling activity.
 * @author Ruimin Ba
 */
public class LocationPickerActivity extends AppCompatActivity {
    private MapView mapView;
    private EditText etLat, etLng;
    private double lat;
    private double longitude;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Initialize MapLibre SDK
        MapLibre.getInstance(this);

        setContentView(R.layout.activity_location_picker);
        mapView = findViewById(R.id.mapPickerView);
        etLat  = findViewById(R.id.etLatitude);
        etLng  = findViewById(R.id.etLongitude);

        // Copy MBTiles to internal storage and prepare style JSON
        String mbPath = copyAssetToFiles(this, "canberra.mbtiles");
        String styleJson = loadAssetAsString("style.json")
                .replace("__FILE_URI__", "file://" + mbPath)
                .replace("\"sprite\": \"sprite\"", "\"sprite\": \"asset://sprite\"")
                .replace("\"glyphs\": \"fonts/",   "\"glyphs\": \"asset://fonts/");
        File styleFile = new File(getFilesDir(), "style_picker.json");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            try (FileWriter fw = new FileWriter(styleFile, StandardCharsets.UTF_8)) {
                fw.write(styleJson);
            } catch (Exception e) { e.printStackTrace(); }
        }

        mapView.onCreate(savedInstanceState);
        mapView.getMapAsync(map -> map.setStyle(new Style.Builder()
                .fromUri("file://" + styleFile.getAbsolutePath()), style -> {

            // Define camera bounds around Canberra
            LatLngBounds aaa = new LatLngBounds.Builder()
                    .include(new LatLng(-35.4, 149.0))
                    .include(new LatLng(-35.1, 149.3))
                    .build();
            map.setLatLngBoundsForCameraTarget(aaa);

            // Set initial camera position to Canberra city center
            map.setCameraPosition(new CameraPosition.Builder()
                    .target(new LatLng(-35.2809, 149.1300))
                    .zoom(12.5)
                    .build());


            // After map is ready, listen for user tap to pick location
            map.addOnMapClickListener(point -> {
                lat = point.getLatitude();
                longitude = point.getLongitude();

                etLat.setText(String.format("%.6f", lat));
                etLng.setText(String.format("%.6f", longitude));

                android.util.Log.d("LocationPicker", "Picked location - Latitude: " + lat + ", Longitude: " + longitude);
                Toast.makeText(this,
                        "Picked: " + lat + ", " + longitude,
                        Toast.LENGTH_SHORT).show();

                //return data to detail
                new androidx.appcompat.app.AlertDialog.Builder(this)
                        .setTitle("Confirm Upload")
                        .setMessage("Do you want to report this location?")
                        .setPositiveButton("Yes", (dialog, which) -> {

                            Intent resultIntent = new Intent();
                            resultIntent.putExtra("picked_latitude_str", String.format("%.6f", lat));
                            resultIntent.putExtra("picked_longitude_str", String.format("%.6f", longitude));
                            setResult(RESULT_OK, resultIntent);
                            finish();
                        })
                        .setNegativeButton("No", (dialog, which) -> {
                            setResult(RESULT_CANCELED);
                            finish();
                        })
                        .show();

                return true;
            });

        }));
    }



    /**
     * Copy an asset file to internal storage and return its absolute path.
     */
    private String copyAssetToFiles(Context ctx, String assetName) {
        File out = new File(ctx.getFilesDir(), assetName);
        if (!out.exists()) {
            try (InputStream is = ctx.getAssets().open(assetName);
                 FileOutputStream os = new FileOutputStream(out)) {
                byte[] buf = new byte[4096];
                int len;
                while (( (len = is.read(buf)) ) > 0) os.write(buf, 0, len);
            } catch (Exception e) { e.printStackTrace(); }
        }
        return out.getAbsolutePath();
    }

    /**
     * Load a text asset from the assets folder as a String.
     */
    private String loadAssetAsString(String name) {
        try (InputStream is = getAssets().open(name)) {
            byte[] buf = new byte[is.available()];
            is.read(buf);
            return new String(buf, StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    // Synchronize MapView lifecycle with Activity lifecycle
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
}
