<template>
  <div>
    <div class="home_box">
      <!-- 赛事信息首页展示 -->
      <div class="homeList_view">
        <div class="homeList_title">赛事信息展示</div>
        <div class="home_list_two">
          <mySwiper :data="saishixinxiHomeList" :type="3"
                    :loop="true"
                    :navigation="true"
                    :pagination="false"
                    :paginationType="2"
                    :scrollbar="false"
                    :slidesPerView="5"
                    :spaceBetween="50"
                    :autoHeight="false"
                    :centeredSlides="false"
                    :freeMode="true"
                    :effectType="0"
                    :direction="horizontal"
                    :autoplay="true"
                    :slidesPerColumn="1">
            <template #default="scope">
              <div class="home_item animation_box" @click="detailClick('saishixinxi',scope.row.id)">
                <div class="home_img_box">
                  <img class="home_img" v-if="isHttp(scope.row.fengmian)" :src="scope.row.fengmian.split(',')[0]" alt="">
                  <img class="home_img" v-else :src="scope.row.fengmian?$config.url + scope.row.fengmian.split(',')[0]:''" alt="">
                </div>
                <div class="home_content">
                  <div class='home_title'>
                    {{scope.row.saishimingcheng}}
                  </div>
                  <div class='home_title'>
                    举办日期：{{scope.row.jubanriqi}}
                  </div>
                  <div class='home_title'>
                    举办地点：{{scope.row.jubandidian}}
                  </div>
                </div>
              </div>
            </template>
          </mySwiper>
        </div>
        <div class="homeList_more_view" @click="moreClick('saishixinxi')">
          <span class="homeList_more_text">LEARN MORE</span>
        </div>
      </div>
      <!-- 赛事视频首页展示 -->
      <div class="homeList_view">
        <div class="homeList_title">赛事视频展示</div>
        <div class="home_list_two">
          <mySwiper :data="saishishipinHomeList" :type="3"
                    :loop="true"
                    :navigation="true"
                    :pagination="false"
                    :paginationType="2"
                    :scrollbar="false"
                    :slidesPerView="5"
                    :spaceBetween="50"
                    :autoHeight="false"
                    :centeredSlides="false"
                    :freeMode="true"
                    :effectType="0"
                    :direction="horizontal"
                    :autoplay="true"
                    :slidesPerColumn="1">
            <template #default="scope">
              <div class="home_item animation_box" @click="detailClick('saishishipin',scope.row.id)">
                <div class="home_img_box">
                  <img class="home_img" v-if="isHttp(scope.row.tupian)" :src="scope.row.tupian.split(',')[0]" alt="">
                  <img class="home_img" v-else :src="scope.row.tupian?process.env.VUE_APP_BASE_API_URL + '/' + scope.row.tupian.split(',')[0]:''" alt="">
                </div>
                <div class="home_content">
                  <div class='home_title'>
                    {{scope.row.saishimingcheng}}
                  </div>
                </div>
              </div>
            </template>
          </mySwiper>
        </div>
        <div class="homeList_more_view" @click="moreClick('saishishipin')">
          <span class="homeList_more_text">LEARN MORE</span>
        </div>
      </div>
      <!-- 友情链接首页展示 -->
      <div class="homeList_view">
        <div class="homeList_title">友情链接展示</div>
        <div class="home_list_two">
          <mySwiper :data="youqinglianjieHomeList" :type="3"
                    :loop="true"
                    :navigation="true"
                    :pagination="false"
                    :paginationType="2"
                    :scrollbar="false"
                    :slidesPerView="5"
                    :spaceBetween="50"
                    :autoHeight="false"
                    :centeredSlides="false"
                    :freeMode="true"
                    :effectType="0"
                    :direction="horizontal"
                    :autoplay="true"
                    :slidesPerColumn="1">
            <template #default="scope">
              <div class="home_item animation_box" @click="detailClick('youqinglianjie',scope.row.id)">
                <div class="home_img_box">
                  <img class="home_img" v-if="isHttp(scope.row.tupian)" :src="scope.row.tupian.split(',')[0]" alt="">
                  <img class="home_img" v-else :src="scope.row.tupian?process.env.VUE_APP_BASE_API_URL + scope.row.tupian.split(',')[0]:''" alt="">
                </div>
                <div class="home_content">
                  <div class='home_title'>
                    {{scope.row.biaoti}}
                  </div>
                </div>
              </div>
            </template>
          </mySwiper>
        </div>
        <div class="homeList_more_view" @click="moreClick('youqinglianjie')">
          <span class="homeList_more_text">LEARN MORE</span>
        </div>
      </div>
      <!-- 运动场馆首页展示 -->
      <div class="homeList_view">
        <div class="homeList_title">运动场馆展示</div>
        <div class="home_list_two">
          <mySwiper :data="yundongchangguanHomeList" :type="3"
                    :loop="true"
                    :navigation="true"
                    :pagination="false"
                    :paginationType="2"
                    :scrollbar="false"
                    :slidesPerView="5"
                    :spaceBetween="50"
                    :autoHeight="false"
                    :centeredSlides="false"
                    :freeMode="true"
                    :effectType="0"
                    :direction="horizontal"
                    :autoplay="true"
                    :slidesPerColumn="1">
            <template #default="scope">
              <div class="home_item animation_box" @click="detailClick('yundongchangguan',scope.row.id)">
                <div class="home_img_box">
                  <img class="home_img" v-if="isHttp(scope.row.changguantupian)" :src="scope.row.changguantupian.split(',')[0]" alt="">
                  <img class="home_img" v-else :src="scope.row.changguantupian?$config.url + scope.row.changguantupian.split(',')[0]:''" alt="">
                </div>
                <div class="home_content">
                  <div class='home_title'>
                    {{scope.row.changguanmingcheng}}
                  </div>
                  <div class='home_title'>
                    日程安排：{{scope.row.richenganpai}}
                  </div>
                </div>
              </div>
            </template>
          </mySwiper>
        </div>
        <div class="homeList_more_view" @click="moreClick('yundongchangguan')">
          <span class="homeList_more_text">LEARN MORE</span>
        </div>
      </div>
      <!-- 公告信息 -->
      <div class="newsList_view">
        <div class="newsList_title">公告信息</div>
        <div class="news_list_four">
          <div class="news_left">
            <template v-for="(item,index) in newsList" :key="index">
              <div class="four_left_item animation_box" v-if="index<4" @click="newsDetailClick(item.id)">
                <div class="time_box">
                  <div class="date">{{item.addtime.split(' ')[0].split('-')[1]}}/{{item.addtime.split(' ')[0].split('-')[2]}}</div>
                  <div class="year">{{item.addtime.split(' ')[0].split('-')[0]}}</div>
                </div>
                <div class="content">
                  <div class="news_title">{{item.title}}</div>
                  <div class="news_text">{{item.introduction}}</div>
                </div>
              </div>
            </template>
          </div>
          <div class="news_right">
            <template v-for="(item,index) in newsList" :key="index" @click="newsDetailClick(item.id)">
              <div class="four_right_item animation_box" v-if="index>3">
                <div class="img_box">
                  <img class="news_img" v-if="isHttp(item.picture)" :src="item.picture.split(',')[0]" alt="">
                  <img class="news_img" v-else :src="item.picture?$config.url + item.picture.split(',')[0]:''" alt="">
                </div>
                <div class="content">
                  <div class="news_title">{{item.title}}</div>
                </div>
              </div>
            </template>
          </div>
        </div>
        <div class="news_more_view" @click="moreClick('news')">
          <span class="news_more_text">LEARN MORE</span>
        </div>
      </div>
    </div>
    <formModel ref="newsFormModelRef"></formModel>
  </div>
