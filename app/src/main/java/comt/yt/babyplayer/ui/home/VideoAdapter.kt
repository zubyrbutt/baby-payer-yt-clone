package comt.yt.babyplayer.ui.home

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation
import comt.yt.babyplayer.R
import comt.yt.babyplayer.data.Video

class VideoAdapter(private val onVideoClick: (Video) -> Unit) :
    ListAdapter<Video, VideoAdapter.VideoViewHolder>(VideoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video, parent, false)
        return VideoViewHolder(view, onVideoClick)
    }

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class VideoViewHolder(itemView: View, val onVideoClick: (Video) -> Unit) :
        RecyclerView.ViewHolder(itemView) {
        
        private val thumbnail: ImageView = itemView.findViewById(R.id.image_thumbnail)
        private val channelAvatar: ImageView = itemView.findViewById(R.id.image_channel)
        private val title: TextView = itemView.findViewById(R.id.text_title)
        private val metadata: TextView = itemView.findViewById(R.id.text_metadata)
        private val duration: TextView = itemView.findViewById(R.id.text_duration)
        private var currentVideo: Video? = null

        init {
            itemView.setOnClickListener {
                currentVideo?.let { onVideoClick(it) }
            }
        }

        fun bind(video: Video) {
            currentVideo = video
            title.text = video.title
            metadata.text = "${video.channelName} • ${video.views} • ${video.timePosted}"
            duration.text = video.duration
            
            // Basic visualization with random colors if url is empty or just for placeholder
            thumbnail.setBackgroundColor(Color.LTGRAY)
            channelAvatar.setBackgroundColor(Color.GRAY)

            if (video.thumbnailUrl.isNotEmpty()) {
                thumbnail.load(video.thumbnailUrl) {
                    crossfade(true)
                }
            }
            
            if (video.channelAvatarUrl.isNotEmpty()) {
                channelAvatar.load(video.channelAvatarUrl) {
                    crossfade(true)
                    transformations(CircleCropTransformation())
                }
            }
        }
    }

    class VideoDiffCallback : DiffUtil.ItemCallback<Video>() {
        override fun areItemsTheSame(oldItem: Video, newItem: Video): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Video, newItem: Video): Boolean {
            return oldItem == newItem
        }
    }
}
