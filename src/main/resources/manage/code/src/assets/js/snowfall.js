// 雪花动画效果
class Snowfall {
  constructor() {
    this.canvas = document.createElement('canvas');
    this.ctx = this.canvas.getContext('2d');
    this.snowflakes = [];
    this.canvas.style.position = 'fixed';
    this.canvas.style.top = '0';
    this.canvas.style.left = '0';
    this.canvas.style.width = '100%';
    this.canvas.style.height = '100%';
    this.canvas.style.pointerEvents = 'none';
    this.canvas.style.zIndex = '9999';
    document.body.appendChild(this.canvas);
    this.resizeCanvas();
    this.createSnowflakes();
    this.animate();
    window.addEventListener('resize', () => this.resizeCanvas());
  }

  resizeCanvas() {
    this.canvas.width = window.innerWidth;
    this.canvas.height = window.innerHeight;
  }

  createSnowflakes() {
    const snowflakeCount = Math.max(50, Math.floor((this.canvas.width * this.canvas.height) / 10000));
    this.snowflakes = [];

    for (let i = 0; i < snowflakeCount; i++) {
      this.snowflakes.push({
        x: Math.random() * this.canvas.width,
        y: Math.random() * this.canvas.height,
        radius: Math.random() * 3 + 1,
        speedX: Math.random() * 2 - 1,
        speedY: Math.random() * 3 + 1,
        opacity: Math.random() * 0.8 + 0.2,
        sway: Math.random() * 10,
        swaySpeed: Math.random() * 0.05 + 0.02
      });
    }
  }

  drawSnowflake(snowflake, time) {
    this.ctx.save();
    this.ctx.globalAlpha = snowflake.opacity;
    this.ctx.fillStyle = '#FFFFFF';
    this.ctx.beginPath();
    this.ctx.arc(
      snowflake.x + Math.sin(time * snowflake.swaySpeed) * snowflake.sway,
      snowflake.y,
      snowflake.radius,
      0,
      Math.PI * 2
    );
    this.ctx.fill();
    this.ctx.restore();
  }

  updateSnowflake(snowflake) {
    snowflake.x += snowflake.speedX;
    snowflake.y += snowflake.speedY;

    if (snowflake.y > this.canvas.height) {
      snowflake.y = -snowflake.radius;
      snowflake.x = Math.random() * this.canvas.width;
    }

    if (snowflake.x > this.canvas.width + snowflake.radius) {
      snowflake.x = -snowflake.radius;
    } else if (snowflake.x < -snowflake.radius) {
      snowflake.x = this.canvas.width + snowflake.radius;
    }
  }

  animate(time = 0) {
    this.ctx.clearRect(0, 0, this.canvas.width, this.canvas.height);

    this.snowflakes.forEach(snowflake => {
      this.drawSnowflake(snowflake, time);
      this.updateSnowflake(snowflake);
    });

    requestAnimationFrame(() => this.animate(time + 1));
  }
}

// 冰晶效果
class IceCrystals {
  constructor() {
    this.canvas = document.createElement('canvas');
    this.ctx = this.canvas.getContext('2d');
    this.crystals = [];
    this.setupCanvas();
    this.createCrystals();
    this.animate();
    this.bindEvents();
  }

  setupCanvas() {
    Object.assign(this.canvas.style, {
      position: 'fixed',
      top: '0',
      left: '0',
      width: '100%',
      height: '100%',
      pointerEvents: 'none',
      zIndex: '9998',
      mixBlendMode: 'screen'
    });
    document.body.appendChild(this.canvas);
    this.resizeCanvas();
  }

  resizeCanvas() {
    this.canvas.width = window.innerWidth;
    this.canvas.height = window.innerHeight;
    this.createCrystals();
  }

  bindEvents() {
    window.addEventListener('resize', () => this.resizeCanvas());
  }

  createCrystals() {
    // 恢复原来的晶体数量计算方式
    const crystalCount = Math.max(20, Math.floor((this.canvas.width * this.canvas.height) / 20000));
    this.crystals = [];

    for (let i = 0; i < crystalCount; i++) {
      this.crystals.push({
        x: Math.random() * this.canvas.width,
        y: Math.random() * this.canvas.height,
        // 恢复原来的大小范围
        size: Math.random() * 15 + 5,
        rotation: Math.random() * Math.PI * 2,
        speed: Math.random() * 0.5 + 0.1,
        opacity: Math.random() * 0.5 + 0.1,
        // 保留优化的脉冲效果
        pulse: Math.random() * Math.PI * 2,
        pulseSpeed: Math.random() * 0.03 + 0.01,
        // 添加额外的闪烁参数
        glow: Math.random() * 10 + 5
      });
    }
  }