</template>

<script setup>
import {
  ref,
  getCurrentInstance
} from 'vue';
import {
  useRouter
} from 'vue-router';
const context = getCurrentInstance()?.appContext.config.globalProperties;
const router = useRouter()
//赛事信息首页展示
const saishixinxiHomeList = ref([])
const getsaishixinxiHomeList = () => {
  context?.$http({
    url: 'saishixinxi/list',
    method: 'get',
    params: {
      page: 1,
      limit: 12
    }
  }).then(res => {
    saishixinxiHomeList.value = res.data.data.list
  })
}
//赛事视频首页展示
const saishishipinHomeList = ref([])
const getsaishishipinHomeList = () => {
  context?.$http({
    url: 'saishishipin/list',
    method: 'get',
    params: {
      page: 1,
      limit: 12
    }
  }).then(res => {
    saishishipinHomeList.value = res.data.data.list
  })
}
//友情链接首页展示
const youqinglianjieHomeList = ref([])
const getyouqinglianjieHomeList = () => {
  context?.$http({
    url: 'youqinglianjie/list',
    method: 'get',
    params: {
      page: 1,
      limit: 12
    }
  }).then(res => {
    youqinglianjieHomeList.value = res.data.data.list
  })
}
//运动场馆首页展示
const yundongchangguanHomeList = ref([])
const getyundongchangguanHomeList = () => {
  context?.$http({
    url: 'yundongchangguan/list',
    method: 'get',
    params: {
      page: 1,
      limit: 12
    }
  }).then(res => {
    yundongchangguanHomeList.value = res.data.data.list
  })
}
//公告信息弹窗
import formModel from './news/formModel'
const newsFormModelRef = ref(null)
//公告信息
const newsList = ref([])
const getNewsList = () => {
  context?.$http({
    url: 'news/list',
    method: 'get',
    params:{
      page:1,
      limit: 4
    }
  }).then(res=>{
    newsList.value = res.data.data.list
  })
}
const newsDetailClick = (id=null) => {
  if (id){
    newsFormModelRef.value.init(id)
  }
}
//判断图片链接是否带http
const isHttp = (str) => {
  return str && str.substr(0,4)=='http';
}
//跳转详情
const detailClick = (table,id) => {
  router.push(`/index/${table}Detail?id=${id}`)
}
const moreClick = (table) => {
  router.push(`/index/${table}List`)
}
const init = () => {
  //赛事信息首页展示
  getsaishixinxiHomeList()
  //赛事视频首页展示
  getsaishishipinHomeList()
  //友情链接首页展示
  getyouqinglianjieHomeList()
  //运动场馆首页展示
  getyundongchangguanHomeList()
  //公告信息
  getNewsList()
}
init()
</script>

