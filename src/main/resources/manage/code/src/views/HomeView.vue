<template>
	<div class="home_view">
		<div class="admin-header">
			<h1>欢迎使用 {{ projectName }}</h1>
			<p>实时监控赛事数据，高效管理亚冬会各项事务</p>
		</div>
		
		<!-- 数据统计卡片 -->
		<div class="data-stats">
			<div class="data-card">
				<div class="data-icon">
					<el-icon size="32"><i-ep-trophy /></el-icon>
				</div>
				<div class="data-value">{{ matchCount }}</div>
				<div class="data-label">赛事总数</div>
			</div>
			<div class="data-card">
				<div class="data-icon">
					<el-icon size="32"><i-ep-user /></el-icon>
				</div>
				<div class="data-value">{{ athleteCount }}</div>
				<div class="data-label">运动员数</div>
			</div>
			<div class="data-card">
				<div class="data-icon">
					<el-icon size="32"><i-ep-place /></el-icon>
				</div>
				<div class="data-value">{{ venueCount }}</div>
				<div class="data-label">场馆数量</div>
			</div>
			<div class="data-card">
				<div class="data-icon">
					<el-icon size="32"><i-ep-ticket /></el-icon>
				</div>
				<div class="data-value">{{ ticketCount }}</div>
				<div class="data-label">门票销量</div>
			</div>
		</div>
		
		<!-- 数据可视化图表 -->
		<div class="chart-container">
			<div class="chart-card">
				<h3 class="section-title">赛事类型分布</h3>
				<div ref="matchTypeChart" class="chart"></div>
			</div>
			<div class="chart-card">
				<h3 class="section-title">奖牌榜Top 5</h3>
				<div ref="medalChart" class="chart"></div>
			</div>
			<div class="chart-card full-width">
				<h3 class="section-title">近期赛事安排</h3>
				<div class="recent-matches">
					<el-table :data="recentMatches" style="width: 100%">
						<el-table-column prop="name" label="赛事名称" width="300"></el-table-column>
						<el-table-column prop="type" label="赛事类型"></el-table-column>
						<el-table-column prop="venue" label="场馆"></el-table-column>
						<el-table-column prop="time" label="时间" width="200"></el-table-column>
						<el-table-column prop="status" label="状态" width="100">
							<template #default="scope">
								<el-tag :type="scope.row.status === '进行中' ? 'success' : 'info'">
									{{ scope.row.status }}
								</el-tag>
							</template>
						</el-table-column>
					</el-table>
				</div>
			</div>
		</div>
	</div>
</template>

<script setup>
	import { 
		inject, 
		nextTick, 
		ref, 
		getCurrentInstance, 
		onMounted
	} from 'vue';
	import * as echarts from 'echarts';
	
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const projectName = context.$project.projectName;
	
	// 模拟数据
	const matchCount = ref(56);
	const athleteCount = ref(1200);
	const venueCount = ref(12);
	const ticketCount = ref(85000);
	
	// 近期赛事数据
	const recentMatches = ref([
		{ name: '短道速滑男子500米决赛', type: '冰上项目', venue: '哈尔滨体育中心', time: '2024-02-05 19:30', status: '进行中' },
		{ name: '花样滑冰双人滑', type: '冰上项目', venue: '黑龙江冰上训练基地', time: '2024-02-06 14:00', status: '未开始' },
		{ name: '高山滑雪男子大回转', type: '雪上项目', venue: '亚布力滑雪场', time: '2024-02-06 10:00', status: '未开始' },
		{ name: '冰球男子组小组赛', type: '冰上项目', venue: '哈尔滨体育中心', time: '2024-02-07 16:00', status: '未开始' },
		{ name: '自由式滑雪空中技巧', type: '雪上项目', venue: '帽儿山滑雪场', time: '2024-02-07 13:30', status: '未开始' }
	]);
	
	// 图表引用
	const matchTypeChart = ref(null);
	const medalChart = ref(null);
	
	// 初始化图表
	const initCharts = () => {
		nextTick(() => {
			// 赛事类型分布图表
			if (matchTypeChart.value) {
				const chart = echarts.init(matchTypeChart.value);
				const option = {
					color: ['#00B4D8', '#90E0EF', '#FF6B35', '#E9ECEF', '#495057'],
					title: {
						text: '',
						left: 'center'
					},
					tooltip: {
						trigger: 'item',
						formatter: '{a} <br/>{b}: {c} ({d}%)'
					},
					legend: {
						orient: 'vertical',
						left: 'left',
						data: ['短道速滑', '花样滑冰', '高山滑雪', '冰球', '自由式滑雪']
					},
					series: [
						{
							name: '赛事类型',
							type: 'pie',
							radius: '70%',
							center: ['50%', '60%'],
							data: [
								{ value: 12, name: '短道速滑' },
								{ value: 8, name: '花样滑冰' },
								{ value: 10, name: '高山滑雪' },
								{ value: 6, name: '冰球' },
								{ value: 20, name: '自由式滑雪' }
							],
							emphasis: {
								itemStyle: {
									shadowBlur: 10,
									shadowOffsetX: 0,
									shadowColor: 'rgba(0, 180, 216, 0.5)'
								}
							}
						}
					]
				};
				chart.setOption(option);
				
				// 响应式调整
				window.addEventListener('resize', () => {
					chart.resize();
				});
			}
			
			// 奖牌榜图表
			if (medalChart.value) {
				const chart = echarts.init(medalChart.value);
				const option = {
					color: ['#FFD700', '#C0C0C0', '#CD7F32'],
					title: {
						text: '',
						left: 'center'
					},
					tooltip: {
						trigger: 'axis',
						axisPointer: {
							type: 'shadow'
						}
					},
					legend: {
						data: ['金牌', '银牌', '铜牌'],
						bottom: 0
					},
					grid: {
						left: '3%',
						right: '4%',
						bottom: '15%',
						top: '3%',
						containLabel: true
					},
					xAxis: {
						type: 'category',
						data: ['中国', '日本', '韩国', '哈萨克斯坦', '乌兹别克斯坦']
					},
					yAxis: {
						type: 'value'
					},
					series: [
						{
							name: '金牌',
							type: 'bar',
							data: [12, 8, 6, 4, 2]
						},
						{
							name: '银牌',
							type: 'bar',
							data: [8, 10, 7, 5, 3]
						},
						{
							name: '铜牌',
							type: 'bar',
							data: [6, 7, 8, 6, 4]
						}
					]
				};
				chart.setOption(option);
				
				// 响应式调整
				window.addEventListener('resize', () => {
					chart.resize();
				});
			}
		});
	};
	
	// 权限验证
	const btnAuth = (e, a) => {
		return context?.$toolUtil.isAuth(e, a);
	};
	
	// 生命周期
	onMounted(() => {
		initCharts();
	});
