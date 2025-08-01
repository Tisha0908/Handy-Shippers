package com.example.handyshipping;

import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class Location extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap map;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        map = googleMap;

        // Add a marker in Surat and move the camera
        LatLng surat = new LatLng(21.1702, 72.8311); // Coordinates for Surat, India
        map.addMarker(new MarkerOptions().position(surat).title("Marker in Surat"));
        map.moveCamera(CameraUpdateFactory.newLatLng(surat));

        // Create a circle centered at Sydney with a radius of 8500 meters
        CircleOptions circleOptions = new CircleOptions()
                .center(surat)
                .radius(8500)
                .fillColor(Color.argb(70, 0, 0, 255)) // blue with transparency
                .strokeColor(Color.RED)
                .strokeWidth(4);
        map.addCircle(circleOptions);
        map.setMapType(GoogleMap.MAP_TYPE_HYBRID);
    }
}
