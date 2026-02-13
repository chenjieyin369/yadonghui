	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import yundongyuanleixing from '@/views/yundongyuanleixing/list'
	import youqinglianjie from '@/views/youqinglianjie/list'
	import yundongyuan from '@/views/yundongyuan/list'
	import storeup from '@/views/storeup/list'
	import yadongwenhua from '@/views/yadongwenhua/list'
	import yundongchangguan from '@/views/yundongchangguan/list'
	import jiangpaibang from '@/views/jiangpaibang/list'
	import changguanleixing from '@/views/changguanleixing/list'
	import yonghu from '@/views/yonghu/list'
	import menpiaogoumai from '@/views/menpiaogoumai/list'
	import saishileixing from '@/views/saishileixing/list'
	import saishishipin from '@/views/saishishipin/list'
	import messages from '@/views/messages/list'
	import discussyundongchangguan from '@/views/discussyundongchangguan/list'
	import config from '@/views/config/list'
	import saishixinxi from '@/views/saishixinxi/list'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/news',
			name: '公告信息',
			component: news
		}
		,{
			path: '/yundongyuanleixing',
			name: '运动员类型',
			component: yundongyuanleixing
		}
		,{
			path: '/youqinglianjie',
			name: '友情链接',
			component: youqinglianjie
		}
		,{
			path: '/yundongyuan',
			name: '运动员',
			component: yundongyuan
		}
		,{
			path: '/storeup',
			name: '我的收藏',
			component: storeup
		}
		,{
			path: '/yadongwenhua',
			name: '亚冬文化',
			component: yadongwenhua
		}
		,{
			path: '/yundongchangguan',
			name: '运动场馆',
			component: yundongchangguan
		}
		,{
			path: '/jiangpaibang',
			name: '奖牌榜',
			component: jiangpaibang
		}
		,{
			path: '/changguanleixing',
			name: '场馆类型',
			component: changguanleixing
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/menpiaogoumai',
			name: '门票购买',
			component: menpiaogoumai
		}
		,{
			path: '/saishileixing',
			name: '赛事类型',
			component: saishileixing
		}
		,{
			path: '/saishishipin',
			name: '赛事视频',
			component: saishishipin
		}
		,{
			path: '/messages',
			name: '留言板',
			component: messages
		}
		,{
			path: '/discussyundongchangguan',
			name: '运动场馆评论',
			component: discussyundongchangguan
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/saishixinxi',
			name: '赛事信息',
			component: saishixinxi
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
