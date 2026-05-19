package com.example.lab3dailytips

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TipAdapter(
    private val tips: List<Tip>,
    private val onItemClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val dayText: TextView = itemView.findViewById(R.id.dayText)

        val titleText: TextView = itemView.findViewById(R.id.titleText)

        val descriptionText: TextView = itemView.findViewById(R.id.descriptionText)

        val tipImage: ImageView = itemView.findViewById(R.id.tipImage)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TipViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)

        return TipViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TipViewHolder,
        position: Int
    ) {

        val tip = tips[position]

        holder.dayText.text = "Day ${tip.day}"

        holder.titleText.setText(tip.titleResId)

        holder.descriptionText.setText(tip.descriptionResId)

        holder.tipImage.setImageResource(tip.imageResId)

        holder.itemView.setOnClickListener {
            onItemClick(tip)
        }
    }

    override fun getItemCount(): Int {

        return tips.size
    }
}