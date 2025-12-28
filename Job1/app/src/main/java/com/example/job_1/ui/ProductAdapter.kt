package com.example.job_1.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.job_1.R
import com.example.job_1.model.Product
import com.bumptech.glide.Glide

class ProductAdapter(private var items: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.VH>() {

    fun updateList(newList: List<Product>) {
        items = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivThumb: ImageView = itemView.findViewById(R.id.ivThumb)
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvDesc: TextView = itemView.findViewById(R.id.tvDescription)
        private val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)

        fun bind(p: Product) {
            tvTitle.text = p.title
            tvDesc.text = p.description.take(120) + if (p.description.length > 120) "..." else ""
            tvPrice.text = "$${p.price}"

            val img = p.images?.firstOrNull()
            if (!img.isNullOrEmpty()) {
                Glide.with(itemView.context)
                    .load(img)
                    .centerCrop()
                    .into(ivThumb)
            } else {
                ivThumb.setImageResource(R.drawable.ic_baseline_image_24)
            }
        }
    }
}