</script>

<style lang="scss">
	// 首页盒子
	.home_view {
		padding: 20px;
		background-color: var(--secondary-color);
		min-height: 100vh;
		height: auto;
	}

	// 数据统计卡片容器
	.data-stats {
		display: flex;
		gap: 20px;
		margin-bottom: 30px;
		flex-wrap: wrap;
	}

	// 数据卡片
	.data-card {
		background: var(--white);
		border-radius: 12px;
		box-shadow: var(--shadow);
		padding: 24px;
		flex: 1;
		min-width: 200px;
		text-align: center;
		transition: all 0.3s ease;
		
		&:hover {
			transform: translateY(-4px);
			box-shadow: 0 8px 25px rgba(0, 180, 216, 0.2);
		}
		
		.data-icon {
			color: var(--primary-color);
			margin-bottom: 16px;
		}
		
		.data-value {
			font-size: 32px;
			font-weight: bold;
			color: var(--primary-color);
			margin-bottom: 8px;
		}
		
		.data-label {
			font-size: 14px;
			color: var(--dark-gray);
		}
	}

	// 图表容器
	.chart-container {
		display: grid;
		grid-template-columns: repeat(auto-fit, minmax(450px, 1fr));
		gap: 20px;
		margin-bottom: 30px;
	}

	// 图表卡片
	.chart-card {
		background: var(--white);
		border-radius: 12px;
		box-shadow: var(--shadow);
		padding: 24px;
		transition: all 0.3s ease;
		
		&:hover {
			transform: translateY(-2px);
			box-shadow: 0 6px 20px rgba(0, 180, 216, 0.15);
		}
		
		&.full-width {
			grid-column: 1 / -1;
		}
		
		.chart {
			height: 300px;
			width: 100%;
		}
	}

	// 近期赛事
	.recent-matches {
		margin-top: 16px;
	}

	// 响应式设计
	@media (max-width: 768px) {
		.home_view {
			padding: 15px;
		}
		
		.data-stats {
			flex-direction: column;
		}
		
		.data-card {
			min-width: 100%;
		}
		
		.chart-container {
			grid-template-columns: 1fr;
		}
		
		.chart-card {
			min-width: 100%;
		}
		
		.chart {
			height: 250px;
		}
		
		// 响应式设计
		@media (max-width: 1200px) {
			.chart-container {
				flex-direction: column;
				
				.chart-item {
					width: 100%;
					margin-bottom: 20px;
				}
			}
		}
		
		@media (max-width: 768px) {
			.data-cards {
				grid-template-columns: repeat(2, 1fr);
				gap: 15px;
			}
			
			.chart-container {
				flex-direction: column;
				
				.chart-item {
					width: 100%;
					margin-bottom: 20px;
				}
			}
			
			.schedule-table {
				width: 100%;
				overflow-x: auto;
				
				table {
					min-width: 600px;
				}
			}
		}
		
		@media (max-width: 480px) {
			.data-cards {
				grid-template-columns: 1fr;
				gap: 15px;
			}
			
			.page-title {
				font-size: 24px;
			}
			
			.chart-item {
				height: 300px;
			}
		}
	}
</style>
