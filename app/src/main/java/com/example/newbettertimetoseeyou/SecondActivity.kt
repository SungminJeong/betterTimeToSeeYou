package com.example.newbettertimetoseeyou

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        //android:id="@+id/tvInfo", android:id="@+id/btnVolver"
        val tvInfo = findViewById<TextView>(R.id.tvInfo)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        //MainActivity에서 putExtra로 보낸 TEXTO1 값을 꺼내는 것
        val textoRecibido = intent.getStringExtra(MainActivity.TEXTO1) ?: ""
        val numeroRecibido = intent.getIntExtra(MainActivity.TEXTO2, Int.MIN_VALUE)
        //TEXTO2 → putExtra로 보낸 key
        //getIntExtra(key, defaultValue)
        //key가 없으면 defaultValue 반환

        val resumen = buildString { //buildString { }👉 문자열(String)을 블록 안에서 조립해서 반환하는 함수
            appendLine("Info recibida de la MainActivity")
            appendLine("--------------------------------")
            appendLine("Texto recibido: ${textoRecibido}")
            if(numeroRecibido != Int.MIN_VALUE){
                appendLine("Número recibido: ${numeroRecibido}")
            }else{
                appendLine("No se ha recibido ningún número")
            }
        }

        tvInfo.text = resumen

        btnVolver.setOnClickListener { finish() } //뒤로 가기 버튼”의 정석 한 줄 자동으로 이전 Activity로 돌아감
    }

}