const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '赛事信息管理',
					icon: 'icon-common8',
					child:[
						{
							name:'赛事信息',
							url:'/index/saishixinxiList'
						},
					]
				},
				{
					name: '奖牌榜管理',
					icon: 'icon-common16',
					child:[
						{
							name:'奖牌榜',
							url:'/index/jiangpaibangList'
						},
					]
				},
				{
					name: '运动员管理',
					icon: 'icon-common18',
					child:[
						{
							name:'运动员',
							url:'/index/yundongyuanList'
						},
					]
				},
				{
					name: '亚冬会管理',
					icon: 'icon-common10',
					child:[
						{
							name:'亚冬会',
							url:'/index/yadongwenhuaList'
						},
					]
				},
				{
					name: '新闻资讯管理',
					icon: 'icon-common6',
					child:[
						{
							name:'公告信息',
							url:'/index/newsList'
						},
					]
				},
				{
					name: '留言板管理',
					icon: 'icon-common24',
					child:[
						{
							name:'留言板',
							url:'/index/messagesList'
						},
					]
				},
				{
					name: '赛事回顾管理',
					icon: 'icon-common42',
					child:[
						{
							name:'赛事视频',
							url:'/index/saishishipinList'
						},
					]
				},
				{
					name: '运动场馆管理',
					icon: 'icon-common31',
					child:[
						{
							name:'运动场馆',
							url:'/index/yundongchangguanList'
						},
					]
				},
				{
					name: '友情链接管理',
					icon: 'icon-common15',
					child:[
						{
							name:'友情链接',
							url:'/index/youqinglianjieList'
						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: "哈尔滨亚冬会官网系统的设计与实现"
        } 
    }
}
export default config
