package com.example.pemmob1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CulinaryAdapter(
    private val culinaryList: List<CulinaryItem>,
    private val onItemClick: (CulinaryItem) -> Unit
) : RecyclerView.Adapter<CulinaryAdapter.CulinaryViewHolder>() {

    inner class CulinaryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val culinaryImage: ImageView = itemView.findViewById(R.id.iv_culinary_image)
        val culinaryName: TextView = itemView.findViewById(R.id.tv_culinary_name)
        val culinaryRating: TextView = itemView.findViewById(R.id.tv_culinary_rating)

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(culinaryList[position])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CulinaryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_culinary, parent, false)
        return CulinaryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CulinaryViewHolder, position: Int) {
        val currentItem = culinaryList[position]
        holder.culinaryImage.setImageResource(currentItem.imageResId)
        holder.culinaryName.text = currentItem.name
        holder.culinaryRating.text = "⭐ ${currentItem.rating}"
    }

    override fun getItemCount(): Int {
        return culinaryList.size
    }
}