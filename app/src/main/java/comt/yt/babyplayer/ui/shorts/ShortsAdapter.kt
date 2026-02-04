package comt.yt.babyplayer.ui.shorts

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import comt.yt.babyplayer.R
import comt.yt.babyplayer.data.Video

class ShortsAdapter : ListAdapter<Video, ShortsAdapter.ShortsViewHolder>(ShortsDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShortsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_short, parent, false)
        return ShortsViewHolder(view)
    }

    override fun onBindViewHolder(holder: ShortsViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    override fun onViewRecycled(holder: ShortsViewHolder) {
        super.onViewRecycled(holder)
        holder.cleanup()
    }

    class ShortsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val webView: WebView = itemView.findViewById(R.id.webview_player)
        private val title: TextView = itemView.findViewById(R.id.text_title_short)
        private val channel: TextView = itemView.findViewById(R.id.text_channel_short)

        init {
            // Configure WebView for YouTube Embed
            webView.settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                mediaPlaybackRequiresUserGesture = false
            }
            webView.webChromeClient = WebChromeClient()
            webView.webViewClient = WebViewClient()
        }

        fun bind(video: Video) {
            title.text = video.title
            channel.text = video.channelName

            // Extract Video ID from URL or assume the ID is passed directly
            // For now, we assume video.id is the YouTube Video ID
            val videoId = video.id 
            
            // Embed URL with autoplay and controls hidden
            val embedUrl = "https://www.youtube.com/embed/$videoId?autoplay=1&controls=0&showinfo=0&rel=0&loop=1&playlist=$videoId&modestbranding=1"
            
            val html = """
                <html>
                <body style="margin:0;padding:0;background:black;">
                    <iframe width="100%" height="100%" src="$embedUrl" frameborder="0" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" allowfullscreen></iframe>
                </body>
                </html>
            """.trimIndent()

            webView.loadDataWithBaseURL("https://www.youtube.com", html, "text/html", "UTF-8", null)
        }
        
        fun cleanup() {
            webView.loadUrl("about:blank")
        }
    }

    class ShortsDiffCallback : DiffUtil.ItemCallback<Video>() {
        override fun areItemsTheSame(oldItem: Video, newItem: Video): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Video, newItem: Video): Boolean = oldItem == newItem
    }
}
