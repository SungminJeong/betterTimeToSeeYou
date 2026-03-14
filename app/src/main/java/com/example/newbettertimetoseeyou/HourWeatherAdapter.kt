package com.example.newbettertimetoseeyou

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.newbettertimetoseeyou.model.HourWeather

class HourWeatherAdapter(
    private val items: MutableList<HourWeather> = mutableListOf()
): RecyclerView.Adapter<HourWeatherAdapter.VH>() {

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView){
        //ivIcon, tvHour, tvTemp
        val ivIcon: ImageView = itemView.findViewById(R.id.ivIcon)
        val tvHour: TextView = itemView.findViewById(R.id.tvHour)
        val tvTemp: TextView = itemView.findViewById(R.id.tvTemp)
    }//End class VH

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(
                R.layout.activity_hour,
                parent,
                false
            )
        return VH(view)
    }//End onCreateViewHolder

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]

        holder.ivIcon.setImageResource(item.iconRes)
        holder.tvHour.text = item.hour
        holder.tvTemp.text = "${item.temC}ºC"
    }//End onBindViewHolder

    override fun getItemCount(): Int = items.size

    fun submitList(newItems: List<HourWeather>){
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged() //야, 데이터 완전히 바뀌었어. 전부 다시 그려!”
    }
}