  drawCrystal(crystal) {
    this.ctx.save();

    // 保留脉冲透明度效果
    const pulseOpacity = crystal.opacity * (0.7 + 0.3 * Math.sin(crystal.pulse));
    this.ctx.globalAlpha = pulseOpacity;

    this.ctx.translate(crystal.x, crystal.y);
    this.ctx.rotate(crystal.rotation);

    // 优化的渐变 - 保持原来的效果但更高效
    const gradient = this.ctx.createRadialGradient(0, 0, 0, 0, 0, crystal.size);
    gradient.addColorStop(0, 'rgba(255, 255, 255, 0.9)');
    gradient.addColorStop(0.5, 'rgba(144, 224, 239, 0.7)');
    gradient.addColorStop(1, 'rgba(0, 180, 216, 0.5)');

    this.ctx.fillStyle = gradient;

    // 改进的雪花状绘制 - 保持复杂度但优化性能
    this.ctx.beginPath();

    // 主要的六边形结构
    for (let i = 0; i < 6; i++) {
      const angle = (Math.PI / 3) * i;
      const x1 = Math.cos(angle) * crystal.size * 0.4;
      const y1 = Math.sin(angle) * crystal.size * 0.4;

      if (i === 0) {
        this.ctx.moveTo(x1, y1);
      } else {
        this.ctx.lineTo(x1, y1);
      }

      // 添加分支结构 - 更真实的雪花效果
      const branchAngle1 = angle + Math.PI / 6;
      const branchAngle2 = angle - Math.PI / 6;

      const branchLength = crystal.size * 0.5;
      const branchX1 = x1 + Math.cos(branchAngle1) * branchLength;
      const branchY1 = y1 + Math.sin(branchAngle1) * branchLength;
      const branchX2 = x1 + Math.cos(branchAngle2) * branchLength;
      const branchY2 = y1 + Math.sin(branchAngle2) * branchLength;

      // 绘制主分支
      this.ctx.moveTo(x1, y1);
      this.ctx.lineTo(branchX1, branchY1);

      // 绘制次级分支
      const subBranchLength = branchLength * 0.6;
      const subBranchAngle1 = branchAngle1 + Math.PI / 8;
      const subBranchAngle2 = branchAngle1 - Math.PI / 8;
      const subBranchX1 = branchX1 + Math.cos(subBranchAngle1) * subBranchLength;
      const subBranchY1 = branchY1 + Math.sin(subBranchAngle1) * subBranchLength;
      const subBranchX2 = branchX1 + Math.cos(subBranchAngle2) * subBranchLength;
      const subBranchY2 = branchY1 + Math.sin(subBranchAngle2) * subBranchLength;

      this.ctx.moveTo(branchX1, branchY1);
      this.ctx.lineTo(subBranchX1, subBranchY1);
      this.ctx.moveTo(branchX1, branchY1);
      this.ctx.lineTo(subBranchX2, subBranchY2);

      // 对另一侧也做同样的处理
      this.ctx.moveTo(x1, y1);
      this.ctx.lineTo(branchX2, branchY2);

      const subBranchX3 = branchX2 + Math.cos(subBranchAngle1) * subBranchLength;
      const subBranchY3 = branchY2 + Math.sin(subBranchAngle1) * subBranchLength;
      const subBranchX4 = branchX2 + Math.cos(subBranchAngle2) * subBranchLength;
      const subBranchY4 = branchY2 + Math.sin(subBranchAngle2) * subBranchLength;

      this.ctx.moveTo(branchX2, branchY2);
      this.ctx.lineTo(subBranchX3, subBranchY3);
      this.ctx.moveTo(branchX2, branchY2);
      this.ctx.lineTo(subBranchX4, subBranchY4);
    }

    this.ctx.closePath();
    this.ctx.fill();

    // 保留发光效果但优化参数
    this.ctx.shadowColor = 'rgba(144, 224, 239, 0.6)';
    this.ctx.shadowBlur = crystal.glow;
    this.ctx.strokeStyle = 'rgba(255, 255, 255, 0.7)';
    this.ctx.lineWidth = 1;
    this.ctx.stroke();

    this.ctx.restore();
  }

  updateCrystal(crystal) {
    // 保持原来的旋转速度
    crystal.rotation += crystal.speed * 0.01;
    if (crystal.rotation > Math.PI * 2) {
      crystal.rotation -= Math.PI * 2;
    }

    // 保持脉冲动画
    crystal.pulse += crystal.pulseSpeed;
    if (crystal.pulse > Math.PI * 2) {
      crystal.pulse -= Math.PI * 2;
    }
  }

  animate() {
    this.ctx.clearRect(0, 0, this.canvas.width, this.canvas.height);

    this.crystals.forEach(crystal => {
      this.drawCrystal(crystal);
      this.updateCrystal(crystal);
    });

    // 保持30fps以平衡效果和性能
    setTimeout(() => this.animate(), 1000 / 30);
  }
}

// 导出
if (typeof module !== 'undefined' && module.exports) {
  module.exports = { Snowfall, IceCrystals };
} else if (typeof window !== 'undefined') {
  window.Snowfall = Snowfall;
  window.IceCrystals = IceCrystals;
}








