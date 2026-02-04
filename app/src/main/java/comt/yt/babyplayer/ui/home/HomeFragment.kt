package comt.yt.babyplayer.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import comt.yt.babyplayer.R
import comt.yt.babyplayer.data.Video

class HomeFragment : Fragment() {

    private lateinit var videoAdapter: VideoAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val toolbar = view.findViewById<Toolbar>(R.id.toolbar)
        toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_search -> {
                    // Navigate to SearchFragment
                    findNavController().navigate(R.id.navigation_search)
                    true
                }
                else -> false
            }
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(context)
        
        videoAdapter = VideoAdapter { video ->
            Toast.makeText(context, "Clicked: ${video.title}", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to PlayerActivity
        }
        recyclerView.adapter = videoAdapter

        // Dummy Data
        val dummyVideos = listOf(
            Video(
                id = "1",
                title = "Baby Shark Dance | Sing and Dance!",
                channelName = "Pinkfong Kids",
                thumbnailUrl = "https://img.youtube.com/vi/XqZsoesa55w/maxresdefault.jpg",
                views = "13B views",
                timePosted = "7 years ago",
                duration = "2:16",
                channelAvatarUrl = "https://yt3.googleusercontent.com/ytc/AIdro_k6...=s176-c-k-c0x00ffffff-no-rj"
            ),
            Video(
                id = "2",
                title = "Wheels on the Bus | CoComelon Nursery Rhymes & Kids Songs",
                channelName = "Cocomelon - Nursery Rhymes",
                thumbnailUrl = "https://img.youtube.com/vi/e_04ZrNroTo/maxresdefault.jpg",
                views = "5.5B views",
                timePosted = "5 years ago",
                duration = "3:30",
                channelAvatarUrl = ""
            ),
             Video(
                id = "3",
                title = "Bath Song | CoComelon Nursery Rhymes & Kids Songs",
                channelName = "Cocomelon - Nursery Rhymes",
                thumbnailUrl = "https://img.youtube.com/vi/WRVsOCh907o/maxresdefault.jpg",
                views = "6.2B views",
                timePosted = "5 years ago",
                duration = "2:50",
                channelAvatarUrl = ""
            ),
             Video(
                id = "4",
                title = "Phonics Song with Two Words - A For Apple - ABC Alphabet Songs with Sounds for Children",
                channelName = "ChuChu TV",
                thumbnailUrl = "https://img.youtube.com/vi/hq3yfQnllfQ/maxresdefault.jpg",
                views = "5.3B views",
                timePosted = "9 years ago",
                duration = "4:00",
                channelAvatarUrl = ""
            )
        )
        
        videoAdapter.submitList(dummyVideos)
    }
}