<style lang="scss">
.home_box {
  padding: 0;
  margin: 0 auto;
  overflow: hidden;
  color: #666;
  display: flex;
  width: 100%;
  font-size: 14px;
  justify-content: space-between;
  align-items: flex-start;
  flex-wrap: wrap;
}

// 推荐
.recomList_view {
  padding: 40px 0 60px;
  margin: 0px 0 0;
  background: #eef0f4;
  width: 100%;
  order: 3;
  .recomList_title {
    margin: 0 auto 20px;
    color: #666;
    font-weight: 500;
    width: 600px;
    font-size: 24px;
    text-align: center;
  }
  // list
  .recommend_list_two {
    padding: 0 18%;
    display: flex;
    width: 100%;
    flex-wrap: wrap;
    .recommend_item {
      cursor: pointer;
      margin: 0 10px;
      background: #fff;
      width: 100%;
      position: relative;
      .recommend_img_box {
        cursor: pointer;
        width: 100%;
        height: 375px;
        .recommend_img {
          object-fit: cover;
          width: 100%;
          height: 100%;
        }
      }
      .recommend_content {
        padding: 10px 20px;
        background: rgba(0,0,0,.3);
        bottom: 0;
        width: 100%;
        position: absolute;
        .recommend_title {
          color: #fff;
          font-weight: 500;
          width: 100%;
          font-size: 16px;
          text-align: left;
        }
        .recommend_price {
          color: #f00;
          width: auto;
          font-size: 14px;
          text-align: right;
        }
      }
    }
  }
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -10px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .recommend_more_view {
    cursor: pointer;
    border: 1px solid #ddd;
    border-radius: 30px;
    padding: 8px 0;
    margin: 20px auto 0;
    color: #999;
    background: #f6f6f6;
    display: none;
    width: 120px;
    text-align: center;
    .recommend_more_text {
    }
  }
}
// 推荐
// 新闻资讯
.newsList_view {
  padding: 40px 0 0;
  margin: 0 auto;
  background: #fff;
  width: 100%;
  order: 4;

  .newsList_title {
    margin: 0 auto 20px;
    color: #666;
    background: none;
    font-weight: 500;
    width: 600px;
    font-size: 24px;
    text-align: center;
  }
  // list
  .news_list_four {
    padding: 0 18%;
    margin: 20px 0 0;
    display: flex;
    width: 100%;
    justify-content: space-between;
    .news_left {
      flex-direction: row;
      display: flex;
      width: 100%;
      justify-content: space-between;
      flex-wrap: wrap;
      .four_left_item{
        border: 0px solid #ddd;
        cursor: pointer;
        padding: 20px 20px 20px;
        margin: 0 0 4px;
        display: flex;
        width: 48%;
        border-width: 0 0 1px;
        justify-content: space-between;
        align-items: center;
        .time_box {
          padding: 18px 0 0;
          color: #fff;
          //公告信息板块展示日期图标
          background: url(http://clfile.zggen.cn/20231025/338cd75fb54f495c87646a84feb04c4e.png) no-repeat left center;
          display: block;
          width: 67px;
          min-height: 74px;
          text-align: center;
          .year{
            padding: 4px 0 0;
            color: inherit;
            line-height: 1;
          }
          .date{
            font-weight: bold;
            width: 100%;
            font-size: 20px;
            line-height: 1;
          }
        }
      }
      .content{
        margin: 0 0 0 10px;
        width: calc(100% - 90px);
        .news_title{
          color: #333;
          font-weight: 600;
          font-size: 14px;
        }
        .news_text{
          padding: 10px 0 0;
          overflow: hidden;
          color: #999;
          display: -webkit-box;
          font-size: 14px;
          text-overflow: ellipsis;
          -webkit-box-orient: vertical;
          -webkit-line-clamp: 2;
        }
      }

    }
    .news_right {
      margin: 0 0 0 20px;
      display: none;
      width: calc(30% - 20px);
      .four_right_item {
        .img_box {
          width: 100%;
          font-size: 0;
          height: 300px;
          .news_img {
            object-fit: cover;
            width: 100%;
            height: 100%;
          }
        }
        .content {
          width: 100%;
          text-align: center;
          .news_title {
            font-size: 16px;
          }
        }
      }
    }
  }
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .news_more_view {
    cursor: pointer;
    border: 1px solid #ddd;
    border-radius: 30px;
    padding: 8px 0;
    margin: 20px auto 0;
    color: #999;
    background: #f6f6f6;
    display: none;
    width: 120px;
    text-align: center;
    .news_more_text {
    }
  }
}
// 新闻资讯
// 首页展示
.homeList_view {
  padding: 40px 0 10px;
  margin: 0 auto;
  width: 100%;
  order: 1;

  .homeList_title {
    margin: 0px auto;
    color: #666;
    background: none;
    font-weight: 500;
    width: 600px;
    font-size: 24px;
    text-align: center;
  }
  // list
  .home_list_two {
    padding: 0 18%;
    margin: 20px auto;
    display: flex;
    width: 100%;
    flex-wrap: wrap;
    .home_item {
      margin: 0 10px;
      background: #fff;
      width: 100%;
      .home_img_box {
        width: 100%;
        aspect-ratio: 1/1;  /* 改为固定1:1比例 */
        position: relative;
        overflow: hidden;
        background: #f5f5f5;  /* 添加背景色 */
        .home_img {
          width: 100%;
          height: 100%;
          object-fit: cover;
          object-position: center;  /* 确保重要内容居中 */
        }
      }

      .home_content {
        .home_title {
          color: #000;
          //图片下方阴影
          background: url(http://clfile.zggen.cn/20231025/9df71975afcd486bb53b85692ea9b4ea.png) no-repeat left top;
          font-weight: 500;
          width: 100%;
          font-size: 14px;
          line-height: 40px;
          text-align: center;
        }
      }
    }
  }
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -10px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .homeList_more_view {
    cursor: pointer;
    border: 1px solid #ddd;
    border-radius: 30px;
    padding: 8px 0;
    margin: 20px auto;
    color: #999;
    background: #f6f6f6;
    display: none;
    width: 120px;
    text-align: center;
    .homeList_more_text {
    }
  }
}
// 首页展示
</style>