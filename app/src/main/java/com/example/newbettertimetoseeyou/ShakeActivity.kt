package com.example.newbettertimetoseeyou

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.os.PersistableBundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.getSystemService
import kotlin.math.abs
import kotlin.math.sqrt

class ShakeActivity : AppCompatActivity(), SensorEventListener{
    private lateinit var tvShakeValue : TextView
    private lateinit var tvShakeLevel : TextView

    private lateinit var sensorManager: SensorManager
    private var accelerometer: Sensor? = null

    private var lastAcceleration = 0f
    private var currentAcceleration = 0f
    private var shakeIntensity = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shake)

        tvShakeValue = findViewById(R.id.tvShakeValue)
        tvShakeLevel = findViewById(R.id.tvShakeLevel)

        //가속도계 센서를 쓰기 위한 초기화 단계
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager //안드로이드 시스템에 👉 “센서 관리자 하나 주세요” 요청

        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) //가속도계 센서 가져오기

        currentAcceleration = SensorManager.GRAVITY_EARTH //가속도(흔들림) 계산을 시작하기 위한 초기값 설정 가속도계 흔들림 감지를 안정적으로 시작하기 위한
        lastAcceleration = SensorManager.GRAVITY_EARTH
    }

    override fun onSensorChanged(evento: SensorEvent) {
        if(evento.sensor.type == Sensor.TYPE_ACCELEROMETER){
            val x = evento.values[0]
            val y = evento.values[1]
            val z = evento.values[2]

            val acceleration = sqrt(x * x + y * y + z * z)

            lastAcceleration = currentAcceleration
            currentAcceleration = acceleration

            val delta = currentAcceleration - lastAcceleration
            shakeIntensity = abs(delta)

            tvShakeValue.text = String.format("%.2f", shakeIntensity)

            val levelText = when{
                shakeIntensity < 1f -> "Nivel: quieto"
                shakeIntensity < 2f -> "Nivel: suave"
                shakeIntensity < 4f -> "Nivel: medio"
                else -> "Nivel: depravado"
            }

            tvShakeLevel.text = levelText
        }//End if
    } //End onSensorChanged

    override fun onAccuracyChanged(p0: Sensor?, p1: Int) {

    }

    override fun onResume() { //다시 켜는
        super.onResume()
        //? → 기기에 가속도 센서가 없을 수도 있음
        //also → null이 아닐 때만 블록 실행
        accelerometer?.also { sensor ->
            sensorManager.registerListener(
                this,
                sensor,
                SensorManager.SENSOR_DELAY_UI
            )

        }
    }//End onResume

    override fun onPause() { //가속도 센서를 깔끔하게 끄는 생명주기 처리
        super.onPause()
        sensorManager.unregisterListener(this) //등록했던 SensorEventListener 제거
    }
}