package com.example.mobileagent.MainPane.ui.ModelList

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileagent.R


class ModelListAdapter(
    private val onItemClick: (ModelItem) -> Unit
): ListAdapter<ModelItem, ModelListAdapter.ModelViewHolder>(ItemDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ModelViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.model_list_item_layout, parent, false)
        return ModelViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ModelViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        holder.bind(item, onItemClick)
    }

    /**
     * ViewHolder类
     */
    class ModelViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        private val modelTitle: TextView = itemView.findViewById(R.id.model_list_item_title_tv)
        private val modelLogo: ImageView = itemView.findViewById(R.id.model_list_item_logo_iv)
        private val modelDesc: TextView = itemView.findViewById(R.id.model_list_item_desc_tv)

        fun bind(item: ModelItem, onItemClick: (ModelItem) -> Unit){
            modelTitle.text = item.title
            modelLogo.setImageDrawable(item.logo)
            modelDesc.text = item.description
            itemView.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    /**
     *  DiffUtil 回调，用于高效更新列表
     */
    class ItemDiffCallback: DiffUtil.ItemCallback<ModelItem>(){
        override fun areItemsTheSame(
            oldItem: ModelItem,
            newItem: ModelItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: ModelItem,
            newItem: ModelItem
        ): Boolean {
            return oldItem == newItem
        }

    }
}