package com.pascal.kompasid.data.remote.api

import com.pascal.kompasid.data.remote.client
import com.pascal.kompasid.data.remote.dtos.*
import com.pascal.kompasid.data.remote.dtos.dashboard.DashboardResponse
import com.pascal.kompasid.utils.base.JsonReader
import io.ktor.client.call.body
import io.ktor.client.request.get
import org.koin.core.annotation.Single

@Single
class KtorClientApi {

    suspend fun dashboard(): DashboardResponse =
        client.get("http:///dashboard").body()

    suspend fun getAdsBanner(): AdsBannerResponse =
        JsonReader.load("ads_banner.json")

    suspend fun getBreakingNews(): BreakingNewsResponse =
        JsonReader.load("breaking_news.json")

    suspend fun getHotTopics(): CommonSectionResponse =
        JsonReader.load("hot_topics.json")

    suspend fun getIframeCampaign(): AdsBannerResponse =
        JsonReader.load("iframe_campaign.json")

    suspend fun getLiveReport(): LiveReportResponse =
        JsonReader.load("live_report.json")

    suspend fun getKabinet(): CommonSectionResponse =
        JsonReader.load("kabinet.json")

    suspend fun getPonAcehSumut(): CommonSectionResponse =
        JsonReader.load("pon_aceh_sumut.json")

    suspend fun getBanjirBekasi(): CommonSectionResponse =
        JsonReader.load("banjir_bekasi.json")

    suspend fun getArticles(): CommonSectionResponse =
        JsonReader.load("articles.json")

    suspend fun getOpini(): CommonSectionResponse =
        JsonReader.load("opini.json")

    suspend fun getBrief(): CommonSectionResponse =
        JsonReader.load("brief.json")

    suspend fun getRedaksi(): CommonSectionResponse =
        JsonReader.load("redaksi.json")

    suspend fun getVideo(): CommonSectionResponse =
        JsonReader.load("video.json")

    suspend fun getLiked(): CommonSectionResponse =
        JsonReader.load("liked.json")

    suspend fun getLitbang(): CommonSectionResponse =
        JsonReader.load("riset_litbang.json")

    suspend fun getInvestigasi(): CommonSectionResponse =
        JsonReader.load("investigasi.json")

    suspend fun getPolitikHukum(): CommonSectionResponse =
        JsonReader.load("politik_hukum.json")

    suspend fun getEkonomi(): CommonSectionResponse =
        JsonReader.load("ekonomi.json")

    suspend fun getInternasional(): CommonSectionResponse =
        JsonReader.load("internasional.json")

    suspend fun getOlahraga(): CommonSectionResponse =
        JsonReader.load("olahraga.json")

    suspend fun getMultimedia(): CommonSectionResponse =
        JsonReader.load("multimedia.json")

    suspend fun getCerpen(): CommonSectionResponse =
        JsonReader.load("cerpen.json")

    suspend fun getMoreArticle(): CommonSectionResponse =
        JsonReader.load("more_articles.json")

    suspend fun getMoreArticle2(): CommonSectionResponse =
        JsonReader.load("more_article2.json")
}
