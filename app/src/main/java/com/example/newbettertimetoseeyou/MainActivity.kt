package com.example.newbettertimetoseeyou

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.newbettertimetoseeyou.model.HourWeather

class MainActivity : AppCompatActivity(){ //이 클래스는 화면이다

    companion object{ //이 클래스와 함께 다니는 하나뿐인 객체
        const val TEXTO1 = "TEXTO1" //컴파일 타임 상수
        const val TEXTO2 = "TEXTO2"
    }

    //----------------------------
    // onCreate: punto de entrada
    //----------------------------
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) //이 Activity에 어떤 화면을 보여줄지 정하는 결정타

        //Referencia a los elementos de la interfaz
        val tvTitulo = findViewById<TextView>(R.id.tvTitulo)
        val etEntrada = findViewById<EditText>(R.id.etEntrada)
        val btnProcesar = findViewById<Button>(R.id.btnProcesar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val btnIrSegunda = findViewById<Button>(R.id.btnIrSegunda)
        val btnCargar = findViewById<Button>(R.id.btnCargarPrediccion)
        val btnGPS: Button = findViewById(R.id.btnGPS)
        val btnShake:Button = findViewById(R.id.btnShake)

        val rv = findViewById<RecyclerView>(R.id.rvHoras)

        tvTitulo.text = "KOTLIN DEMO"

        val adapter = HourWeatherAdapter() //객체(인스턴스)를 생성하는 선언문
        rv.layoutManager = LinearLayoutManager(this) //RecyclerView를 세로 리스트 형태로 배치하겠다는 설정 코드
        rv.adapter = adapter //RecyclerView ↔ Adapter 연결 완료

        btnCargar.setOnClickListener {
            val datos = listOf(
                HourWeather("9:00", 18, R.drawable.ic_nublado),
                HourWeather("10:00", 19, R.drawable.ic_nublado),
                HourWeather("11:00", 22, R.drawable.ic_sol)
            )
            adapter.submitList(datos)
        }

        btnIrSegunda.setOnClickListener {

            val textoEntrada = etEntrada.text.toString().trim()
            val numero = textoEntrada.toIntOrNull()
            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra(TEXTO1, textoEntrada)
                if(numero != null) putExtra(TEXTO2, numero)
            }
            startActivity(intent)//화면 전환

        }//End btnIrSegunda.setOnClickListener

        btnProcesar.setOnClickListener {
            val valor = etEntrada.text.toString().trim()

            if(valor.isEmpty()){
                etEntrada.error = "Escribe algo primero"
                tvResultado.text = ""
                return@setOnClickListener //클릭 event만 중단
            }

            val num = valor.toIntOrNull() //문자열 valor를 Int로 바꾸려고 시도 👉 실패하면 null을 반환

            val salida = if(num!=null){

                buildString {
                    appendLine("Entrada = ${num}")
                    appendLine("Tipo número = ${tipoNumero(num)}")
                    appendLine("Suma hasta = ${sumaHasta(num)}")
                    appendLine("Es par = ${esPar(num)}")
                }

            }else{
                buildString {
                    appendLine("Entrada = ${valor}")
                    appendLine("Longitud = ${valor.length}")
                }
            }

            tvResultado.text = salida
        }

        //val btnGPS = findViewById<Button>(R.id.btnGPS)

        btnGPS.setOnClickListener {
            val intent = Intent(this, LocationActivity::class.java)
            startActivity(intent)
        }//End btnGPS.setOnClickListener


        btnShake.setOnClickListener {
            val intent = Intent(this, ShakeActivity::class.java)
            startActivity(intent)
        }
    }//End onCreate




    private fun esPar(n: Int) = n % 2 == 0

    private fun sumaHasta(n: Int): Int{
        var total = 0
        for(i in 1..n){
            total += i
        }
        return total
    }

    //vector de numeros para probar foreach
    private fun recorrerNumeros(){
        var numeros = arrayOf(3,5,5,6,7)
        numeros.forEach {
            num ->
            if(esPar(num)){
                println("${num} es Par")
            }else{
                println("${num} es Impar")
            }
        }
    }

    private fun tipoNumero(n: Int):String{
        return when{
            n < 0 -> "Negativo"
            n == 0 -> "Cero"
            else -> "Positivo"
        }
    }

    private  fun procesaLista(lista: List<Int>, criterio: (Int) -> Boolean): List<Int> =
        lista.filter(criterio)
}//End MainActivity