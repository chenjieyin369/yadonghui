import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import saishileixingList from '@/views/pages/saishileixing/list'
import saishileixingDetail from '@/views/pages/saishileixing/formModel'
import saishileixingAdd from '@/views/pages/saishileixing/formAdd'
import saishixinxiList from '@/views/pages/saishixinxi/list'
import saishixinxiDetail from '@/views/pages/saishixinxi/formModel'
import saishixinxiAdd from '@/views/pages/saishixinxi/formAdd'
import storeupList from '@/views/pages/storeup/list'
import menpiaogoumaiList from '@/views/pages/menpiaogoumai/list'
import menpiaogoumaiDetail from '@/views/pages/menpiaogoumai/formModel'
import menpiaogoumaiAdd from '@/views/pages/menpiaogoumai/formAdd'
import saishishipinList from '@/views/pages/saishishipin/list'
import saishishipinDetail from '@/views/pages/saishishipin/formModel'
import saishishipinAdd from '@/views/pages/saishishipin/formAdd'
import jiangpaibangList from '@/views/pages/jiangpaibang/list'
import jiangpaibangDetail from '@/views/pages/jiangpaibang/formModel'
import jiangpaibangAdd from '@/views/pages/jiangpaibang/formAdd'
import youqinglianjieList from '@/views/pages/youqinglianjie/list'
import youqinglianjieDetail from '@/views/pages/youqinglianjie/formModel'
import youqinglianjieAdd from '@/views/pages/youqinglianjie/formAdd'
import yundongyuanleixingList from '@/views/pages/yundongyuanleixing/list'
import yundongyuanleixingDetail from '@/views/pages/yundongyuanleixing/formModel'
import yundongyuanleixingAdd from '@/views/pages/yundongyuanleixing/formAdd'
import yundongyuanList from '@/views/pages/yundongyuan/list'
import yundongyuanDetail from '@/views/pages/yundongyuan/formModel'
import yundongyuanAdd from '@/views/pages/yundongyuan/formAdd'
import yadongwenhuaList from '@/views/pages/yadongwenhua/list'
import yadongwenhuaDetail from '@/views/pages/yadongwenhua/formModel'
import yadongwenhuaAdd from '@/views/pages/yadongwenhua/formAdd'
import messagesList from '@/views/pages/messages/list'
import yundongchangguanList from '@/views/pages/yundongchangguan/list'
import yundongchangguanDetail from '@/views/pages/yundongchangguan/formModel'
import yundongchangguanAdd from '@/views/pages/yundongchangguan/formAdd'
import changguanleixingList from '@/views/pages/changguanleixing/list'
import changguanleixingDetail from '@/views/pages/changguanleixing/formModel'
import changguanleixingAdd from '@/views/pages/changguanleixing/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'saishileixingList',
			component: saishileixingList
		}, {
			path: 'saishileixingDetail',
			component: saishileixingDetail
		}, {
			path: 'saishileixingAdd',
			component: saishileixingAdd
		}
		, {
			path: 'saishixinxiList',
			component: saishixinxiList
		}, {
			path: 'saishixinxiDetail',
			component: saishixinxiDetail
		}, {
			path: 'saishixinxiAdd',
			component: saishixinxiAdd
		}
		, {
			path: 'storeupList',
			component: storeupList
		}
		, {
			path: 'menpiaogoumaiList',
			component: menpiaogoumaiList
		}, {
			path: 'menpiaogoumaiDetail',
			component: menpiaogoumaiDetail
		}, {
			path: 'menpiaogoumaiAdd',
			component: menpiaogoumaiAdd
		}
		, {
			path: 'saishishipinList',
			component: saishishipinList
		}, {
			path: 'saishishipinDetail',
			component: saishishipinDetail
		}, {
			path: 'saishishipinAdd',
			component: saishishipinAdd
		}
		, {
			path: 'jiangpaibangList',
			component: jiangpaibangList
		}, {
			path: 'jiangpaibangDetail',
			component: jiangpaibangDetail
		}, {
			path: 'jiangpaibangAdd',
			component: jiangpaibangAdd
		}
		, {
			path: 'youqinglianjieList',
			component: youqinglianjieList
		}, {
			path: 'youqinglianjieDetail',
			component: youqinglianjieDetail
		}, {
			path: 'youqinglianjieAdd',
			component: youqinglianjieAdd
		}
		, {
			path: 'yundongyuanleixingList',
			component: yundongyuanleixingList
		}, {
			path: 'yundongyuanleixingDetail',
			component: yundongyuanleixingDetail
		}, {
			path: 'yundongyuanleixingAdd',
			component: yundongyuanleixingAdd
		}
		, {
			path: 'yundongyuanList',
			component: yundongyuanList
		}, {
			path: 'yundongyuanDetail',
			component: yundongyuanDetail
		}, {
			path: 'yundongyuanAdd',
			component: yundongyuanAdd
		}
		, {
			path: 'yadongwenhuaList',
			component: yadongwenhuaList
		}, {
			path: 'yadongwenhuaDetail',
			component: yadongwenhuaDetail
		}, {
			path: 'yadongwenhuaAdd',
			component: yadongwenhuaAdd
		}
		, {
			path: 'messagesList',
			component: messagesList
		}
		, {
			path: 'yundongchangguanList',
			component: yundongchangguanList
		}, {
			path: 'yundongchangguanDetail',
			component: yundongchangguanDetail
		}, {
			path: 'yundongchangguanAdd',
			component: yundongchangguanAdd
		}
		, {
			path: 'changguanleixingList',
			component: changguanleixingList
		}, {
			path: 'changguanleixingDetail',
			component: changguanleixingDetail
		}, {
			path: 'changguanleixingAdd',
			component: changguanleixingAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
