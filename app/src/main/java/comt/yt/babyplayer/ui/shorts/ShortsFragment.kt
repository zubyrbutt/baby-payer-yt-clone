package comt.yt.babyplayer.ui.shorts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import comt.yt.babyplayer.R
import comt.yt.babyplayer.data.Video

class ShortsFragment : Fragment() {

    private lateinit var shortsAdapter: ShortsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_shorts, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val viewPager = view.findViewById<ViewPager2>(R.id.view_pager_shorts)
        shortsAdapter = ShortsAdapter()
        viewPager.adapter = shortsAdapter
        viewPager.orientation = ViewPager2.ORIENTATION_VERTICAL

        // Dummy Shorts Data
        val dummyShorts = listOf(
            Video(
                id = "5j3k4l", // Example Short ID
                title = "Funny Cat Moments #Shorts",
                channelName = "MeowTube",
                thumbnailUrl = "",
                views = "1M",
                timePosted = "1 day ago",
                duration = "0:15",
                channelAvatarUrl = ""
            ),
             Video(
                id = "9a8b7c",
                title = "Amazing Trick Shots! 🏀",
                channelName = "SportsDude",
                thumbnailUrl = "",
                views = "500K",
                timePosted = "2 hours ago",
                duration = "0:30",
                channelAvatarUrl = ""
            ),
             Video(
                id = "1x2y3z",
                title = "DIY Slime Tutorial #Satisfying",
                channelName = "CraftyKids",
                thumbnailUrl = "",
                views = "2.3M",
                timePosted = "1 week ago",
                duration = "0:59",
                channelAvatarUrl = ""
            )
        )
        
        shortsAdapter.submitList(dummyShorts)
    }
}
