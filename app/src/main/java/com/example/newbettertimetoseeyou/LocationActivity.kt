package com.example.newbettertimetoseeyou

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import android.os.PersistableBundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.getSystemService

class LocationActivity : AppCompatActivity(), LocationListener{

    private lateinit var tvLatLon: TextView
    private lateinit var tvStatus: TextView
    private lateinit var locationManager: LocationManager

    private val LOCATION_REQUEST_CODE = 1001

    //ONCREATE
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location)

        tvLatLon = findViewById(R.id.tvLatLon)
        tvStatus = findViewById(R.id.tvStatus)

        //inicializamos el servicio del localizacion
        locationManager = getSystemService(LOCATION_SERVICE) as LocationManager

        //Comprobamos permisos y empezamos
        checkPermissionAndStart()
    }

    //CHECKPERMISSIONANDSTART
    private fun checkPermissionAndStart(){
        val hasPermission = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION //AndroidManifest안에 있음
        ) == PackageManager.PERMISSION_GRANTED

        if(!hasPermission){
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_REQUEST_CODE
            )
        }else{
            startLocationUpdate()
        }
    }
    //STARTLOCATION()
    @Suppress("MissingPermission") //“이 함수는 권한이 이미 보장된 상태에서만 호출된다”, 권한이 필요한 함수 위에 붙임
    private fun startLocationUpdate(){
        tvStatus.text = "Esperando localización ... "
        locationManager.requestLocationUpdates( //위치 추적 시작 버튼
            LocationManager.GPS_PROVIDER,
            2000L,
            0f,
            this
        )
    }

    //Método que se ejecuta cada vez que el GPS recibe nueva
    override fun onLocationChanged(location: Location) {
        var lat = location.latitude
        var lon = location.longitude

        tvLatLon.text = "Latitud: $lat\nLongitude: ${lon}"
        tvStatus.text = "Localización recibida"

        Toast.makeText(this, "Localización recibida", Toast.LENGTH_SHORT).show() //짧은 알림 메시지(Toast)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,//<out String?>에서?표 제거
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if(requestCode == LOCATION_REQUEST_CODE &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
            ){
            startLocationUpdate()
        }else{
            tvStatus.text = "Permisos de localización DENEGADO"
            Toast.makeText(this, "Permisos de localización DENEGADO", Toast.LENGTH_SHORT).show()
        }
    }

    //-----------------------------------------------
    //Cuando la Activity se destruye, paramos el GPS
    //-----------------------------------------------
    override fun onDestroy() {
        super.onDestroy()
        locationManager.removeUpdates(this)
    }
}