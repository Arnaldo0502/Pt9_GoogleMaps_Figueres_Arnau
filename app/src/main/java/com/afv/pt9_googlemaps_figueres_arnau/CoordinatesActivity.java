package com.afv.pt9_googlemaps_figueres_arnau;

import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class CoordinatesActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coordinates);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        findViewById(R.id.fab_coordinates).setOnClickListener(v -> showCoordinatesDialog());
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
    }

    private void showCoordinatesDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Introdueix Coordenades");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 10);

        final EditText inputLat = new EditText(this);
        inputLat.setHint("Latitud (ex: 41.3851)");
        inputLat.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
        layout.addView(inputLat);

        final EditText inputLng = new EditText(this);
        inputLng.setHint("Longitud (ex: 2.1734)");
        inputLng.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
        layout.addView(inputLng);

        builder.setView(layout);

        builder.setPositiveButton("Anar-hi", (dialog, which) -> {
            String latStr = inputLat.getText().toString();
            String lngStr = inputLng.getText().toString();

            if (!latStr.isEmpty() && !lngStr.isEmpty()) {
                try {
                    double lat = Double.parseDouble(latStr);
                    double lng = Double.parseDouble(lngStr);
                    LatLng pos = new LatLng(lat, lng);
                    mMap.clear();
                    mMap.addMarker(new MarkerOptions().position(pos).title("Ubicació manual"));
                    mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(pos, 15));
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Format incorrecte", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Camps buits", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel·lar", (dialog, which) -> dialog.cancel());

        builder.show();
    }
}