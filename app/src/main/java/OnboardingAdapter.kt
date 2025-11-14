package com.example.sheshield

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class OnboardPage(val title: String, val subtitle: String, val iconRes: Int)

class OnboardingAdapter(private val pages: List<OnboardPage>) : RecyclerView.Adapter<OnboardingAdapter.PageVH>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageVH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.layout_onboarding_item, parent, false)
        return PageVH(view)
    }

    override fun onBindViewHolder(holder: PageVH, position: Int) {
        holder.bind(pages[position])
    }

    override fun getItemCount(): Int = pages.size

    inner class PageVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val icon: ImageView = itemView.findViewById(R.id.onb_icon)
        private val title: TextView = itemView.findViewById(R.id.onb_title)
        private val subtitle: TextView = itemView.findViewById(R.id.onb_subtitle)

        fun bind(page: OnboardPage) {
            icon.setImageResource(page.iconRes)
            title.text = page.title
            subtitle.text = page.subtitle

            // small slide/fade animation when binding
            itemView.alpha = 0f
            itemView.translationX = 80f
            itemView.animate().alpha(1f).translationX(0f).setDuration(300).start()
        }
    }
}
